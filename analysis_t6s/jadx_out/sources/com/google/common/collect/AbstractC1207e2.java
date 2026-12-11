package com.google.common.collect;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.google.common.collect.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1207e2 extends WeakReference implements InterfaceC1227i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21832a;

    public AbstractC1207e2(ReferenceQueue referenceQueue, Object obj, int i3) {
        super(obj, referenceQueue);
        this.f21832a = i3;
    }

    @Override // com.google.common.collect.InterfaceC1227i2
    public final int getHash() {
        return this.f21832a;
    }

    @Override // com.google.common.collect.InterfaceC1227i2
    public final Object getKey() {
        return get();
    }

    public InterfaceC1227i2 getNext() {
        return null;
    }
}
