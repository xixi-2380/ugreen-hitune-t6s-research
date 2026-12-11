package com.bumptech.glide.load.engine;

import C4.C0171f;
import android.os.SystemClock;
import android.util.Log;
import androidx.appcompat.widget.y1;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements s, u {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f19454h = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.jcajce.util.a f19455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p192p2.c f19456b;
    public final P1.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y1 f19457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0171f f19458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B5.b f19459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D1.e f19460g;

    public n(P1.e eVar, org.bouncycastle.jcajce.util.a aVar, Q1.e eVar2, Q1.e eVar3, Q1.e eVar4, Q1.e eVar5) {
        this.c = eVar;
        m mVar = new m(aVar);
        D1.e eVar6 = new D1.e(11);
        this.f19460g = eVar6;
        synchronized (this) {
            synchronized (eVar6) {
                eVar6.f803e = this;
            }
        }
        this.f19456b = new p192p2.c();
        this.f19455a = new org.bouncycastle.jcajce.util.a(23);
        y1 y1Var = new y1();
        y1Var.f8012g = p083g2.d.a(150, new p056e1.h(y1Var, 19));
        y1Var.f8007a = eVar2;
        y1Var.f8008b = eVar3;
        y1Var.c = eVar4;
        y1Var.f8009d = eVar5;
        y1Var.f8010e = this;
        y1Var.f8011f = this;
        this.f19457d = y1Var;
        B5.b bVar = new B5.b();
        bVar.c = p083g2.d.a(150, new Ac.e(bVar, 28));
        bVar.f320b = mVar;
        this.f19459f = bVar;
        this.f19458e = new C0171f(4);
        eVar.f3998d = this;
    }

    public static void c(String str, long j, t tVar) {
        StringBuilder sbR = D0.c.r(str, " in ");
        sbR.append(p071f2.h.a(j));
        sbR.append("ms, key: ");
        sbR.append(tVar);
        Log.v("Engine", sbR.toString());
    }

    public static void f(A a2) {
        if (!(a2 instanceof v)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((v) a2).d();
    }

    public final com.ugreen.unisdk.h6magic.jl.operate.c a(com.bumptech.glide.f fVar, Object obj, N1.d dVar, int i3, int i10, Class cls, Class cls2, Priority priority, l lVar, p071f2.b bVar, boolean z10, boolean z11, N1.g gVar, boolean z12, boolean z13, com.bumptech.glide.request.g gVar2, Executor executor) {
        long jElapsedRealtimeNanos;
        if (f19454h) {
            int i11 = p071f2.h.f30298b;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.f19456b.getClass();
        t tVar = new t(obj, dVar, i3, i10, bVar, cls, cls2, gVar);
        synchronized (this) {
            try {
                v vVarB = b(tVar, z12, jElapsedRealtimeNanos);
                if (vVarB == null) {
                    return g(fVar, obj, dVar, i3, i10, cls, cls2, priority, lVar, bVar, z10, z11, gVar, z12, z13, gVar2, executor, tVar, jElapsedRealtimeNanos);
                }
                gVar2.h(vVarB, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x008e */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bumptech.glide.load.engine.v b(com.bumptech.glide.load.engine.t r8, boolean r9, long r10) throws java.lang.Throwable {
        /*
            r7 = this;
            r0 = 0
            if (r9 != 0) goto L6
            r6 = r7
            goto L88
        L6:
            D1.e r9 = r7.f19460g
            monitor-enter(r9)
            java.lang.Object r1 = r9.c     // Catch: java.lang.Throwable -> L90
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L90
            java.lang.Object r1 = r1.get(r8)     // Catch: java.lang.Throwable -> L90
            com.bumptech.glide.load.engine.b r1 = (com.bumptech.glide.load.engine.C1034b) r1     // Catch: java.lang.Throwable -> L90
            if (r1 != 0) goto L18
            monitor-exit(r9)
            r2 = r0
            goto L2a
        L18:
            java.lang.Object r2 = r1.get()     // Catch: java.lang.Throwable -> L90
            com.bumptech.glide.load.engine.v r2 = (com.bumptech.glide.load.engine.v) r2     // Catch: java.lang.Throwable -> L90
            if (r2 != 0) goto L29
            r9.x(r1)     // Catch: java.lang.Throwable -> L24
            goto L29
        L24:
            r0 = move-exception
            r8 = r0
            r6 = r7
            goto L93
        L29:
            monitor-exit(r9)
        L2a:
            if (r2 == 0) goto L2f
            r2.b()
        L2f:
            if (r2 == 0) goto L3b
            boolean r9 = com.bumptech.glide.load.engine.n.f19454h
            if (r9 == 0) goto L3a
            java.lang.String r9 = "Loaded resource from active resources"
            c(r9, r10, r8)
        L3a:
            return r2
        L3b:
            P1.e r1 = r7.c
            monitor-enter(r1)
            java.util.LinkedHashMap r9 = r1.f30301a     // Catch: java.lang.Throwable -> L89
            java.lang.Object r9 = r9.remove(r8)     // Catch: java.lang.Throwable -> L89
            f2.i r9 = (p071f2.i) r9     // Catch: java.lang.Throwable -> L89
            if (r9 != 0) goto L4b
            monitor-exit(r1)
            r9 = r0
            goto L56
        L4b:
            long r2 = r1.c     // Catch: java.lang.Throwable -> L89
            int r4 = r9.f30300b     // Catch: java.lang.Throwable -> L89
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L89
            long r2 = r2 - r4
            r1.c = r2     // Catch: java.lang.Throwable -> L89
            java.lang.Object r9 = r9.f30299a     // Catch: java.lang.Throwable -> L89
            monitor-exit(r1)
        L56:
            r2 = r9
            com.bumptech.glide.load.engine.A r2 = (com.bumptech.glide.load.engine.A) r2
            if (r2 != 0) goto L5f
            r6 = r7
            r5 = r8
            r2 = r0
            goto L72
        L5f:
            boolean r9 = r2 instanceof com.bumptech.glide.load.engine.v
            if (r9 == 0) goto L68
            com.bumptech.glide.load.engine.v r2 = (com.bumptech.glide.load.engine.v) r2
            r6 = r7
            r5 = r8
            goto L72
        L68:
            com.bumptech.glide.load.engine.v r1 = new com.bumptech.glide.load.engine.v
            r3 = 1
            r4 = 1
            r6 = r7
            r5 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            r2 = r1
        L72:
            if (r2 == 0) goto L7c
            r2.b()
            D1.e r8 = r6.f19460g
            r8.d(r5, r2)
        L7c:
            if (r2 == 0) goto L88
            boolean r8 = com.bumptech.glide.load.engine.n.f19454h
            if (r8 == 0) goto L87
            java.lang.String r8 = "Loaded resource from cache"
            c(r8, r10, r5)
        L87:
            return r2
        L88:
            return r0
        L89:
            r0 = move-exception
            r6 = r7
        L8b:
            r8 = r0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8e
            throw r8
        L8e:
            r0 = move-exception
            goto L8b
        L90:
            r0 = move-exception
            r6 = r7
        L92:
            r8 = r0
        L93:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L95
            throw r8
        L95:
            r0 = move-exception
            goto L92
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.n.b(com.bumptech.glide.load.engine.t, boolean, long):com.bumptech.glide.load.engine.v");
    }

    public final synchronized void d(r rVar, N1.d dVar, v vVar) {
        if (vVar != null) {
            try {
                if (vVar.f19493a) {
                    this.f19460g.d(dVar, vVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        org.bouncycastle.jcajce.util.a aVar = this.f19455a;
        aVar.getClass();
        rVar.getClass();
        HashMap map = (HashMap) aVar.f36565b;
        if (rVar.equals(map.get(dVar))) {
            map.remove(dVar);
        }
    }

    public final void e(N1.d dVar, v vVar) {
        D1.e eVar = this.f19460g;
        synchronized (eVar) {
            C1034b c1034b = (C1034b) ((HashMap) eVar.c).remove(dVar);
            if (c1034b != null) {
                c1034b.c = null;
                c1034b.clear();
            }
        }
        if (vVar.f19493a) {
        } else {
            this.f19458e.n(vVar, false);
        }
    }

    public final com.ugreen.unisdk.h6magic.jl.operate.c g(com.bumptech.glide.f fVar, Object obj, N1.d dVar, int i3, int i10, Class cls, Class cls2, Priority priority, l lVar, Map map, boolean z10, boolean z11, N1.g gVar, boolean z12, boolean z13, com.bumptech.glide.request.g gVar2, Executor executor, t tVar, long j) {
        Q1.e eVar;
        r rVar = (r) ((HashMap) this.f19455a.f36565b).get(tVar);
        if (rVar != null) {
            rVar.a(gVar2, executor);
            if (f19454h) {
                c("Added to existing load", j, tVar);
            }
            return new com.ugreen.unisdk.h6magic.jl.operate.c(this, gVar2, rVar);
        }
        r rVar2 = (r) ((com.google.common.reflect.x) this.f19457d.f8012g).acquire();
        synchronized (rVar2) {
            rVar2.k = tVar;
            rVar2.f19475l = z12;
            rVar2.f19476m = z13;
        }
        B5.b bVar = this.f19459f;
        j jVar = (j) ((com.google.common.reflect.x) bVar.c).acquire();
        int i11 = bVar.f319a;
        bVar.f319a = i11 + 1;
        g gVar3 = jVar.f19423a;
        m mVar = jVar.f19425d;
        gVar3.c = fVar;
        gVar3.f19401d = obj;
        gVar3.f19409n = dVar;
        gVar3.f19402e = i3;
        gVar3.f19403f = i10;
        gVar3.f19411p = lVar;
        gVar3.f19404g = cls;
        gVar3.f19405h = mVar;
        gVar3.k = cls2;
        gVar3.f19410o = priority;
        gVar3.f19406i = gVar;
        gVar3.j = map;
        gVar3.f19412q = z10;
        gVar3.f19413r = z11;
        jVar.f19429h = fVar;
        jVar.f19430i = dVar;
        jVar.j = priority;
        jVar.k = tVar;
        jVar.f19431l = i3;
        jVar.f19432m = i10;
        jVar.f19433n = lVar;
        jVar.f19434o = gVar;
        jVar.f19435p = rVar2;
        jVar.f19436q = i11;
        jVar.f19438s = DecodeJob$RunReason.INITIALIZE;
        jVar.f19440u = obj;
        org.bouncycastle.jcajce.util.a aVar = this.f19455a;
        aVar.getClass();
        ((HashMap) aVar.f36565b).put(tVar, rVar2);
        rVar2.a(gVar2, executor);
        synchronized (rVar2) {
            rVar2.f19483t = jVar;
            DecodeJob$Stage decodeJob$StageH = jVar.h(DecodeJob$Stage.INITIALIZE);
            if (decodeJob$StageH == DecodeJob$Stage.RESOURCE_CACHE || decodeJob$StageH == DecodeJob$Stage.DATA_CACHE) {
                eVar = rVar2.f19472g;
            } else {
                eVar = rVar2.f19476m ? rVar2.f19474i : rVar2.f19473h;
            }
            eVar.execute(jVar);
        }
        if (f19454h) {
            c("Started new load", j, tVar);
        }
        return new com.ugreen.unisdk.h6magic.jl.operate.c(this, gVar2, rVar2);
    }
}
