package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1099x extends AbstractC1095t {
    public final com.facebook.imagepipeline.cache.j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p192p2.e f20207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f20209f;

    public C1099x(InterfaceC1088l interfaceC1088l, com.facebook.imagepipeline.cache.j jVar, p192p2.e eVar, boolean z10) {
        super(interfaceC1088l);
        this.c = jVar;
        this.f20207d = eVar;
        this.f20208e = z10;
        this.f20209f = true;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void h(int i3, Object obj) {
        Z2.g gVar = (Z2.g) obj;
        try {
            p058e3.a.s();
            boolean zB = AbstractC1079c.b(i3);
            InterfaceC1088l interfaceC1088l = this.f20198b;
            if (!zB && gVar != null) {
                if (!((i3 & 10) != 0)) {
                    gVar.C();
                    if (gVar.f6488b != Q2.c.c) {
                        p276x2.b bVarL = p276x2.b.l(gVar.f6487a);
                        if (bVarL != null) {
                            try {
                                p276x2.b bVarB = (this.f20209f && this.f20208e) ? this.c.b(this.f20207d, bVarL) : null;
                                bVarL.close();
                                if (bVarB != null) {
                                    try {
                                        Z2.g gVar2 = new Z2.g(bVarB);
                                        gVar2.d(gVar);
                                        bVarB.close();
                                        try {
                                            ((AbstractC1079c) interfaceC1088l).i(1.0f);
                                            ((AbstractC1079c) interfaceC1088l).g(i3, gVar2);
                                            gVar2.close();
                                            p058e3.a.s();
                                            return;
                                        } catch (Throwable th) {
                                            gVar2.close();
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        bVarB.close();
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                bVarL.close();
                                throw th3;
                            }
                        }
                        ((AbstractC1079c) interfaceC1088l).g(i3, gVar);
                        p058e3.a.s();
                        return;
                    }
                }
            }
            ((AbstractC1079c) interfaceC1088l).g(i3, gVar);
            p058e3.a.s();
        } catch (Throwable th4) {
            p058e3.a.s();
            throw th4;
        }
    }
}
