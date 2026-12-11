package com.google.common.collect;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class E2 extends WeakReference implements D2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1227i2 f21658a;

    public E2(ReferenceQueue referenceQueue, Object obj, InterfaceC1227i2 interfaceC1227i2) {
        super(obj, referenceQueue);
        this.f21658a = interfaceC1227i2;
    }

    @Override // com.google.common.collect.D2
    public final D2 a(ReferenceQueue referenceQueue, C2 c10) {
        return new E2(referenceQueue, get(), c10);
    }

    @Override // com.google.common.collect.D2
    public final InterfaceC1227i2 b() {
        return this.f21658a;
    }
}
