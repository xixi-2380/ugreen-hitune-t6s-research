package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends AbstractC1095t {
    public final V c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T2.d f20164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1078b f20165f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(C1078b c1078b, InterfaceC1088l interfaceC1088l, V v3, int i3) {
        super(interfaceC1088l);
        this.f20165f = c1078b;
        this.c = v3;
        this.f20163d = i3;
        this.f20164e = ((C1081e) v3).f20151a.getResizeOptions();
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1095t, com.facebook.imagepipeline.producers.AbstractC1079c
    public final void f(Throwable th) {
        int i3 = this.f20163d + 1;
        V v3 = this.c;
        C1078b c1078b = this.f20165f;
        InterfaceC1088l interfaceC1088l = this.f20198b;
        if (c1078b.c(i3, interfaceC1088l, v3)) {
            return;
        }
        ((AbstractC1079c) interfaceC1088l).e(th);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void h(int i3, Object obj) {
        Z2.g gVar = (Z2.g) obj;
        InterfaceC1088l interfaceC1088l = this.f20198b;
        if (gVar != null && (AbstractC1079c.b(i3) || com.ugreen.unisdk.h6magic.custom.ota.a.P(gVar, this.f20164e))) {
            ((AbstractC1079c) interfaceC1088l).g(i3, gVar);
            return;
        }
        if (AbstractC1079c.a(i3)) {
            Z2.g.c(gVar);
            if (this.f20165f.c(this.f20163d + 1, interfaceC1088l, this.c)) {
                return;
            }
            ((AbstractC1079c) interfaceC1088l).g(1, null);
        }
    }
}
