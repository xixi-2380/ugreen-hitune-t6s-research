package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public enum AeeEvent implements Const {
    AEE_EVENT_UNKNOWN(0),
    AEE_EVENT_START(1),
    AEE_EVENT_END(2),
    AEE_EVENT_TIMEOUT(3),
    AEE_EVENT_PROGRESS(4);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22522a;

    AeeEvent(int i3) {
        this.f22522a = i3;
    }

    public static AeeEvent valueOf(int i3) {
        if (i3 == 0) {
            return AEE_EVENT_UNKNOWN;
        }
        if (i3 == 1) {
            return AEE_EVENT_START;
        }
        if (i3 == 2) {
            return AEE_EVENT_END;
        }
        if (i3 == 3) {
            return AEE_EVENT_TIMEOUT;
        }
        if (i3 == 4) {
            return AEE_EVENT_PROGRESS;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f22522a;
    }
}
