package com.facebook.imagepipeline.cache;

import b3.q;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.common.cache.AbstractC1170i;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20032b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20033d;

    public /* synthetic */ b(int i3, Object obj, Object obj2, Object obj3) {
        this.f20031a = i3;
        this.f20032b = obj;
        this.c = obj2;
        this.f20033d = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws InterruptedException {
        switch (this.f20031a) {
            case 0:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f20032b;
                d dVar = (d) this.c;
                p192p2.e eVar = (p192p2.e) this.f20033d;
                String str = eVar.f36973a;
                m mVar = dVar.f20040f;
                if (atomicBoolean.get()) {
                    throw new CancellationException();
                }
                Z2.g gVarB = dVar.f20041g.b(eVar);
                if (gVarB != null) {
                    p252u2.a.p(d.class, "Found image for %s in staging area", str);
                    mVar.getClass();
                } else {
                    p252u2.a.p(d.class, "Did not find image for %s in staging area", str);
                    mVar.getClass();
                    try {
                        q qVarC = dVar.c(eVar);
                        if (qVarC == null) {
                            return null;
                        }
                        p276x2.c cVarW = p276x2.b.w(qVarC);
                        kotlin.jvm.internal.h.f(cVarW, "of(...)");
                        try {
                            Z2.g gVar = new Z2.g(cVarW);
                            cVarW.close();
                            gVarB = gVar;
                        } catch (Throwable th) {
                            cVarW.close();
                            throw th;
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (!Thread.interrupted()) {
                    return gVarB;
                }
                if (p252u2.a.f37781a.a(2)) {
                    p252u2.b.b(2, d.class.getSimpleName(), "Host thread was interrupted, decreasing reference count");
                }
                gVarB.close();
                throw new InterruptedException();
            case 1:
                return ReactHostImpl.destroy$lambda$11((ReactHostImpl) this.f20032b, (String) this.c, (Exception) this.f20033d);
            default:
                return ((AbstractC1170i) this.f20032b).reload(this.c, this.f20033d).get();
        }
    }
}
