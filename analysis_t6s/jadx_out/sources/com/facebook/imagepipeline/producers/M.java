package com.facebook.imagepipeline.producers;

import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class M implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f20105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X1.b f20106b;

    public M(Executor executor, X1.b bVar) {
        this.f20105a = executor;
        this.f20106b = bVar;
    }

    @Override // com.facebook.imagepipeline.producers.U
    public final void b(InterfaceC1088l interfaceC1088l, V v3) {
        C1081e c1081e = (C1081e) v3;
        W w = c1081e.c;
        com.facebook.imagepipeline.request.b bVar = c1081e.f20151a;
        c1081e.j(TmpStorage.FLAG_LOCAL, "fetch");
        L l3 = new L(this, interfaceC1088l, w, v3, e(), bVar, w, v3);
        c1081e.a(new C1093q(l3, 3));
        this.f20105a.execute(l3);
    }

    public final Z2.g c(InputStream inputStream, int i3) {
        p276x2.c cVarW;
        X1.b bVar = this.f20106b;
        try {
            if (i3 <= 0) {
                bVar.getClass();
                kotlin.jvm.internal.h.g(inputStream, "inputStream");
                b3.p pVar = (b3.p) bVar.f5600b;
                b3.r rVar = new b3.r(pVar, pVar.j[0]);
                try {
                    ((A.n) bVar.c).r(inputStream, rVar);
                    b3.q qVarC = rVar.c();
                    rVar.close();
                    cVarW = p276x2.b.w(qVarC);
                } catch (Throwable th) {
                    rVar.close();
                    throw th;
                }
            } else {
                bVar.getClass();
                kotlin.jvm.internal.h.g(inputStream, "inputStream");
                b3.r rVar2 = new b3.r((b3.p) bVar.f5600b, i3);
                try {
                    ((A.n) bVar.c).r(inputStream, rVar2);
                    b3.q qVarC2 = rVar2.c();
                    rVar2.close();
                    cVarW = p276x2.b.w(qVarC2);
                } catch (Throwable th2) {
                    rVar2.close();
                    throw th2;
                }
            }
            p276x2.c cVar = cVarW;
            Z2.g gVar = new Z2.g(cVar);
            p242t2.a.b(inputStream);
            cVar.close();
            return gVar;
        } catch (Throwable th3) {
            p242t2.a.b(inputStream);
            p276x2.b.m(null);
            throw th3;
        }
    }

    public abstract Z2.g d(com.facebook.imagepipeline.request.b bVar);

    public abstract String e();
}
