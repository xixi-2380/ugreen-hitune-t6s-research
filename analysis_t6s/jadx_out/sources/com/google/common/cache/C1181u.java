package com.google.common.cache;

import com.google.common.util.concurrent.AbstractC1327o;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: renamed from: com.google.common.cache.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1181u implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile C f21619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.common.util.concurrent.T f21620b;
    public final com.google.common.base.B c;

    public C1181u() {
        this(M.w);
    }

    @Override // com.google.common.cache.C
    public final boolean a() {
        return true;
    }

    @Override // com.google.common.cache.C
    public final S b() {
        return null;
    }

    @Override // com.google.common.cache.C
    public final void c(Object obj) {
        if (obj != null) {
            this.f21620b.l(obj);
        } else {
            this.f21619a = M.w;
        }
    }

    @Override // com.google.common.cache.C
    public final int d() {
        return this.f21619a.d();
    }

    @Override // com.google.common.cache.C
    public final Object f() {
        return com.google.common.util.concurrent.H.h(this.f21620b);
    }

    public final com.google.common.util.concurrent.N g(Object obj, AbstractC1170i abstractC1170i) {
        AbstractC1327o j;
        try {
            com.google.common.base.B b10 = this.c;
            com.google.common.base.y.q("This stopwatch is already running.", !b10.f21504b);
            b10.f21504b = true;
            b10.c = System.nanoTime();
            Object obj2 = this.f21619a.get();
            if (obj2 != null) {
                com.google.common.util.concurrent.N nReload = abstractC1170i.reload(obj, obj2);
                return nReload == null ? com.google.common.util.concurrent.K.f22075b : com.google.common.util.concurrent.H.k(nReload, new D4.k(this, 14), com.google.common.util.concurrent.H.d());
            }
            Object objLoad = abstractC1170i.load(obj);
            if (this.f21620b.l(objLoad)) {
                return this.f21620b;
            }
            return objLoad == null ? com.google.common.util.concurrent.K.f22075b : new com.google.common.util.concurrent.K(objLoad);
        } catch (Throwable th) {
            if (this.f21620b.k(th)) {
                j = this.f21620b;
            } else {
                j = new com.google.common.util.concurrent.J();
                j.k(th);
            }
            if (th instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            return j;
        }
    }

    @Override // com.google.common.cache.C
    public final Object get() {
        return this.f21619a.get();
    }

    @Override // com.google.common.cache.C
    public final boolean isActive() {
        return this.f21619a.isActive();
    }

    public C1181u(C c) {
        this.f21620b = new com.google.common.util.concurrent.T();
        this.c = new com.google.common.base.B(0);
        this.f21619a = c;
    }

    @Override // com.google.common.cache.C
    public final C e(ReferenceQueue referenceQueue, Object obj, S s10) {
        return this;
    }
}
