package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum LogLvl implements Const {
    VERBOSE(0),
    DEBUG(1),
    INFO(2),
    WARN(3),
    ERROR(4),
    FATAL(5),
    OFF(100);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22558a;

    LogLvl(int i3) {
        this.f22558a = i3;
    }

    public static LogLvl valueOf(int i3) {
        if (i3 == 100) {
            return OFF;
        }
        if (i3 == 0) {
            return VERBOSE;
        }
        if (i3 == 1) {
            return DEBUG;
        }
        if (i3 == 2) {
            return INFO;
        }
        if (i3 == 3) {
            return WARN;
        }
        if (i3 == 4) {
            return ERROR;
        }
        if (i3 == 5) {
            return FATAL;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f22558a;
    }
}
