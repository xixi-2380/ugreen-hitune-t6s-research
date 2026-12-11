package com.facebook.imagepipeline.producers;

import com.facebook.common.internal.ImmutableMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class X implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y f20128a;

    public X(Y y6) {
        this.f20128a = y6;
    }

    @Override // com.facebook.imagepipeline.producers.E
    public final void a(Z2.g gVar, int i3) throws Throwable {
        Y y6 = this.f20128a;
        InterfaceC1088l interfaceC1088l = y6.f20198b;
        if (gVar == null) {
            ((AbstractC1079c) interfaceC1088l).g(i3, null);
            return;
        }
        p072f3.b bVar = y6.f20129d;
        gVar.C();
        p072f3.a aVarCreateImageTranscoder = bVar.createImageTranscoder(gVar.f6488b, y6.c);
        aVarCreateImageTranscoder.getClass();
        V v3 = y6.f20130e;
        C1081e c1081e = (C1081e) v3;
        c1081e.c.c(v3, "ResizeAndRotateProducer");
        com.facebook.imagepipeline.request.b bVar2 = c1081e.f20151a;
        X1.b bVar3 = y6.f20133h.f20135b;
        bVar3.getClass();
        b3.p pVar = (b3.p) bVar3.f5600b;
        b3.r rVar = new b3.r(pVar, pVar.j[0]);
        try {
            try {
                T2.e rotationOptions = bVar2.getRotationOptions();
                T2.d resizeOptions = bVar2.getResizeOptions();
                gVar.C();
                A3.e eVarD = aVarCreateImageTranscoder.d(gVar, rVar, rotationOptions, resizeOptions, gVar.j);
                int i10 = eVarD.f55b;
                if (i10 == 2) {
                    throw new RuntimeException("Error while transcoding the image");
                }
                ImmutableMap immutableMapM = y6.m(gVar, bVar2.getResizeOptions(), eVarD, aVarCreateImageTranscoder.a());
                p276x2.c cVarW = p276x2.b.w(rVar.c());
                try {
                    Z2.g gVar2 = new Z2.g(cVarW);
                    gVar2.f6488b = Q2.b.f4175a;
                    try {
                        gVar2.r();
                        ((C1081e) v3).c.i(v3, "ResizeAndRotateProducer", immutableMapM);
                        if (i10 != 1) {
                            i3 |= 16;
                        }
                        ((AbstractC1079c) interfaceC1088l).g(i3, gVar2);
                        gVar2.close();
                        cVarW.close();
                        rVar.close();
                    } catch (Throwable th) {
                        gVar2.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    p276x2.b.m(cVarW);
                    throw th2;
                }
            } catch (Exception e10) {
                ((C1081e) v3).c.k(v3, "ResizeAndRotateProducer", e10, null);
                if (AbstractC1079c.a(i3)) {
                    ((AbstractC1079c) interfaceC1088l).e(e10);
                }
                rVar.close();
            }
        } catch (Throwable th3) {
            rVar.close();
            throw th3;
        }
    }
}
