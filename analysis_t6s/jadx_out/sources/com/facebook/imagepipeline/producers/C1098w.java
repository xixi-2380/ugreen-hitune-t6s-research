package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1098w extends AbstractC1095t {
    public final V c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p242t2.f f20205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.g f20206e;

    public C1098w(InterfaceC1088l interfaceC1088l, V v3, p242t2.f fVar, com.facebook.imagepipeline.cache.g gVar) {
        super(interfaceC1088l);
        this.c = v3;
        this.f20205d = fVar;
        this.f20206e = gVar;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void h(int i3, Object obj) {
        Z2.g encodedImage = (Z2.g) obj;
        InterfaceC1088l interfaceC1088l = this.f20198b;
        V v3 = this.c;
        C1081e c1081e = (C1081e) v3;
        W w = c1081e.c;
        W w3 = c1081e.c;
        w.c(v3, "DiskCacheWriteProducer");
        if (!AbstractC1079c.b(i3) && encodedImage != null && (i3 & 10) == 0) {
            encodedImage.C();
            if (encodedImage.f6488b != Q2.c.c) {
                com.facebook.imagepipeline.request.b bVar = c1081e.f20151a;
                p192p2.e key = this.f20206e.i(bVar, c1081e.f20153d);
                U2.d dVar = (U2.d) this.f20205d.get();
                com.facebook.imagepipeline.cache.d dVarL = com.facebook.imagepipeline.nativecode.b.l(bVar, dVar.c(), dVar.b(), dVar.a());
                if (dVarL == null) {
                    w3.k(v3, "DiskCacheWriteProducer", new DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException("Got no disk cache for CacheChoice: " + Integer.valueOf(bVar.getCacheChoice().ordinal()).toString()), null);
                    ((AbstractC1079c) interfaceC1088l).g(i3, encodedImage);
                    return;
                }
                com.facebook.imagepipeline.cache.n nVar = dVarL.f20041g;
                kotlin.jvm.internal.h.g(key, "key");
                kotlin.jvm.internal.h.g(encodedImage, "encodedImage");
                p058e3.a.s();
                if (!Z2.g.B(encodedImage)) {
                    throw new IllegalStateException("Check failed.");
                }
                synchronized (nVar) {
                    if (!Z2.g.B(encodedImage)) {
                        throw new IllegalArgumentException();
                    }
                    Z2.g.c((Z2.g) nVar.f20063a.put(key, Z2.g.a(encodedImage)));
                    nVar.c();
                }
                Z2.g gVarA = Z2.g.a(encodedImage);
                try {
                    dVarL.f20039e.execute(new D4.t(5, dVarL, key, gVarA));
                } catch (Exception e10) {
                    p252u2.a.s(e10, "Failed to schedule disk-cache write for %s", key.f36973a);
                    nVar.e(key, encodedImage);
                    Z2.g.c(gVarA);
                }
                w3.i(v3, "DiskCacheWriteProducer", null);
                ((AbstractC1079c) interfaceC1088l).g(i3, encodedImage);
                return;
            }
        }
        w3.i(v3, "DiskCacheWriteProducer", null);
        ((AbstractC1079c) interfaceC1088l).g(i3, encodedImage);
    }
}
