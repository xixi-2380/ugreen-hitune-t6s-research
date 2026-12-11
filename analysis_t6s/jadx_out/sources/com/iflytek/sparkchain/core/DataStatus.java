package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public enum DataStatus implements Const {
    BEGIN(0),
    CONTINUE(1),
    END(2),
    ONCE(3);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22553a;

    DataStatus(int i3) {
        this.f22553a = i3;
    }

    public static DataStatus valueOf(int i3) {
        if (i3 == 0) {
            return BEGIN;
        }
        if (i3 == 1) {
            return CONTINUE;
        }
        if (i3 == 2) {
            return END;
        }
        if (i3 == 3) {
            return ONCE;
        }
        throw new IllegalArgumentException("type not supported");
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f22553a;
    }

    public AiStatus next() {
        return AiStatus.valueOf(this.f22553a);
    }
}
