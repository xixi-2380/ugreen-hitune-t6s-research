package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1087k extends AbstractC1095t {
    public final V c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f20177d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1087k(c0 c0Var, InterfaceC1088l interfaceC1088l, V v3) {
        super(interfaceC1088l);
        this.f20177d = c0Var;
        this.c = v3;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1095t, com.facebook.imagepipeline.producers.AbstractC1079c
    public final void f(Throwable th) {
        ((f0) this.f20177d.c).b(this.f20198b, this.c);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void h(int i3, Object obj) {
        Z2.g gVar = (Z2.g) obj;
        V v3 = this.c;
        com.facebook.imagepipeline.request.b bVar = ((C1081e) v3).f20151a;
        boolean zA = AbstractC1079c.a(i3);
        boolean zP = com.ugreen.unisdk.h6magic.custom.ota.a.P(gVar, bVar.getResizeOptions());
        InterfaceC1088l interfaceC1088l = this.f20198b;
        if (gVar != null && (zP || bVar.getLocalThumbnailPreviewsEnabled())) {
            if (zA && zP) {
                ((AbstractC1079c) interfaceC1088l).g(i3, gVar);
            } else {
                ((AbstractC1079c) interfaceC1088l).g(i3 & (-2), gVar);
            }
        }
        if (!zA || zP || bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
            return;
        }
        Z2.g.c(gVar);
        ((f0) this.f20177d.c).b(interfaceC1088l, v3);
    }
}
