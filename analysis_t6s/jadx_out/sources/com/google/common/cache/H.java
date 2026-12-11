package com.google.common.cache;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class H extends WeakReference implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f21549a;

    public H(ReferenceQueue referenceQueue, Object obj, S s10) {
        super(obj, referenceQueue);
        this.f21549a = s10;
    }

    @Override // com.google.common.cache.C
    public final boolean a() {
        return false;
    }

    @Override // com.google.common.cache.C
    public final S b() {
        return this.f21549a;
    }

    @Override // com.google.common.cache.C
    public int d() {
        return 1;
    }

    @Override // com.google.common.cache.C
    public C e(ReferenceQueue referenceQueue, Object obj, S s10) {
        return new H(referenceQueue, obj, s10);
    }

    @Override // com.google.common.cache.C
    public final Object f() {
        return get();
    }

    @Override // com.google.common.cache.C
    public final boolean isActive() {
        return true;
    }

    @Override // com.google.common.cache.C
    public final void c(Object obj) {
    }
}
