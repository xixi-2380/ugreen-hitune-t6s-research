package com.facebook.yoga;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum YogaOverflow {
    VISIBLE(0),
    HIDDEN(1),
    SCROLL(2);

    private final int mIntValue;

    YogaOverflow(int i3) {
        this.mIntValue = i3;
    }

    public static YogaOverflow fromInt(int i3) {
        if (i3 == 0) {
            return VISIBLE;
        }
        if (i3 == 1) {
            return HIDDEN;
        }
        if (i3 == 2) {
            return SCROLL;
        }
        throw new IllegalArgumentException(B.b(i3, "Unknown enum value: "));
    }

    public int intValue() {
        return this.mIntValue;
    }
}
