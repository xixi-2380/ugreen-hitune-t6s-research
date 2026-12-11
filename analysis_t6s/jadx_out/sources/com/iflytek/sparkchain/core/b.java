package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum b implements Const {
    MEM(0),
    FILE(1),
    UNKNOWN(-1);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22565a;

    b(int i3) {
        this.f22565a = i3;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f22565a;
    }
}
