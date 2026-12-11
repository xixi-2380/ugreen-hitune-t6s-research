package com.facebook.imagepipeline.producers;

import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Q implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f20120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20121b;

    public Q(Executor executor) {
        kotlin.jvm.internal.h.g(executor, "executor");
        this.f20120a = executor;
        this.f20121b = new ArrayDeque();
    }

    public void a(Exception exc) {
        AbstractC1100y abstractC1100y = (AbstractC1100y) this.f20120a;
        W wA = abstractC1100y.a();
        V v3 = abstractC1100y.f20211b;
        wA.k(v3, "NetworkFetchProducer", exc, null);
        abstractC1100y.a().b(v3, "NetworkFetchProducer", false);
        ((C1081e) v3).j("network", "default");
        ((AbstractC1079c) abstractC1100y.f20210a).e(exc);
    }

    public void b(InputStream inputStream, int i3) throws Throwable {
        b3.r rVar;
        p058e3.a.s();
        C1097v c1097v = (C1097v) this.f20121b;
        AbstractC1100y abstractC1100y = (AbstractC1100y) this.f20120a;
        X1.b bVar = (X1.b) c1097v.f20203b;
        b3.n nVar = (b3.n) c1097v.c;
        if (i3 > 0) {
            bVar.getClass();
            rVar = new b3.r((b3.p) bVar.f5600b, i3);
        } else {
            bVar.getClass();
            b3.p pVar = (b3.p) bVar.f5600b;
            rVar = new b3.r(pVar, pVar.j[0]);
        }
        byte[] bArr = (byte[]) nVar.mo510get(16384);
        while (true) {
            try {
                int i10 = inputStream.read(bArr);
                if (i10 < 0) {
                    ((AbstractC1080d) c1097v.f20204d).onFetchCompletion(abstractC1100y, rVar.c);
                    c1097v.d(rVar, abstractC1100y);
                    nVar.release(bArr);
                    rVar.close();
                    p058e3.a.s();
                    return;
                }
                if (i10 > 0) {
                    rVar.write(bArr, 0, i10);
                    c1097v.e(rVar, abstractC1100y);
                    int i11 = rVar.c;
                    ((AbstractC1079c) abstractC1100y.f20210a).i(i3 > 0 ? i11 / i3 : 1.0f - ((float) Math.exp(((double) (-i11)) / 50000.0d)));
                }
            } catch (Throwable th) {
                nVar.release(bArr);
                rVar.close();
                throw th;
            }
        }
    }

    public Q(C1097v c1097v, AbstractC1100y abstractC1100y) {
        this.f20121b = c1097v;
        this.f20120a = abstractC1100y;
    }
}
