package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1257o2 extends C1262p2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1262p2 f21935d;

    public C1257o2(Object obj, int i3, C1262p2 c1262p2) {
        super(obj, i3);
        this.f21935d = c1262p2;
    }

    @Override // com.google.common.collect.AbstractC1202d2, com.google.common.collect.InterfaceC1227i2
    public final InterfaceC1227i2 getNext() {
        return this.f21935d;
    }
}
