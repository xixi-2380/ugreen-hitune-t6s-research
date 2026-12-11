package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: renamed from: com.google.common.collect.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1286u2 extends C1291v2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1291v2 f21968b;

    public C1286u2(ReferenceQueue referenceQueue, Object obj, int i3, C1291v2 c1291v2) {
        super(referenceQueue, obj, i3);
        this.f21968b = c1291v2;
    }

    @Override // com.google.common.collect.AbstractC1207e2, com.google.common.collect.InterfaceC1227i2
    public final InterfaceC1227i2 getNext() {
        return this.f21968b;
    }

    @Override // com.google.common.collect.C1291v2, com.google.common.collect.InterfaceC1227i2
    public final Object getValue() {
        return MapMaker$Dummy.VALUE;
    }
}
