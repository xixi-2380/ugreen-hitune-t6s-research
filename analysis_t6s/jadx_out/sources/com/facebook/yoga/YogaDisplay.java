package com.facebook.yoga;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum YogaDisplay {
    FLEX(0),
    NONE(1),
    CONTENTS(2);

    private final int mIntValue;

    YogaDisplay(int i3) {
        this.mIntValue = i3;
    }

    public static YogaDisplay fromInt(int i3) {
        if (i3 == 0) {
            return FLEX;
        }
        if (i3 == 1) {
            return NONE;
        }
        if (i3 == 2) {
            return CONTENTS;
        }
        throw new IllegalArgumentException(B.b(i3, "Unknown enum value: "));
    }

    public int intValue() {
        return this.mIntValue;
    }
}
