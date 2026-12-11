package com.facebook.yoga;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum YogaFlexDirection {
    COLUMN(0),
    COLUMN_REVERSE(1),
    ROW(2),
    ROW_REVERSE(3);

    private final int mIntValue;

    YogaFlexDirection(int i3) {
        this.mIntValue = i3;
    }

    public static YogaFlexDirection fromInt(int i3) {
        if (i3 == 0) {
            return COLUMN;
        }
        if (i3 == 1) {
            return COLUMN_REVERSE;
        }
        if (i3 == 2) {
            return ROW;
        }
        if (i3 == 3) {
            return ROW_REVERSE;
        }
        throw new IllegalArgumentException(B.b(i3, "Unknown enum value: "));
    }

    public int intValue() {
        return this.mIntValue;
    }
}
