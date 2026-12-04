package com.rotarypumpers.meraki.core;

/** Groups the cleaning signal's pulses into observed backflush program runs. */
public final class CleaningState {
    private static final double SETTLE_SECONDS = 90;

    private double lastActive = Double.NaN;
    private double lastSample = Double.NaN;
    private boolean activeAtLastSample;
    private boolean logged;

    public static boolean active(int[] registers) {
        return registers[20] != 0;
    }

    /** Returns true once for a run that ends after the cleaning signal settles. */
    public boolean accept(int[] registers, double uptime) {
        boolean active = active(registers);
        // The display provides a cleaning flag, not a run ID. Short gaps can be
        // pump pauses. A reboot or a sustained idle period ends the observed run.
        boolean ended = !Double.isNaN(lastActive)
                && (uptime < lastSample || ((!active || !activeAtLastSample)
                && uptime - lastActive >= SETTLE_SECONDS));
        boolean log = ended && takePendingRun();
        if (ended) {
            lastActive = Double.NaN;
            logged = false;
        }
        if (active) lastActive = uptime;
        activeAtLastSample = active;
        lastSample = uptime;
        return log;
    }

    /** Flush an observed run when the recording session closes before settling. */
    public boolean takePendingRun() {
        if (Double.isNaN(lastActive) || logged) return false;
        // Retain the run boundary across a reconnect to avoid logging its tail again.
        logged = true;
        return true;
    }
}
