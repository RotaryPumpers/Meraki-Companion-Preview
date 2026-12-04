package com.rotarypumpers.meraki.core;
/** Firmware GetE3tate(mask): registers[36] is a bitfield of machine warnings (app+0x1030 on display 1.1.1-69, app+0x1038 on 1.1.1-70). */
public final class WaterLowState {
 private Boolean previous;
 /** Mask 1: water tank low or empty (seen 208 times in the owner's recordings). */
 public static boolean low(int[] r){return (r[36]&1)!=0;}
 /** Mask 0x8000: water tank removed (confirmed Dec 2 2026 by lifting the tank out). */
 public static boolean tankMissing(int[] r){return (r[36]&0x8000)!=0;}
 public int accept(int[] r){boolean low=low(r);int event=previous==null?(low?1:0):(previous!=low?(low?1:-1):0);previous=low;return event;}
}
