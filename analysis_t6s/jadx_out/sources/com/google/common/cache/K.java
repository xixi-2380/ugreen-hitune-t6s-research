package com.google.common.cache;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class K extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21552b;

    public K(int i3, S s10, Object obj, ReferenceQueue referenceQueue) {
        super(referenceQueue, obj, s10);
        this.f21552b = i3;
    }

    @Override // com.google.common.cache.H, com.google.common.cache.C
    public final int d() {
        return this.f21552b;
    }

    @Override // com.google.common.cache.H, com.google.common.cache.C
    public final C e(ReferenceQueue referenceQueue, Object obj, S s10) {
        return new K(this.f21552b, s10, obj, referenceQueue);
    }
}
