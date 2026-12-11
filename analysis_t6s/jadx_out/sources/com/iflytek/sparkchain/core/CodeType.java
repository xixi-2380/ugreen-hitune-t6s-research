package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum CodeType implements Const {
    CODEC_ENCODE(0),
    CODEC_DECODE(1);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22551a;

    CodeType(int i3) {
        this.f22551a = i3;
    }

    public static CodeType valueOf(int i3) {
        if (i3 == 0) {
            return CODEC_ENCODE;
        }
        if (i3 == 1) {
            return CODEC_DECODE;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f22551a;
    }
}
