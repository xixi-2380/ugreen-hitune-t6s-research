package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum AiEvent implements Const {
    EVENT_UNKNOWN(0),
    EVENT_START(1),
    EVENT_END(2),
    EVENT_TIMEOUT(3),
    EVENT_PROGRESS(4);

    private final int value;

    AiEvent(int i3) {
        this.value = i3;
    }

    public static AiEvent valueOf(int i3) {
        if (i3 == 0) {
            return EVENT_UNKNOWN;
        }
        if (i3 == 1) {
            return EVENT_START;
        }
        if (i3 == 2) {
            return EVENT_END;
        }
        if (i3 == 3) {
            return EVENT_TIMEOUT;
        }
        if (i3 == 4) {
            return EVENT_PROGRESS;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.value;
    }
}
