package com.iflytek.sparkchain.core.chain.qa;

import com.iflytek.sparkchain.core.Const;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum a implements Const {
    UNKNOWN_TYPE(-1),
    REFINE(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22575a;

    a(int i3) {
        this.f22575a = i3;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f22575a;
    }
}
