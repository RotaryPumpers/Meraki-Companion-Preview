package com.rotarypumpers.meraki.core;
/** Edge detector for the water tank being removed (registers[36] mask 0x8000). */
public final class TankMissingState {
 private Boolean previous;
 /** Returns 1 when the tank was just removed, -1 when it was put back, 0 otherwise. */
 public int accept(int[] r){boolean missing=WaterLowState.tankMissing(r);int event=previous==null?(missing?1:0):(previous!=missing?(missing?1:-1):0);previous=missing;return event;}
}
