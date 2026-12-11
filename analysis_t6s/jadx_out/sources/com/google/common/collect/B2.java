package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class B2 extends AbstractC1207e2 implements C2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile D2 f21648b;

    public B2(ReferenceQueue referenceQueue, Object obj, int i3) {
        super(referenceQueue, obj, i3);
        this.f21648b = MapMakerInternalMap.unsetWeakValueReference();
    }

    @Override // com.google.common.collect.InterfaceC1227i2
    public final Object getValue() {
        return this.f21648b.get();
    }

    @Override // com.google.common.collect.C2
    public final D2 getValueReference() {
        return this.f21648b;
    }
}
