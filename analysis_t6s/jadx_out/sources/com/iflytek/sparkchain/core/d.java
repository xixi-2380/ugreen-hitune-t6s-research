package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum d implements Const {
    TEXT_GENERATION(0),
    IMAGE_GENERATION(1),
    IMAGE_UNDERSTANDING(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22579a;

    d(int i3) {
        this.f22579a = i3;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f22579a;
    }
}
