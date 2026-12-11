package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class O extends FutureTask implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f22079a;

    public O(com.facebook.imagepipeline.cache.b bVar) {
        super(bVar);
        this.f22079a = new C();
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        C c = this.f22079a;
        synchronized (c) {
            try {
                if (c.f22073b) {
                    return;
                }
                c.f22073b = true;
                com.ugreen.unisdk.h6magic.jl.operate.c cVar = c.f22072a;
                com.ugreen.unisdk.h6magic.jl.operate.c cVar2 = null;
                c.f22072a = null;
                while (cVar != null) {
                    com.ugreen.unisdk.h6magic.jl.operate.c cVar3 = (com.ugreen.unisdk.h6magic.jl.operate.c) cVar.f29911d;
                    cVar.f29911d = cVar2;
                    cVar2 = cVar;
                    cVar = cVar3;
                }
                while (cVar2 != null) {
                    C.a((Runnable) cVar2.f29910b, (Executor) cVar2.c);
                    cVar2 = (com.ugreen.unisdk.h6magic.jl.operate.c) cVar2.f29911d;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.N
    public final void f(Runnable runnable, Executor executor) {
        C c = this.f22079a;
        c.getClass();
        com.google.common.base.y.l(executor, "Executor was null.");
        synchronized (c) {
            try {
                if (c.f22073b) {
                    C.a(runnable, executor);
                } else {
                    c.f22072a = new com.ugreen.unisdk.h6magic.jl.operate.c(21, runnable, executor, c.f22072a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        return nanos <= 2147483647999999999L ? super.get(j, timeUnit) : super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
