package com.google.common.cache;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class x extends SoftReference implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f21626a;

    public x(ReferenceQueue referenceQueue, Object obj, S s10) {
        super(obj, referenceQueue);
        this.f21626a = s10;
    }

    @Override // com.google.common.cache.C
    public final boolean a() {
        return false;
    }

    @Override // com.google.common.cache.C
    public final S b() {
        return this.f21626a;
    }

    public int d() {
        return 1;
    }

    public C e(ReferenceQueue referenceQueue, Object obj, S s10) {
        return new x(referenceQueue, obj, s10);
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
