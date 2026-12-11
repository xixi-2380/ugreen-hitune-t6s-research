package com.google.common.cache;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class B implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21535a;

    public B(Object obj) {
        this.f21535a = obj;
    }

    @Override // com.google.common.cache.C
    public final boolean a() {
        return false;
    }

    @Override // com.google.common.cache.C
    public final S b() {
        return null;
    }

    @Override // com.google.common.cache.C
    public int d() {
        return 1;
    }

    @Override // com.google.common.cache.C
    public final Object f() {
        return this.f21535a;
    }

    @Override // com.google.common.cache.C
    public final Object get() {
        return this.f21535a;
    }

    @Override // com.google.common.cache.C
    public final boolean isActive() {
        return true;
    }

    @Override // com.google.common.cache.C
    public final void c(Object obj) {
    }

    @Override // com.google.common.cache.C
    public final C e(ReferenceQueue referenceQueue, Object obj, S s10) {
        return this;
    }
}
