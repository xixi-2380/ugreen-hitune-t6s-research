package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum ErrType implements Const {
    AUTH(0),
    HTTP(1),
    UNKNOWN(-1);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22556a;

    ErrType(int i3) {
        this.f22556a = i3;
    }

    public static ErrType valueOf(int i3) {
        if (i3 == 0) {
            return AUTH;
        }
        return i3 == 1 ? HTTP : UNKNOWN;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f22556a;
    }
}
