package com.rotarypumpers.meraki.core;

import java.util.List;

/** Checks the update-notice rules against sample status files from rotarypumpers.com. */
public final class UpdateNoticeChecks {
    private static int count;
    private static void check(boolean condition, String description) {
        if (!condition) throw new AssertionError(description);
        count++;
    }
    private static String file(String md5, String build, String status, String app) {
        return "{\"schema\":1,\"checked_at\":\"2026-12-03T14:19:44Z\","
            + "\"display\":{\"build\":\"" + build + "\",\"file\":\"image.tar.gz\",\"md5\":\"" + md5 + "\",\"size\":31528996,\"first_seen\":\"2026-12-02\"},"
            + "\"companion\":{\"status\":\"" + status + "\",\"note\":\"Note for " + status + ".\",\"url\":\"https://rotarypumpers.com/forums/companion.5/\"}"
            + (app == null ? "" : ",\"app\":{\"release\":\"" + app + "\",\"label\":\"Beta " + app + "\",\"released\":\"2026-12-04\",\"url\":\"https://github.com/rotarypumpers/companion/releases/tag/beta-" + app + "\",\"note\":\"\"}")
            + "}";
    }
    private static final String M70 = "faef5b0c4ac4197cce0c5bb3ffec40dc", M71 = "0123456789abcdef0123456789abcdef";
    private static final String V52 = "0.4.68-beta.5.2";

    private static List<UpdateNotice.Notice> run(String json, UpdateNotice.Seen seen, String version, String machine) throws Exception {
        return UpdateNotice.decide(UpdateNotice.parse(json), seen, version, machine).notices;
    }

    public static void main(String[] args) throws Exception {
        // Version handling.
        check(UpdateNotice.installedRelease(V52).equals("5.2"), "reads Beta number from versionName");
        check(UpdateNotice.installedRelease("0.4.60-Beta.5").equals("5"), "reads Beta 5");
        check(UpdateNotice.installedRelease("0.4.68").isEmpty(), "no Beta number means no app notices");
        check(UpdateNotice.compare("5.10", "5.2") > 0 && UpdateNotice.compare("5.2", "5.2.0") == 0 && UpdateNotice.compare("5", "5.1") < 0, "numeric comparison");

        // First check only remembers; no burst of old news.
        UpdateNotice.Seen none = new UpdateNotice.Seen("", "", "");
        UpdateNotice.Decision first = UpdateNotice.decide(UpdateNotice.parse(file(M70, "1.1.1-70", "testing", null)), none, V52, "");
        check(first.notices.isEmpty(), "first check is silent");
        check(first.seen.md5.equals(M70) && first.seen.companionStatus.equals("testing"), "first check remembers state");

        // Status flips to supported while the machine is still on 69: tell them they can update.
        UpdateNotice.Seen s70t = new UpdateNotice.Seen(M70, "testing", "");
        List<UpdateNotice.Notice> n = run(file(M70, "1.1.1-70", "supported", null), s70t, V52, "1.1.1-69");
        check(n.size() == 1 && n.get(0).kind == UpdateNotice.Kind.MERAKI_SUPPORTED, "supported notice for a waiting owner");
        check(n.get(0).url.startsWith("https://rotarypumpers.com/"), "notice links to the forum");
        // ...but not if the machine is already on that version.
        check(run(file(M70, "1.1.1-70", "supported", null), s70t, V52, "1.1.1-70").isEmpty(), "quiet when the machine is already on it");

        // A new Meraki release appears.
        UpdateNotice.Seen s70s = new UpdateNotice.Seen(M70, "supported", "");
        n = run(file(M71, "v1.1.71", "unchecked", null), s70s, V52, "1.1.1-70");
        check(n.size() == 1 && n.get(0).kind == UpdateNotice.Kind.MERAKI_NEW && n.get(0).title.contains("v1.1.71"), "new release notice");
        check(n.get(0).text.equals("Note for unchecked."), "new release uses the website's note");
        check(run(file(M70, "1.1.1-70", "supported", null), s70s, V52, "1.1.1-70").isEmpty(), "nothing new, nothing shown");
        n = run(file(M71, "v1.1.71", "not_supported", null), new UpdateNotice.Seen(M71, "unchecked", ""), V52, "1.1.1-70");
        check(n.size() == 1 && n.get(0).kind == UpdateNotice.Kind.MERAKI_NOT_SUPPORTED, "don't-update notice");

        // App releases.
        n = run(file(M70, "1.1.1-70", "supported", "5.3"), s70s, V52, "1.1.1-70");
        check(n.size() == 1 && n.get(0).kind == UpdateNotice.Kind.APP_UPDATE && n.get(0).url.startsWith("https://github.com/"), "app update notice");
        UpdateNotice.Decision d = UpdateNotice.decide(UpdateNotice.parse(file(M70, "1.1.1-70", "supported", "5.3")), s70s, V52, "1.1.1-70");
        check(d.seen.notifiedApp.equals("5.3"), "remembers the app notice");
        check(UpdateNotice.decide(UpdateNotice.parse(file(M70, "1.1.1-70", "supported", "5.3")), d.seen, V52, "1.1.1-70").notices.isEmpty(), "app notice shown once");
        check(run(file(M70, "1.1.1-70", "supported", "5.2"), s70s, V52, "").isEmpty(), "same app version: no notice");
        check(run(file(M70, "1.1.1-70", "supported", "5.1"), s70s, V52, "").isEmpty(), "older app version: no notice");
        check(run(file(M70, "1.1.1-70", "supported", "5.3"), none, V52, "").size() == 1, "app notice even on the first check");
        check(UpdateNotice.appUpdateAvailable(UpdateNotice.parse(file(M70, "1.1.1-70", "supported", "5.3")), V52), "menu shows update available");

        // Anything odd is rejected, so nothing is shown.
        String[] bad = {
            file(M70, "1.1.1-70", "maybe", null),
            file(M70, "<b>", "testing", null),
            file(M70, "1.1.1-70", "testing", null).replace("https://rotarypumpers.com/forums", "https://evil.example/forums"),
            file(M70, "1.1.1-70", "testing", "5.3").replace("https://github.com/", "http://github.com/"),
            file(M70, "1.1.1-70", "testing", "five"),
            file(M70, "1.1.1-70", "testing", null).replace("\"schema\":1", "\"schema\":2"),
            "not json"
        };
        for (String b : bad) {
            boolean rejected = false;
            try { UpdateNotice.parse(b); } catch (Exception e) { rejected = true; }
            check(rejected, "rejects: " + b.substring(0, Math.min(40, b.length())));
        }
        System.out.println(count + " update notice checks passed");
    }
}
