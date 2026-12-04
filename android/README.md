# Meraki Companion — Android app (Beta 5.2.1)

Source for the Meraki Companion Android app, **version 0.4.69, build 103**. This is the same code as the app in the
[Beta 5.2.1 release](https://github.com/RotaryPumpers/Meraki-Companion-Preview/releases/tag/v0.4.69-beta.5.2.1).

Companion records espresso shots from a Meraki machine (display software 1.1.1-70) through the paired Secure Link
service, and keeps a shot journal, recipes, bag and brand tracking, Care (maintenance) reminders, and exports to
Visualizer and Beanconqueror. It can also sync shots and recipes with MerakiThing. Saved shots can be imported and
viewed without a machine connection.

## Build
1. Open this folder in Android Studio.
2. Install Android SDK Platform 35. Use a JDK 25 Gradle runtime (see `gradle/gradle-daemon-jvm.properties`).
3. Build the debug variant, or from a terminal: `./gradlew :app:assembleDebug` (Mac/Linux) or `gradlew.bat :app:assembleDebug` (Windows).

**About signing:** the released app is signed with the Rotary Pumpers release key
(certificate SHA-256 `7C:2A:4A:FC:1D:62:41:6A:AB:91:DD:1D:84:F8:F1:7B:8D:46:09:AC:A5:B7:13:79:A8:6C:E8:42:7E:E9:15:21`).
A debug build you make yourself uses your own key, so Android won't install it over the released app, or the other
way round. Test on an emulator or spare phone, and export your journal before replacing a working install.

Visualizer sign-in is optional. To enable it in your own build, set `COMPANION_VISUALIZER_CLIENT_ID` to your own
registered Visualizer OAuth client ID before running Gradle. Visualizer JSON export works without it.

## Host checks
Set `JSON_JAR` to an org.json (JSON-java 20240303) JAR, then from this folder:

    classes=$(mktemp -d)
    javac --release 17 -cp "$JSON_JAR" -sourcepath app/src/main/java -d "$classes" tests/*.java
    for t in BrandAssignmentChecks ReplayTest ThingJournalChecks GrindTimerChecks \
             core.SecureRecorderChecks core.CleaningChecks core.UpdateNoticeChecks; do
      java -cp "$classes:$JSON_JAR" com.rotarypumpers.meraki.$t
    done

## Review status — December 3, 2026
- Owner-tested on a US 110 V Meraki (MCU 5.1.4, display 1.1.1-70) with a Pixel 8 Pro: install, pairing, shot
  recording, recipes (dose, yield, temperature, pre-infusion), Home color and name, water-tank detection, removal
  and reinstall.
- Build 103 cold-launched after an in-place update and imported a full 139-shot journal backup.
- Backflush logging was checked against recorded data; live machine testing is ongoing.

The legacy shell recorder and private test captures are not included. See `Third-Party-Notices/` and the font
notices in `app/src/main/assets/`. See the repository license and preview disclaimer.
