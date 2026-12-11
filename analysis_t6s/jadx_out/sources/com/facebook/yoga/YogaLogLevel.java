package com.facebook.yoga;

import D3.a;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@a
public enum YogaLogLevel {
    ERROR(0),
    WARN(1),
    INFO(2),
    DEBUG(3),
    VERBOSE(4),
    FATAL(5);

    private final int mIntValue;

    YogaLogLevel(int i3) {
        this.mIntValue = i3;
    }

    @a
    public static YogaLogLevel fromInt(int i3) {
        if (i3 == 0) {
            return ERROR;
        }
        if (i3 == 1) {
            return WARN;
        }
        if (i3 == 2) {
            return INFO;
        }
        if (i3 == 3) {
            return DEBUG;
        }
        if (i3 == 4) {
            return VERBOSE;
        }
        if (i3 == 5) {
            return FATAL;
        }
        throw new IllegalArgumentException(B.b(i3, "Unknown enum value: "));
    }

    public int intValue() {
        return this.mIntValue;
    }
}
