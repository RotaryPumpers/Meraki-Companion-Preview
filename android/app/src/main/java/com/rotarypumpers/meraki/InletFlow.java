package com.rotarypumpers.meraki;

import com.rotarypumpers.meraki.core.ShotInsights;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

final class InletFlow {
    static double rate(JSONObject sample) {
        if (sample == null) return Double.NaN;
        JSONArray registers = sample.optJSONArray("registers");
        int state = registers == null ? -1 : registers.optInt(33, -1);
        int brew = sample.optInt("brew_active", -1);
        if (brew < 0 && registers != null && state >= 0)
            brew = registers.optInt(22) == 1 || (state & 0x1000) != 0 ? 1 : 0;
        double raw = registers == null ? Double.NaN : registers.optDouble(52);
        if (!Double.isFinite(raw)) raw = sample.optDouble("flow_raw");
        if (!Double.isFinite(raw) || raw < 0 || raw > 65535) return Double.NaN;
        if (brew == 1 || state == 779) return raw / 100.0;
        return state >= 0 ? 0 : Double.NaN;
    }

    static double filledRate(JSONArray rows, int i, double limit, double start, double stop) {
        JSONObject row = rows.optJSONObject(i);
        double current = rate(row);
        if (current != 0 || row.optInt("brew_active", -1) == 0) return current;
        JSONObject before = rows.optJSONObject(i - 1), after = rows.optJSONObject(i + 1);
        double left = rate(before), right = rate(after);
        if (!(left > 0 && right > 0)) return current;
        double a = before.optDouble("uptime"), b = row.optDouble("uptime"), c = after.optDouble("uptime");
        if (!(a >= start && c <= stop && b > a && c > b && b-a <= limit && c-b <= limit)) return current;
        return left + (right-left) * (b-a)/(c-a);
    }

    static void describe(JSONObject shot, JSONObject detail) throws JSONException {
        JSONArray rows = shot.optJSONArray("samples");
        JSONArray points = new JSONArray();
        double start = ShotInsights.bound(shot, "start_bounds");
        double stop = ShotInsights.bound(shot, "stop_bounds");
        double limit = ShotInsights.gapLimit(shot);
        double previousTime = Double.NaN, previousRate = Double.NaN, volume = 0;
        boolean covered = false, missing = false;
        for (int i = 0; rows != null && i < rows.length(); i++) {
            JSONObject row = rows.optJSONObject(i);
            if (row == null) { missing = true; continue; }
            double time = row.optDouble("uptime");
            if (!Double.isFinite(time) || !Double.isFinite(start) || time < start) continue;
            double rate = filledRate(rows, i, limit, start, stop);
            if (Double.isFinite(previousTime)) {
                double dt = time - previousTime;
                if (dt > 0 && dt <= limit && Double.isFinite(previousRate)) {
                    volume += previousRate * dt;
                    covered = true;
                } else {
                    points.put(new JSONArray().put(previousTime-start).put(JSONObject.NULL));
                    missing = true;
                }
            }
            if (Double.isFinite(stop) && time > stop) break;
            points.put(new JSONArray().put(time-start).put(Double.isFinite(rate) ? rate : JSONObject.NULL));
            if (!Double.isFinite(rate)) missing = true;
            previousTime = time;
            previousRate = rate;
        }
        detail.put("inletRates", points);
        detail.put("waterIn", covered && !missing && Double.isFinite(stop)
                && shot.optInt("pre_tare_samples_omitted", 0) == 0
                ? Math.round(volume) + " ml" : "Unavailable");
    }
}
