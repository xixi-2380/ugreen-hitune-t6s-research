package com.facebook.imagepipeline.cache;

import b3.p;
import b3.q;
import b3.r;
import com.airbnb.lottie.CallableC1028d;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.cache.disk.j f20036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X1.b f20037b;
    public final A.n c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f20038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f20039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f20040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f20041g;

    public d(com.facebook.cache.disk.j fileCache, X1.b bVar, A.n nVar, Executor readExecutor, Executor writeExecutor, m imageCacheStatsTracker) {
        kotlin.jvm.internal.h.g(fileCache, "fileCache");
        kotlin.jvm.internal.h.g(readExecutor, "readExecutor");
        kotlin.jvm.internal.h.g(writeExecutor, "writeExecutor");
        kotlin.jvm.internal.h.g(imageCacheStatsTracker, "imageCacheStatsTracker");
        this.f20036a = fileCache;
        this.f20037b = bVar;
        this.c = nVar;
        this.f20038d = readExecutor;
        this.f20039e = writeExecutor;
        this.f20040f = imageCacheStatsTracker;
        n nVar2 = new n();
        nVar2.f20063a = new HashMap();
        this.f20041g = nVar2;
    }

    public final void a() {
        this.f20041g.a();
        try {
            p132k1.f.a(new c(this, 0), this.f20039e);
        } catch (Exception e10) {
            p252u2.a.s(e10, "Failed to schedule disk-cache clear", new Object[0]);
            p132k1.f.b(e10);
        }
    }

    public final boolean b(p192p2.e eVar) {
        n nVar = this.f20041g;
        synchronized (nVar) {
            if (nVar.f20063a.containsKey(eVar)) {
                Z2.g gVar = (Z2.g) nVar.f20063a.get(eVar);
                synchronized (gVar) {
                    if (Z2.g.B(gVar)) {
                        return true;
                    }
                    nVar.f20063a.remove(eVar);
                    p252u2.a.r(n.class, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(gVar)), eVar.f36973a, Integer.valueOf(System.identityHashCode(eVar)));
                }
            }
            if (((com.facebook.cache.disk.h) this.f20036a).e(eVar)) {
                return true;
            }
            m mVar = this.f20040f;
            Z2.g gVarB = this.f20041g.b(eVar);
            if (gVarB != null) {
                gVarB.close();
                p252u2.a.p(d.class, "Found image for %s in staging area", eVar.f36973a);
                mVar.getClass();
                return true;
            }
            p252u2.a.p(d.class, "Did not find image for %s in staging area", eVar.f36973a);
            mVar.getClass();
            try {
                return ((com.facebook.cache.disk.h) this.f20036a).d(eVar);
            } catch (Exception unused) {
                return false;
            }
        }
    }

    public final q c(p192p2.e eVar) throws IOException {
        String str = eVar.f36973a;
        m mVar = this.f20040f;
        try {
            p252u2.a.p(d.class, "Disk cache read for %s", str);
            p181o2.a aVarB = ((com.facebook.cache.disk.h) this.f20036a).b(eVar);
            if (aVarB == null) {
                p252u2.a.p(d.class, "Disk cache miss for %s", str);
                mVar.getClass();
                return null;
            }
            p252u2.a.p(d.class, "Found entry in disk cache for %s", str);
            mVar.getClass();
            FileInputStream fileInputStream = new FileInputStream(aVarB.f36233a);
            try {
                X1.b bVar = this.f20037b;
                r rVar = new r((p) bVar.f5600b, (int) aVarB.f36233a.length());
                try {
                    ((A.n) bVar.c).r(fileInputStream, rVar);
                    q qVarC = rVar.c();
                    rVar.close();
                    fileInputStream.close();
                    p252u2.a.p(d.class, "Successful read from disk cache for %s", str);
                    return qVarC;
                } catch (Throwable th) {
                    rVar.close();
                    throw th;
                }
            } catch (Throwable th2) {
                fileInputStream.close();
                throw th2;
            }
        } catch (IOException e10) {
            p252u2.a.s(e10, "Exception reading from cache for %s", str);
            mVar.getClass();
            throw e10;
        }
    }

    public final void d(p192p2.e key) {
        kotlin.jvm.internal.h.g(key, "key");
        this.f20041g.d(key);
        try {
            p132k1.f.a(new CallableC1028d(3, this, key), this.f20039e);
        } catch (Exception e10) {
            p252u2.a.s(e10, "Failed to schedule disk-cache remove for %s", key.f36973a);
            p132k1.f.b(e10);
        }
    }

    public final void e(p192p2.a aVar, Z2.g gVar) {
        p252u2.a.p(d.class, "About to write to disk-cache for key %s", aVar.a());
        try {
            ((com.facebook.cache.disk.h) this.f20036a).f(aVar, new F8.d(3, gVar, this));
            this.f20040f.getClass();
            p252u2.a.p(d.class, "Successful disk-cache write for key %s", aVar.a());
        } catch (IOException e10) {
            p252u2.a.s(e10, "Failed to write to disk-cache for key %s", aVar.a());
        }
    }
}
