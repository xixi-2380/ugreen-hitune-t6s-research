package com.facebook.imagepipeline.producers;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1096u implements p132k1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W f20199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V f20200b;
    public final /* synthetic */ InterfaceC1088l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1097v f20201d;

    public C1096u(C1097v c1097v, W w, V v3, InterfaceC1088l interfaceC1088l) {
        this.f20201d = c1097v;
        this.f20199a = w;
        this.f20200b = v3;
        this.c = interfaceC1088l;
    }

    @Override // p132k1.d
    public final void a(p132k1.f fVar) {
        boolean z10;
        Object obj;
        C1097v c1097v = this.f20201d;
        InterfaceC1088l interfaceC1088l = this.c;
        W w = this.f20199a;
        V v3 = this.f20200b;
        synchronized (fVar.f33727a) {
            z10 = fVar.c;
        }
        if (z10 || (fVar.d() && (fVar.c() instanceof CancellationException))) {
            w.g(v3, "DiskCacheProducer");
            ((AbstractC1079c) interfaceC1088l).c();
            return;
        }
        if (fVar.d()) {
            w.k(v3, "DiskCacheProducer", fVar.c(), null);
            ((C1097v) c1097v.f20204d).b(interfaceC1088l, v3);
            return;
        }
        synchronized (fVar.f33727a) {
            obj = fVar.f33729d;
        }
        Z2.g gVar = (Z2.g) obj;
        if (gVar == null) {
            w.i(v3, "DiskCacheProducer", C1097v.c(w, v3, false, 0));
            ((C1097v) c1097v.f20204d).b(interfaceC1088l, v3);
            return;
        }
        w.i(v3, "DiskCacheProducer", C1097v.c(w, v3, true, gVar.n()));
        w.b(v3, "DiskCacheProducer", true);
        ((C1081e) v3).j("disk", "default");
        AbstractC1079c abstractC1079c = (AbstractC1079c) interfaceC1088l;
        abstractC1079c.i(1.0f);
        abstractC1079c.g(1, gVar);
        gVar.close();
    }
}
