package com.topstep.fitcloud.sdk.v2.utils.dial;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public enum DialDrawer$Position {
    TOP,
    LEFT,
    RIGHT,
    BOTTOM;

    public static DialDrawer$Position fromOrdinal(int i3) {
        if (i3 == 1) {
            return LEFT;
        }
        if (i3 != 2) {
            return i3 != 3 ? TOP : BOTTOM;
        }
        return RIGHT;
    }
}
