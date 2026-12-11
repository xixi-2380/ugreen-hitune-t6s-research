package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import bolts.ExecutorException;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.hermes.intl.Constants;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1097v implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20203b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20204d;

    public /* synthetic */ C1097v(Object obj, p276x2.d dVar, Object obj2, int i3) {
        this.f20202a = i3;
        this.f20203b = obj;
        this.c = dVar;
        this.f20204d = obj2;
    }

    public static Map c(W w, V v3, boolean z10, int i3) {
        if (w.e(v3, "DiskCacheProducer")) {
            return z10 ? ImmutableMap.of("cached_value_found", String.valueOf(z10), "encodedImageSize", String.valueOf(i3)) : ImmutableMap.of("cached_value_found", String.valueOf(z10));
        }
        return null;
    }

    public static void g(b3.r rVar, int i3, T2.a aVar, InterfaceC1088l interfaceC1088l) throws Throwable {
        p276x2.c cVarW = p276x2.b.w(rVar.c());
        Z2.g gVar = null;
        try {
            Z2.g gVar2 = new Z2.g(cVarW);
            try {
                gVar2.f6494i = aVar;
                gVar2.r();
                ((AbstractC1079c) interfaceC1088l).g(i3, gVar2);
                gVar2.close();
                cVarW.close();
            } catch (Throwable th) {
                th = th;
                gVar = gVar2;
                Z2.g.c(gVar);
                p276x2.b.m(cVarW);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.facebook.imagepipeline.producers.U
    public final void b(InterfaceC1088l interfaceC1088l, V v3) {
        p132k1.f fVarB;
        boolean z10;
        switch (this.f20202a) {
            case 0:
                C1081e c1081e = (C1081e) v3;
                com.facebook.imagepipeline.request.b bVar = c1081e.f20151a;
                W w = c1081e.c;
                if (!bVar.isCacheEnabled(16)) {
                    f(interfaceC1088l, v3);
                    return;
                }
                w.c(v3, "DiskCacheProducer");
                p192p2.e eVarI = ((com.facebook.imagepipeline.cache.g) this.c).i(bVar, c1081e.f20153d);
                U2.d dVar = (U2.d) ((p242t2.f) this.f20203b).get();
                com.facebook.imagepipeline.cache.d dVarL = com.facebook.imagepipeline.nativecode.b.l(bVar, dVar.c(), dVar.b(), dVar.a());
                if (dVarL == null) {
                    w.k(v3, "DiskCacheProducer", new DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException("Got no disk cache for CacheChoice: " + Integer.valueOf(bVar.getCacheChoice().ordinal()).toString()), null);
                    f(interfaceC1088l, v3);
                    return;
                }
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                String str = eVarI.f36973a;
                p058e3.a.s();
                Z2.g gVarB = dVarL.f20041g.b(eVarI);
                if (gVarB == null) {
                    try {
                        fVarB = p132k1.f.a(new com.facebook.imagepipeline.cache.b(0, atomicBoolean, dVarL, eVarI), dVarL.f20038d);
                    } catch (Exception e10) {
                        p252u2.a.s(e10, "Failed to schedule disk-cache read for %s", str);
                        fVarB = p132k1.f.b(e10);
                    }
                    break;
                } else {
                    p252u2.a.p(com.facebook.imagepipeline.cache.d.class, "Found image for %s in staging area", str);
                    dVarL.f20040f.getClass();
                    fVarB = new p132k1.f();
                    if (!fVarB.g(gVarB)) {
                        throw new IllegalStateException("Cannot set the result of a completed task.");
                    }
                    kotlin.jvm.internal.h.f(fVarB, "forResult(...)");
                }
                C1096u c1096u = new C1096u(this, w, v3, interfaceC1088l);
                fVarB.getClass();
                p132k1.b bVar2 = p132k1.f.f33725h;
                com.ugreen.unisdk.h6magic.custom.ota.e eVar = new com.ugreen.unisdk.h6magic.custom.ota.e(15);
                synchronized (fVarB.f33727a) {
                    try {
                        synchronized (fVarB.f33727a) {
                            z10 = fVarB.f33728b;
                            break;
                        }
                        if (!z10) {
                            fVarB.f33731f.add(new p132k1.e(eVar, c1096u, bVar2));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z10) {
                    try {
                        bVar2.execute(new H4.j(eVar, c1096u, fVarB, 9, false));
                    } catch (Exception e11) {
                        eVar.o(new ExecutorException(e11));
                    }
                    break;
                }
                c1081e.a(new C1093q(atomicBoolean, 1));
                return;
            case 1:
                C1081e c1081e2 = (C1081e) v3;
                if (c1081e2.f20154e.getValue() < ImageRequest$RequestLevel.DISK_CACHE.getValue()) {
                    ((U) this.f20204d).b(c1081e2.f20151a.isCacheEnabled(32) ? new C1098w(interfaceC1088l, v3, (p242t2.f) this.f20203b, (com.facebook.imagepipeline.cache.g) this.c) : interfaceC1088l, v3);
                    return;
                } else {
                    c1081e2.j("disk", "nil-result_write");
                    ((AbstractC1079c) interfaceC1088l).g(1, null);
                    return;
                }
            case 2:
                ((C1081e) v3).c.c(v3, "NetworkFetchProducer");
                AbstractC1080d abstractC1080d = (AbstractC1080d) this.f20204d;
                AbstractC1100y abstractC1100yCreateFetchState = abstractC1080d.createFetchState(interfaceC1088l, v3);
                abstractC1080d.fetch(abstractC1100yCreateFetchState, new Q(this, abstractC1100yCreateFetchState));
                return;
            case 3:
                com.facebook.imagepipeline.cache.j jVar = (com.facebook.imagepipeline.cache.j) this.f20203b;
                C1097v c1097v = (C1097v) this.f20204d;
                C1081e c1081e3 = (C1081e) v3;
                W w3 = c1081e3.c;
                com.facebook.imagepipeline.request.b bVar3 = c1081e3.f20151a;
                Object obj = c1081e3.f20153d;
                com.facebook.imagepipeline.request.d postprocessor = bVar3.getPostprocessor();
                if (postprocessor == null || postprocessor.getPostprocessorCacheKey() == null) {
                    c1097v.b(interfaceC1088l, v3);
                    return;
                }
                w3.c(v3, "PostprocessedBitmapMemoryCacheProducer");
                com.facebook.imagepipeline.cache.a aVarK = ((com.facebook.imagepipeline.cache.g) this.c).k(bVar3, obj);
                p276x2.b bVar4 = bVar3.isCacheEnabled(1) ? jVar.get(aVarK) : null;
                if (bVar4 == null) {
                    C1085i c1085i = new C1085i(interfaceC1088l, aVarK, jVar, bVar3.isCacheEnabled(2));
                    w3.i(v3, "PostprocessedBitmapMemoryCacheProducer", w3.e(v3, "PostprocessedBitmapMemoryCacheProducer") ? ImmutableMap.of("cached_value_found", Constants.CASEFIRST_FALSE) : null);
                    c1097v.b(c1085i, v3);
                    return;
                }
                w3.i(v3, "PostprocessedBitmapMemoryCacheProducer", w3.e(v3, "PostprocessedBitmapMemoryCacheProducer") ? ImmutableMap.of("cached_value_found", "true") : null);
                w3.b(v3, "PostprocessedBitmapMemoryCacheProducer", true);
                c1081e3.j("memory_bitmap", "postprocessed");
                AbstractC1079c abstractC1079c = (AbstractC1079c) interfaceC1088l;
                abstractC1079c.i(1.0f);
                abstractC1079c.g(1, bVar4);
                bVar4.close();
                return;
            default:
                C1081e c1081e4 = (C1081e) v3;
                W w10 = c1081e4.c;
                com.facebook.imagepipeline.request.d postprocessor2 = c1081e4.f20151a.getPostprocessor();
                postprocessor2.getClass();
                ((U) this.f20203b).b(new C1077a(new T(this, interfaceC1088l, w10, postprocessor2, v3), 1), v3);
                return;
        }
    }

    public void d(b3.r rVar, AbstractC1100y abstractC1100y) throws Throwable {
        int i3 = rVar.c;
        W wA = abstractC1100y.a();
        V v3 = abstractC1100y.f20211b;
        Map extraMap = !wA.e(v3, "NetworkFetchProducer") ? null : ((AbstractC1080d) this.f20204d).getExtraMap(abstractC1100y, i3);
        W wA2 = abstractC1100y.a();
        wA2.i(v3, "NetworkFetchProducer", extraMap);
        wA2.b(v3, "NetworkFetchProducer", true);
        ((C1081e) v3).j("network", "default");
        g(rVar, 1 | abstractC1100y.f20212d, abstractC1100y.f20213e, abstractC1100y.f20210a);
    }

    public void e(b3.r rVar, AbstractC1100y abstractC1100y) throws Throwable {
        V v3 = abstractC1100y.f20211b;
        C1081e c1081e = (C1081e) v3;
        boolean zShouldPropagate = false;
        if (c1081e.f20159l.f5122o != null && c1081e.f()) {
            zShouldPropagate = ((AbstractC1080d) this.f20204d).shouldPropagate(abstractC1100y);
        }
        if (zShouldPropagate) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - abstractC1100y.c >= 100) {
                abstractC1100y.c = jUptimeMillis;
                abstractC1100y.a().a(v3);
                g(rVar, abstractC1100y.f20212d, abstractC1100y.f20213e, abstractC1100y.f20210a);
            }
        }
    }

    public void f(InterfaceC1088l interfaceC1088l, V v3) {
        C1081e c1081e = (C1081e) v3;
        if (c1081e.f20154e.getValue() < ImageRequest$RequestLevel.DISK_CACHE.getValue()) {
            ((C1097v) this.f20204d).b(interfaceC1088l, v3);
        } else {
            c1081e.j("disk", "nil-result_read");
            ((AbstractC1079c) interfaceC1088l).g(1, null);
        }
    }

    public C1097v(U u3, S2.b bVar, Executor executor) {
        this.f20202a = 4;
        u3.getClass();
        this.f20203b = u3;
        this.c = bVar;
        executor.getClass();
        this.f20204d = executor;
    }
}
