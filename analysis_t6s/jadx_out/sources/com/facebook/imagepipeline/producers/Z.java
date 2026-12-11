package com.facebook.imagepipeline.producers;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Z implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f20134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X1.b f20135b;
    public final U c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p072f3.b f20137e;

    public Z(Executor executor, X1.b bVar, U u3, boolean z10, p072f3.b bVar2) {
        executor.getClass();
        this.f20134a = executor;
        bVar.getClass();
        this.f20135b = bVar;
        this.c = u3;
        bVar2.getClass();
        this.f20137e = bVar2;
        this.f20136d = z10;
    }

    @Override // com.facebook.imagepipeline.producers.U
    public final void b(InterfaceC1088l interfaceC1088l, V v3) {
        this.c.b(new Y(this, interfaceC1088l, v3, this.f20136d, this.f20137e), v3);
    }
}
