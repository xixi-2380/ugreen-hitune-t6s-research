package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class A2 extends B2 {
    public final B2 c;

    public A2(ReferenceQueue referenceQueue, Object obj, int i3, B2 b10) {
        super(referenceQueue, obj, i3);
        this.c = b10;
    }

    @Override // com.google.common.collect.AbstractC1207e2, com.google.common.collect.InterfaceC1227i2
    public final InterfaceC1227i2 getNext() {
        return this.c;
    }
}
