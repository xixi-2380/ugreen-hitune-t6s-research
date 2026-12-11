package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1271r2 extends C1276s2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1276s2 f21952d;

    public C1271r2(Object obj, int i3, C1276s2 c1276s2) {
        super(obj, i3);
        this.f21952d = c1276s2;
    }

    @Override // com.google.common.collect.AbstractC1202d2, com.google.common.collect.InterfaceC1227i2
    public final InterfaceC1227i2 getNext() {
        return this.f21952d;
    }
}
