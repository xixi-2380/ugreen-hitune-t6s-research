package com.facebook.yoga;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum YogaGutter {
    COLUMN(0),
    ROW(1),
    ALL(2);

    private final int mIntValue;

    YogaGutter(int i3) {
        this.mIntValue = i3;
    }

    public static YogaGutter fromInt(int i3) {
        if (i3 == 0) {
            return COLUMN;
        }
        if (i3 == 1) {
            return ROW;
        }
        if (i3 == 2) {
            return ALL;
        }
        throw new IllegalArgumentException(B.b(i3, "Unknown enum value: "));
    }

    public int intValue() {
        return this.mIntValue;
    }
}
