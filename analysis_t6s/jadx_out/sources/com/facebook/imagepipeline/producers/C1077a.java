package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1077a extends AbstractC1095t {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1077a(InterfaceC1088l interfaceC1088l, int i3) {
        super(interfaceC1088l);
        this.c = i3;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void h(int i3, Object obj) throws Throwable {
        switch (this.c) {
            case 0:
                Z2.g gVar = (Z2.g) obj;
                InterfaceC1088l interfaceC1088l = this.f20198b;
                if (gVar == null) {
                    ((AbstractC1079c) interfaceC1088l).g(i3, null);
                    return;
                }
                if (!Z2.g.v(gVar)) {
                    gVar.r();
                }
                ((AbstractC1079c) interfaceC1088l).g(i3, gVar);
                return;
            case 1:
                p276x2.b bVar = (p276x2.b) obj;
                if (AbstractC1079c.b(i3)) {
                    return;
                }
                ((AbstractC1079c) this.f20198b).g(i3, bVar);
                return;
            case 2:
                Z2.g gVar2 = (Z2.g) obj;
                p276x2.b bVarL = null;
                try {
                    if (Z2.g.B(gVar2) && gVar2 != null) {
                        bVarL = p276x2.b.l(gVar2.f6487a);
                    }
                    ((AbstractC1079c) this.f20198b).g(i3, bVarL);
                    return;
                } finally {
                    p276x2.b.m(bVarL);
                }
            default:
                if (AbstractC1079c.a(i3)) {
                    ((AbstractC1079c) this.f20198b).g(i3, null);
                    return;
                }
                return;
        }
    }
}
