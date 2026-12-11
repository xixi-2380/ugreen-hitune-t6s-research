package com.google.common.cache;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class I extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21550b;

    public I(int i3, S s10, Object obj, ReferenceQueue referenceQueue) {
        super(referenceQueue, obj, s10);
        this.f21550b = i3;
    }

    @Override // com.google.common.cache.x, com.google.common.cache.C
    public final int d() {
        return this.f21550b;
    }

    @Override // com.google.common.cache.x, com.google.common.cache.C
    public final C e(ReferenceQueue referenceQueue, Object obj, S s10) {
        return new I(this.f21550b, s10, obj, referenceQueue);
    }
}
