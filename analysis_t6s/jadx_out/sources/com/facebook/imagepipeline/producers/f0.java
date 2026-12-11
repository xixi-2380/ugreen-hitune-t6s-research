package com.facebook.imagepipeline.producers;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f20160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20161b;
    public final ConcurrentLinkedQueue c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f20162d;

    public f0(Executor executor, Z z10) {
        executor.getClass();
        this.f20162d = executor;
        this.f20160a = z10;
        this.c = new ConcurrentLinkedQueue();
        this.f20161b = 0;
    }

    @Override // com.facebook.imagepipeline.producers.U
    public final void b(InterfaceC1088l interfaceC1088l, V v3) {
        boolean z10;
        ((C1081e) v3).c.c(v3, "ThrottlingProducer");
        synchronized (this) {
            try {
                int i3 = this.f20161b;
                z10 = true;
                if (i3 >= 5) {
                    this.c.add(Pair.create(interfaceC1088l, v3));
                } else {
                    this.f20161b = i3 + 1;
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            return;
        }
        ((C1081e) v3).c.i(v3, "ThrottlingProducer", null);
        this.f20160a.b(new e0(this, interfaceC1088l), v3);
    }
}
