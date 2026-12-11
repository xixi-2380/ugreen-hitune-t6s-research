package com.facebook.yoga;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum YogaJustify {
    FLEX_START(0),
    CENTER(1),
    FLEX_END(2),
    SPACE_BETWEEN(3),
    SPACE_AROUND(4),
    SPACE_EVENLY(5);

    private final int mIntValue;

    YogaJustify(int i3) {
        this.mIntValue = i3;
    }

    public static YogaJustify fromInt(int i3) {
        if (i3 == 0) {
            return FLEX_START;
        }
        if (i3 == 1) {
            return CENTER;
        }
        if (i3 == 2) {
            return FLEX_END;
        }
        if (i3 == 3) {
            return SPACE_BETWEEN;
        }
        if (i3 == 4) {
            return SPACE_AROUND;
        }
        if (i3 == 5) {
            return SPACE_EVENLY;
        }
        throw new IllegalArgumentException(B.b(i3, "Unknown enum value: "));
    }

    public int intValue() {
        return this.mIntValue;
    }
}
