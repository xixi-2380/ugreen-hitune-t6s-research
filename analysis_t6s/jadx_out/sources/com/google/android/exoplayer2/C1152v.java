package com.google.android.exoplayer2;

import C4.AbstractC0166a;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.common.collect.C1196c1;
import com.google.common.collect.ImmutableList;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import p146l4.AbstractC2137a;

/* JADX INFO: renamed from: com.google.android.exoplayer2.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1152v implements Handler.Callback, p146l4.n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f20895A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f20896B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f20897C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f20899E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f20900F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f20901G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f20902H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public C1151u f20903I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f20904J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f20905K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f20906L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ExoPlaybackException f20907M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1135d[] f20908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC1135d[] f20909b;
    public final Ac.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p301z4.o f20910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1139h f20911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B4.f f20912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4.C f20913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HandlerThread f20914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Looper f20915i;
    public final h0 j;
    public final g0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f20916l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1140i f20917m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f20918n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C4.A f20919o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C1143l f20920p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final H f20921q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final M f20922r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C1138g f20923s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f20924t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Z f20925u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public N f20926v;
    public C1149s w;
    public boolean x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f20928z;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f20898D = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f20927y = false;

    public C1152v(AbstractC1135d[] abstractC1135dArr, Ac.c cVar, p301z4.o oVar, C1139h c1139h, B4.f fVar, int i3, M3.b bVar, Z z10, C1138g c1138g, long j, Looper looper, C4.A a2, C1143l c1143l) {
        this.f20920p = c1143l;
        this.f20908a = abstractC1135dArr;
        this.c = cVar;
        this.f20910d = oVar;
        this.f20911e = c1139h;
        this.f20912f = fVar;
        this.f20897C = i3;
        this.f20925u = z10;
        this.f20923s = c1138g;
        this.f20924t = j;
        this.f20919o = a2;
        this.f20916l = c1139h.f20807g;
        N nH = N.h(oVar);
        this.f20926v = nH;
        this.w = new C1149s(nH);
        this.f20909b = new AbstractC1135d[abstractC1135dArr.length];
        for (int i10 = 0; i10 < abstractC1135dArr.length; i10++) {
            AbstractC1135d abstractC1135d = abstractC1135dArr[i10];
            abstractC1135d.f20748d = i10;
            this.f20909b[i10] = abstractC1135d;
        }
        this.f20917m = new C1140i(this, a2);
        this.f20918n = new ArrayList();
        this.j = new h0();
        this.k = new g0();
        cVar.f158b = fVar;
        this.f20906L = true;
        Handler handler = new Handler(looper);
        this.f20921q = new H(bVar, handler);
        this.f20922r = new M(this, bVar, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f20914h = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f20915i = looper2;
        this.f20913g = a2.a(looper2, this);
    }

    public static Pair E(i0 i0Var, C1151u c1151u, boolean z10, int i3, boolean z11, h0 h0Var, g0 g0Var) {
        Object objF;
        i0 i0Var2 = c1151u.f20877a;
        if (i0Var.o()) {
            return null;
        }
        i0 i0Var3 = i0Var2.o() ? i0Var : i0Var2;
        try {
            Pair pairI = i0Var3.i(h0Var, g0Var, c1151u.f20878b, c1151u.c);
            if (!i0Var.equals(i0Var3)) {
                if (i0Var.b(pairI.first) == -1) {
                    if (!z10 || (objF = F(h0Var, g0Var, i3, z11, pairI.first, i0Var3, i0Var)) == null) {
                        return null;
                    }
                    return i0Var.i(h0Var, g0Var, i0Var.g(objF, g0Var).c, -9223372036854775807L);
                }
                if (i0Var3.g(pairI.first, g0Var).f20800f && i0Var3.m(g0Var.c, h0Var, 0L).f20822n == i0Var3.b(pairI.first)) {
                    return i0Var.i(h0Var, g0Var, i0Var.g(pairI.first, g0Var).c, c1151u.c);
                }
            }
            return pairI;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static Object F(h0 h0Var, g0 g0Var, int i3, boolean z10, Object obj, i0 i0Var, i0 i0Var2) {
        int iB = i0Var.b(obj);
        int iH = i0Var.h();
        int i10 = 0;
        int iD = iB;
        int iB2 = -1;
        while (i10 < iH && iB2 == -1) {
            h0 h0Var2 = h0Var;
            g0 g0Var2 = g0Var;
            int i11 = i3;
            boolean z11 = z10;
            i0 i0Var3 = i0Var;
            iD = i0Var3.d(iD, g0Var2, h0Var2, i11, z11);
            if (iD == -1) {
                break;
            }
            iB2 = i0Var2.b(i0Var3.l(iD));
            i10++;
            i0Var = i0Var3;
            g0Var = g0Var2;
            h0Var = h0Var2;
            i3 = i11;
            z10 = z11;
        }
        if (iB2 == -1) {
            return null;
        }
        return i0Var2.l(iB2);
    }

    public static void M(AbstractC1135d abstractC1135d, long j) {
        abstractC1135d.j = true;
        if (abstractC1135d instanceof p182o4.k) {
            p182o4.k kVar = (p182o4.k) abstractC1135d;
            AbstractC0166a.i(kVar.j);
            kVar.f36289z = j;
        }
    }

    public static boolean q(AbstractC1135d abstractC1135d) {
        return abstractC1135d.f20749e != 0;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8 A[PHI: r4 r5 r7
  0x00b8: PHI (r4v4 l4.q) = (r4v3 l4.q), (r4v10 l4.q) binds: [B:34:0x008d, B:36:0x00b2] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r5v2 long) = (r5v1 long), (r5v9 long) binds: [B:34:0x008d, B:36:0x00b2] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r7v3 long) = (r7v2 long), (r7v6 long) binds: [B:34:0x008d, B:36:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    public final void A(boolean z10, boolean z11, boolean z12, boolean z13) {
        long j;
        boolean z14;
        this.f20913g.f565a.removeMessages(2);
        this.f20907M = null;
        this.f20895A = false;
        C1140i c1140i = this.f20917m;
        c1140i.f20825b = false;
        C4.z zVar = (C4.z) c1140i.c;
        if (zVar.c) {
            zVar.a(zVar.c());
            zVar.c = false;
        }
        this.f20904J = 0L;
        for (AbstractC1135d abstractC1135d : this.f20908a) {
            try {
                b(abstractC1135d);
            } catch (ExoPlaybackException | RuntimeException e10) {
                AbstractC0166a.l("ExoPlayerImplInternal", "Disable failed.", e10);
            }
        }
        if (z10) {
            for (AbstractC1135d abstractC1135d2 : this.f20908a) {
                try {
                    abstractC1135d2.u();
                } catch (RuntimeException e11) {
                    AbstractC0166a.l("ExoPlayerImplInternal", "Reset failed.", e11);
                }
            }
        }
        this.f20902H = 0;
        N n6 = this.f20926v;
        p146l4.q qVar = n6.f20674b;
        long jLongValue = n6.f20688s;
        if (this.f20926v.f20674b.a()) {
            j = this.f20926v.c;
        } else {
            N n8 = this.f20926v;
            g0 g0Var = this.k;
            p146l4.q qVar2 = n8.f20674b;
            i0 i0Var = n8.f20673a;
            if (i0Var.o() || i0Var.g(qVar2.f35603a, g0Var).f20800f) {
                j = this.f20926v.c;
            } else {
                j = this.f20926v.f20688s;
            }
        }
        if (z11) {
            this.f20903I = null;
            Pair pairF = f(this.f20926v.f20673a);
            qVar = (p146l4.q) pairF.first;
            jLongValue = ((Long) pairF.second).longValue();
            j = -9223372036854775807L;
            if (qVar.equals(this.f20926v.f20674b)) {
                z14 = false;
            } else {
                z14 = true;
            }
        } else {
            z14 = false;
        }
        long j2 = jLongValue;
        p146l4.q qVar3 = qVar;
        this.f20921q.b();
        this.f20896B = false;
        N n10 = this.f20926v;
        i0 i0Var2 = n10.f20673a;
        int i3 = n10.f20676e;
        ExoPlaybackException exoPlaybackException = z13 ? null : n10.f20677f;
        p146l4.L l3 = z14 ? p146l4.L.f35556d : n10.f20679h;
        p301z4.o oVar = z14 ? this.f20910d : n10.f20680i;
        List listOf = z14 ? ImmutableList.of() : n10.j;
        N n11 = this.f20926v;
        this.f20926v = new N(i0Var2, qVar3, j, j2, i3, exoPlaybackException, false, l3, oVar, listOf, qVar3, n11.f20681l, n11.f20682m, n11.f20683n, j2, 0L, j2, this.f20901G, false);
        if (z12) {
            M m2 = this.f20922r;
            HashMap map = (HashMap) m2.f20667e;
            for (K k : map.values()) {
                try {
                    k.f20658a.k(k.f20659b);
                } catch (RuntimeException e12) {
                    AbstractC0166a.l("MediaSourceList", "Failed to release child source.", e12);
                }
                AbstractC2137a abstractC2137a = k.f20658a;
                D1.e eVar = k.c;
                abstractC2137a.n(eVar);
                k.f20658a.m(eVar);
            }
            map.clear();
            ((HashSet) m2.f20671i).clear();
            m2.f20664a = false;
        }
    }

    public final void B() {
        F f10 = this.f20921q.f20652h;
        this.f20928z = f10 != null && f10.f20630f.f20644h && this.f20927y;
    }

    public final void C(long j) {
        F f10 = this.f20921q.f20652h;
        if (f10 != null) {
            j += f10.f20637o;
        }
        this.f20904J = j;
        ((C4.z) this.f20917m.c).a(j);
        for (AbstractC1135d abstractC1135d : this.f20908a) {
            if (q(abstractC1135d)) {
                long j2 = this.f20904J;
                abstractC1135d.j = false;
                abstractC1135d.f20753i = j2;
                abstractC1135d.m(j2, false);
            }
        }
        for (F f11 = r0.f20652h; f11 != null; f11 = f11.f20634l) {
            for (p301z4.b bVar : f11.f20636n.c) {
            }
        }
    }

    public final void D(i0 i0Var, i0 i0Var2) {
        if (i0Var.o() && i0Var2.o()) {
            return;
        }
        ArrayList arrayList = this.f20918n;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            androidx.compose.foundation.text.o.A(arrayList.get(size));
            throw null;
        }
    }

    public final void G(long j, long j2) {
        C4.C c = this.f20913g;
        c.f565a.removeMessages(2);
        c.f565a.sendEmptyMessageAtTime(2, j + j2);
    }

    public final void H(boolean z10) throws ExoPlaybackException {
        p146l4.q qVar = this.f20921q.f20652h.f20630f.f20638a;
        long J8 = J(qVar, this.f20926v.f20688s, true, false);
        if (J8 != this.f20926v.f20688s) {
            N n6 = this.f20926v;
            this.f20926v = o(qVar, J8, n6.c, n6.f20675d, z10, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a0 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:21:0x0096, B:23:0x00a0, B:30:0x00ac, B:32:0x00b2, B:33:0x00b5, B:35:0x00bd, B:39:0x00cd, B:43:0x00d5), top: B:97:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ac A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:21:0x0096, B:23:0x00a0, B:30:0x00ac, B:32:0x00b2, B:33:0x00b5, B:35:0x00bd, B:39:0x00cd, B:43:0x00d5), top: B:97:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b2 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:21:0x0096, B:23:0x00a0, B:30:0x00ac, B:32:0x00b2, B:33:0x00b5, B:35:0x00bd, B:39:0x00cd, B:43:0x00d5), top: B:97:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd A[Catch: all -> 0x00a3, TRY_LEAVE, TryCatch #1 {all -> 0x00a3, blocks: (B:21:0x0096, B:23:0x00a0, B:30:0x00ac, B:32:0x00b2, B:33:0x00b5, B:35:0x00bd, B:39:0x00cd, B:43:0x00d5), top: B:97:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00de  */
    /* JADX WARN: Code duplicated, block: B:60:0x010f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0119  */
    /* JADX WARN: Code duplicated, block: B:64:0x011b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0124  */
    /* JADX WARN: Code duplicated, block: B:69:0x0127  */
    /* JADX WARN: Code duplicated, block: B:73:0x0131  */
    /* JADX WARN: Code duplicated, block: B:74:0x0134  */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, l4.o] */
    public final void I(C1151u c1151u) throws Throwable {
        long jLongValue;
        p146l4.q qVarL;
        long j;
        boolean z10;
        long j2;
        long j3;
        F f10;
        long jE;
        N n6;
        int i3;
        long j9;
        boolean z11;
        p146l4.q qVar;
        int i10;
        long j10;
        boolean z12;
        H h10;
        boolean z13;
        long J8;
        boolean z14;
        boolean z15;
        p146l4.q qVar2;
        long j11;
        C1152v c1152v = this;
        c1152v.w.a(1);
        Pair pairE = E(c1152v.f20926v.f20673a, c1151u, true, c1152v.f20897C, c1152v.f20898D, c1152v.j, c1152v.k);
        try {
            if (pairE != null) {
                Object obj = pairE.first;
                jLongValue = ((Long) pairE.second).longValue();
                long j12 = c1151u.c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                qVarL = c1152v.f20921q.l(c1152v.f20926v.f20673a, obj, jLongValue);
                if (qVarL.a()) {
                    c1152v.f20926v.f20673a.g(qVarL.f35603a, c1152v.k);
                    if (c1152v.k.c(qVarL.f35604b) == qVarL.c) {
                        c1152v.k.f20801g.getClass();
                    }
                    z10 = true;
                    j2 = j12;
                    jLongValue = 0;
                } else {
                    j = 0;
                    z10 = c1151u.c == -9223372036854775807L;
                    j2 = j12;
                }
                if (c1152v.f20926v.f20673a.o()) {
                    if (pairE == null) {
                        if (c1152v.f20926v.f20676e != 1) {
                            c1152v.W(4);
                        }
                        c1152v.A(false, true, false, true);
                    } else {
                        if (qVarL.equals(c1152v.f20926v.f20674b)) {
                            try {
                                f10 = c1152v.f20921q.f20652h;
                                if (f10 == null && f10.f20628d && jLongValue != j) {
                                    jE = f10.f20626a.e(jLongValue, c1152v.f20925u);
                                } else {
                                    jE = jLongValue;
                                }
                                if (AbstractC1137f.c(jE) != AbstractC1137f.c(c1152v.f20926v.f20688s) && ((i3 = (n6 = c1152v.f20926v).f20676e) == 2 || i3 == 3)) {
                                    j9 = n6.f20688s;
                                    z11 = z10;
                                    qVar = qVarL;
                                    i10 = 2;
                                    j10 = j9;
                                }
                            } catch (Throwable th) {
                                th = th;
                                qVarL = qVarL;
                                j3 = jLongValue;
                                c1152v.f20926v = c1152v.o(qVarL, j3, j2, j3, z10, 2);
                                throw th;
                            }
                        } else {
                            jE = jLongValue;
                        }
                        try {
                            if (c1152v.f20926v.f20676e == 4) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            h10 = c1152v.f20921q;
                            if (h10.f20652h != h10.f20653i) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            J8 = c1152v.J(qVarL, jE, z13, z12);
                            if (jLongValue != J8) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            z15 = z10 | z14;
                            try {
                                N n8 = c1152v.f20926v;
                                qVar2 = qVarL;
                                try {
                                    i0 i0Var = n8.f20673a;
                                    j11 = j2;
                                    try {
                                        c1152v.d0(i0Var, qVar2, i0Var, n8.f20674b, j11);
                                        qVar = qVar2;
                                        j2 = j11;
                                        z11 = z15;
                                        j9 = J8;
                                        i10 = 2;
                                        j10 = j9;
                                        c1152v = this;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        qVarL = qVar2;
                                        j2 = j11;
                                        z10 = z15;
                                        j3 = J8;
                                        c1152v.f20926v = c1152v.o(qVarL, j3, j2, j3, z10, 2);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    qVarL = qVar2;
                                    j2 = j2;
                                    z10 = z15;
                                    j3 = J8;
                                    c1152v.f20926v = c1152v.o(qVarL, j3, j2, j3, z10, 2);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            j2 = j2;
                            j3 = jLongValue;
                            c1152v.f20926v = c1152v.o(qVarL, j3, j2, j3, z10, 2);
                            throw th;
                        }
                    }
                    c1152v.f20926v = c1152v.o(qVar, j9, j2, j10, z11, i10);
                    return;
                }
                c1152v.f20903I = c1151u;
                z11 = z10;
                qVar = qVarL;
                j9 = jLongValue;
                i10 = 2;
                j10 = j9;
                c1152v = this;
                c1152v.f20926v = c1152v.o(qVar, j9, j2, j10, z11, i10);
                return;
            }
            Pair pairF = c1152v.f(c1152v.f20926v.f20673a);
            qVarL = (p146l4.q) pairF.first;
            jLongValue = ((Long) pairF.second).longValue();
            z10 = !c1152v.f20926v.f20673a.o();
            j2 = -9223372036854775807L;
            if (c1152v.f20926v.f20673a.o()) {
                if (pairE == null) {
                    if (c1152v.f20926v.f20676e != 1) {
                        c1152v.W(4);
                    }
                    c1152v.A(false, true, false, true);
                } else {
                    if (qVarL.equals(c1152v.f20926v.f20674b)) {
                        f10 = c1152v.f20921q.f20652h;
                        if (f10 == null) {
                            jE = jLongValue;
                        } else {
                            jE = jLongValue;
                        }
                        if (AbstractC1137f.c(jE) != AbstractC1137f.c(c1152v.f20926v.f20688s)) {
                        }
                    } else {
                        jE = jLongValue;
                    }
                    if (c1152v.f20926v.f20676e == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    h10 = c1152v.f20921q;
                    if (h10.f20652h != h10.f20653i) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    J8 = c1152v.J(qVarL, jE, z13, z12);
                    if (jLongValue != J8) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z10 | z14;
                    N n10 = c1152v.f20926v;
                    qVar2 = qVarL;
                    i0 i0Var2 = n10.f20673a;
                    j11 = j2;
                    c1152v.d0(i0Var2, qVar2, i0Var2, n10.f20674b, j11);
                    qVar = qVar2;
                    j2 = j11;
                    z11 = z15;
                    j9 = J8;
                    i10 = 2;
                    j10 = j9;
                    c1152v = this;
                }
                c1152v.f20926v = c1152v.o(qVar, j9, j2, j10, z11, i10);
                return;
            }
            c1152v.f20903I = c1151u;
            z11 = z10;
            qVar = qVarL;
            j9 = jLongValue;
            i10 = 2;
            j10 = j9;
            c1152v = this;
            c1152v.f20926v = c1152v.o(qVar, j9, j2, j10, z11, i10);
            return;
        } catch (Throwable th6) {
            th = th6;
        }
        j = 0;
    }

    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, l4.o] */
    public final long J(p146l4.q qVar, long j, boolean z10, boolean z11) throws ExoPlaybackException {
        b0();
        this.f20895A = false;
        if (z11 || this.f20926v.f20676e == 3) {
            W(2);
        }
        H h10 = this.f20921q;
        F f10 = h10.f20652h;
        F f11 = f10;
        while (f11 != null && !qVar.equals(f11.f20630f.f20638a)) {
            f11 = f11.f20634l;
        }
        if (z10 || f10 != f11 || (f11 != null && f11.f20637o + j < 0)) {
            AbstractC1135d[] abstractC1135dArr = this.f20908a;
            for (AbstractC1135d abstractC1135d : abstractC1135dArr) {
                b(abstractC1135d);
            }
            if (f11 != null) {
                while (h10.f20652h != f11) {
                    h10.a();
                }
                h10.k(f11);
                f11.f20637o = 0L;
                d(new boolean[abstractC1135dArr.length]);
            }
        }
        if (f11 != null) {
            ?? r10 = f11.f20626a;
            h10.k(f11);
            if (f11.f20628d) {
                long j2 = f11.f20630f.f20641e;
                if (j2 != -9223372036854775807L && j >= j2) {
                    j = Math.max(0L, j2 - 1);
                }
                if (f11.f20629e) {
                    j = r10.d(j);
                    r10.h(j - this.f20916l);
                }
            } else {
                f11.f20630f = f11.f20630f.b(j);
            }
            C(j);
            s();
        } else {
            h10.b();
            C(j);
        }
        i(false);
        this.f20913g.c(2);
        return j;
    }

    public final void K(W w) {
        C4.C c = this.f20913g;
        if (w.f20706f != this.f20915i) {
            c.a(15, w).b();
            return;
        }
        synchronized (w) {
        }
        try {
            w.f20702a.a(w.f20704d, w.f20705e);
            w.b(true);
            int i3 = this.f20926v.f20676e;
            if (i3 == 3 || i3 == 2) {
                c.c(2);
            }
        } catch (Throwable th) {
            w.b(true);
            throw th;
        }
    }

    public final void L(W w) {
        Looper looper = w.f20706f;
        if (!looper.getThread().isAlive()) {
            Log.w("TAG", "Trying to send message on a dead thread.");
            w.b(false);
        } else {
            C4.C cA = this.f20919o.a(looper, null);
            cA.f565a.post(new com.facebook.react.packagerconnection.a(this, w));
        }
    }

    public final void N(boolean z10, AtomicBoolean atomicBoolean) {
        if (this.f20899E != z10) {
            this.f20899E = z10;
            if (!z10) {
                for (AbstractC1135d abstractC1135d : this.f20908a) {
                    if (!q(abstractC1135d)) {
                        abstractC1135d.u();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void O(r rVar) {
        this.w.a(1);
        int i3 = rVar.c;
        p146l4.I i10 = rVar.f20861b;
        ArrayList arrayList = rVar.f20860a;
        if (i3 != -1) {
            this.f20903I = new C1151u(new X(arrayList, i10), rVar.c, rVar.f20862d);
        }
        M m2 = this.f20922r;
        ArrayList arrayList2 = (ArrayList) m2.f20665b;
        m2.i(0, arrayList2.size());
        j(m2.b(arrayList2.size(), arrayList, i10), false);
    }

    public final void P(boolean z10) {
        if (z10 == this.f20901G) {
            return;
        }
        this.f20901G = z10;
        N n6 = this.f20926v;
        int i3 = n6.f20676e;
        if (z10 || i3 == 4 || i3 == 1) {
            this.f20926v = n6.c(z10);
        } else {
            this.f20913g.c(2);
        }
    }

    public final void Q(boolean z10) throws ExoPlaybackException {
        this.f20927y = z10;
        B();
        if (this.f20928z) {
            H h10 = this.f20921q;
            if (h10.f20653i != h10.f20652h) {
                H(true);
                i(false);
            }
        }
    }

    public final void R(int i3, int i10, boolean z10, boolean z11) {
        this.w.a(z11 ? 1 : 0);
        C1149s c1149s = this.w;
        c1149s.f20863a = true;
        c1149s.f20867f = true;
        c1149s.f20868g = i10;
        this.f20926v = this.f20926v.d(i3, z10);
        this.f20895A = false;
        for (F f10 = this.f20921q.f20652h; f10 != null; f10 = f10.f20634l) {
            for (p301z4.b bVar : f10.f20636n.c) {
            }
        }
        if (!X()) {
            b0();
            f0();
            return;
        }
        int i11 = this.f20926v.f20676e;
        C4.C c = this.f20913g;
        if (i11 == 3) {
            Z();
            c.c(2);
        } else if (i11 == 2) {
            c.c(2);
        }
    }

    public final void S(O o3) {
        C1140i c1140i = this.f20917m;
        c1140i.d(o3);
        O oB = c1140i.b();
        n(oB, oB.f20690a, true, true);
    }

    public final void T(int i3) throws ExoPlaybackException {
        this.f20897C = i3;
        i0 i0Var = this.f20926v.f20673a;
        H h10 = this.f20921q;
        h10.f20650f = i3;
        if (!h10.n(i0Var)) {
            H(true);
        }
        i(false);
    }

    public final void U(boolean z10) throws ExoPlaybackException {
        this.f20898D = z10;
        i0 i0Var = this.f20926v.f20673a;
        H h10 = this.f20921q;
        h10.f20651g = z10;
        if (!h10.n(i0Var)) {
            H(true);
        }
        i(false);
    }

    public final void V(p146l4.I i3) {
        this.w.a(1);
        M m2 = this.f20922r;
        int size = ((ArrayList) m2.f20665b).size();
        if (i3.f35548b.length != size) {
            i3 = new p146l4.I(new Random(i3.f35547a.nextLong())).a(size);
        }
        m2.j = i3;
        j(m2.d(), false);
    }

    public final void W(int i3) {
        N n6 = this.f20926v;
        if (n6.f20676e != i3) {
            this.f20926v = n6.f(i3);
        }
    }

    public final boolean X() {
        N n6 = this.f20926v;
        return n6.f20681l && n6.f20682m == 0;
    }

    public final boolean Y(i0 i0Var, p146l4.q qVar) {
        if (qVar.a() || i0Var.o()) {
            return false;
        }
        int i3 = i0Var.g(qVar.f35603a, this.k).c;
        h0 h0Var = this.j;
        i0Var.m(i3, h0Var, 0L);
        return h0Var.a() && h0Var.f20818h && h0Var.f20815e != -9223372036854775807L;
    }

    public final void Z() {
        this.f20895A = false;
        C1140i c1140i = this.f20917m;
        c1140i.f20825b = true;
        ((C4.z) c1140i.c).e();
        for (AbstractC1135d abstractC1135d : this.f20908a) {
            if (q(abstractC1135d)) {
                AbstractC0166a.i(abstractC1135d.f20749e == 1);
                abstractC1135d.f20749e = 2;
                abstractC1135d.o();
            }
        }
    }

    public final void a(r rVar, int i3) {
        this.w.a(1);
        M m2 = this.f20922r;
        if (i3 == -1) {
            i3 = ((ArrayList) m2.f20665b).size();
        }
        j(m2.b(i3, rVar.f20860a, rVar.f20861b), false);
    }

    public final void a0(boolean z10, boolean z11) {
        A(z10 || !this.f20899E, false, true, false);
        this.w.a(z11 ? 1 : 0);
        this.f20911e.b(true);
        W(1);
    }

    public final void b(AbstractC1135d abstractC1135d) {
        if (q(abstractC1135d)) {
            C1140i c1140i = this.f20917m;
            if (abstractC1135d == ((AbstractC1135d) c1140i.f20827e)) {
                c1140i.f20828f = null;
                c1140i.f20827e = null;
                c1140i.f20824a = true;
            }
            int i3 = abstractC1135d.f20749e;
            if (i3 == 2) {
                AbstractC0166a.i(i3 == 2);
                abstractC1135d.f20749e = 1;
                abstractC1135d.p();
            }
            AbstractC0166a.i(abstractC1135d.f20749e == 1);
            abstractC1135d.f20747b.q();
            abstractC1135d.f20749e = 0;
            abstractC1135d.f20750f = null;
            abstractC1135d.f20751g = null;
            abstractC1135d.j = false;
            abstractC1135d.k();
            this.f20902H--;
        }
    }

    public final void b0() {
        int i3;
        C1140i c1140i = this.f20917m;
        c1140i.f20825b = false;
        C4.z zVar = (C4.z) c1140i.c;
        if (zVar.c) {
            zVar.a(zVar.c());
            zVar.c = false;
        }
        for (AbstractC1135d abstractC1135d : this.f20908a) {
            if (q(abstractC1135d) && (i3 = abstractC1135d.f20749e) == 2) {
                AbstractC0166a.i(i3 == 2);
                abstractC1135d.f20749e = 1;
                abstractC1135d.p();
            }
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r25v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v13 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r25v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v13 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r25v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v15 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r25v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v16 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v35 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v35 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v19 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v20 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v21 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v22 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v13 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final void c() throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instruction units count: 1679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.C1152v.c():void");
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, l4.o] */
    public final void c0() {
        F f10 = this.f20921q.j;
        boolean z10 = this.f20896B || (f10 != null && f10.f20626a.a());
        N n6 = this.f20926v;
        if (z10 != n6.f20678g) {
            this.f20926v = new N(n6.f20673a, n6.f20674b, n6.c, n6.f20675d, n6.f20676e, n6.f20677f, z10, n6.f20679h, n6.f20680i, n6.j, n6.k, n6.f20681l, n6.f20682m, n6.f20683n, n6.f20686q, n6.f20687r, n6.f20688s, n6.f20684o, n6.f20685p);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00ff  */
    public final void d(boolean[] zArr) throws ExoPlaybackException {
        AbstractC1135d[] abstractC1135dArr;
        p301z4.o oVar;
        int i3;
        AbstractC1135d[] abstractC1135dArr2;
        C4.o oVar2;
        H h10 = this.f20921q;
        F f10 = h10.f20653i;
        p301z4.o oVar3 = f10.f20636n;
        int i10 = 0;
        while (true) {
            abstractC1135dArr = this.f20908a;
            if (i10 >= abstractC1135dArr.length) {
                break;
            }
            if (!oVar3.b(i10)) {
                abstractC1135dArr[i10].u();
            }
            i10++;
        }
        int i11 = 0;
        while (i11 < abstractC1135dArr.length) {
            if (oVar3.b(i11)) {
                boolean z10 = zArr[i11];
                AbstractC1135d abstractC1135d = abstractC1135dArr[i11];
                if (q(abstractC1135d)) {
                    oVar = oVar3;
                    i3 = i11;
                    abstractC1135dArr2 = abstractC1135dArr;
                } else {
                    F f11 = h10.f20653i;
                    boolean z11 = f11 == h10.f20652h;
                    p301z4.o oVar4 = f11.f20636n;
                    Y y6 = oVar4.f39584b[i11];
                    p301z4.b bVar = oVar4.c[i11];
                    int length = bVar != null ? bVar.c.length : 0;
                    C1155y[] c1155yArr = new C1155y[length];
                    for (int i12 = 0; i12 < length; i12++) {
                        c1155yArr[i12] = bVar.f39495d[i12];
                    }
                    boolean z12 = X() && this.f20926v.f20676e == 3;
                    boolean z13 = !z10 && z12;
                    this.f20902H++;
                    p146l4.H h11 = f11.c[i11];
                    oVar = oVar3;
                    boolean z14 = z12;
                    long j = this.f20904J;
                    long jE = f11.e();
                    i3 = i11;
                    abstractC1135dArr2 = abstractC1135dArr;
                    long j2 = f11.f20637o;
                    AbstractC0166a.i(abstractC1135d.f20749e == 0);
                    abstractC1135d.c = y6;
                    abstractC1135d.f20749e = 1;
                    abstractC1135d.l(z13, z11);
                    abstractC1135d.t(c1155yArr, h11, jE, j2);
                    abstractC1135d.m(j, z13);
                    abstractC1135d.a(103, new C1148q(this));
                    C1140i c1140i = this.f20917m;
                    c1140i.getClass();
                    C4.o oVarF = abstractC1135d.f();
                    if (oVarF != null && oVarF != (oVar2 = (C4.o) c1140i.f20828f)) {
                        if (oVar2 != null) {
                            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
                        }
                        c1140i.f20828f = oVarF;
                        c1140i.f20827e = abstractC1135d;
                        ((N3.y) oVarF).d((O) ((C4.z) c1140i.c).f661e);
                    }
                    if (z14) {
                        AbstractC0166a.i(abstractC1135d.f20749e == 1);
                        abstractC1135d.f20749e = 2;
                        abstractC1135d.o();
                    }
                }
            } else {
                oVar = oVar3;
                i3 = i11;
                abstractC1135dArr2 = abstractC1135dArr;
            }
            i11 = i3 + 1;
            oVar3 = oVar;
            abstractC1135dArr = abstractC1135dArr2;
        }
        f10.f20631g = true;
    }

    public final void d0(i0 i0Var, p146l4.q qVar, i0 i0Var2, p146l4.q qVar2, long j) {
        if (!i0Var.o()) {
            boolean zY = Y(i0Var, qVar);
            Object obj = qVar.f35603a;
            if (zY) {
                g0 g0Var = this.k;
                int i3 = i0Var.g(obj, g0Var).c;
                h0 h0Var = this.j;
                i0Var.m(i3, h0Var, 0L);
                A a2 = h0Var.j;
                int i10 = C4.G.f575a;
                C1138g c1138g = this.f20923s;
                c1138g.getClass();
                c1138g.c = AbstractC1137f.b(a2.f20584a);
                c1138g.f20789f = AbstractC1137f.b(a2.f20585b);
                c1138g.f20790g = AbstractC1137f.b(a2.c);
                float f10 = a2.f20586d;
                if (f10 == -3.4028235E38f) {
                    f10 = 0.97f;
                }
                c1138g.j = f10;
                float f11 = a2.f20587e;
                if (f11 == -3.4028235E38f) {
                    f11 = 1.03f;
                }
                c1138g.f20792i = f11;
                c1138g.a();
                if (j != -9223372036854775807L) {
                    c1138g.f20787d = e(i0Var, obj, j);
                    c1138g.a();
                    return;
                }
                if (C4.G.a(!i0Var2.o() ? i0Var2.m(i0Var2.g(qVar2.f35603a, g0Var).c, h0Var, 0L).f20812a : null, h0Var.f20812a)) {
                    return;
                }
                c1138g.f20787d = -9223372036854775807L;
                c1138g.a();
                return;
            }
        }
        C1140i c1140i = this.f20917m;
        float f12 = c1140i.b().f20690a;
        O o3 = this.f20926v.f20683n;
        if (f12 != o3.f20690a) {
            c1140i.d(o3);
        }
    }

    public final long e(i0 i0Var, Object obj, long j) {
        g0 g0Var = this.k;
        int i3 = i0Var.g(obj, g0Var).c;
        h0 h0Var = this.j;
        i0Var.m(i3, h0Var, 0L);
        if (h0Var.f20815e == -9223372036854775807L || !h0Var.a() || !h0Var.f20818h) {
            return -9223372036854775807L;
        }
        long j2 = h0Var.f20816f;
        int i10 = C4.G.f575a;
        return AbstractC1137f.b((j2 == -9223372036854775807L ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - h0Var.f20815e) - (j + g0Var.f20799e);
    }

    public final void e0(p301z4.o oVar) {
        p301z4.b[] bVarArr = oVar.c;
        C1139h c1139h = this.f20911e;
        int iMax = c1139h.f20806f;
        if (iMax == -1) {
            int i3 = 0;
            int i10 = 0;
            while (true) {
                AbstractC1135d[] abstractC1135dArr = this.f20908a;
                int i11 = 13107200;
                if (i3 >= abstractC1135dArr.length) {
                    iMax = Math.max(13107200, i10);
                    break;
                }
                if (bVarArr[i3] != null) {
                    int i12 = abstractC1135dArr[i3].f20746a;
                    if (i12 == 0) {
                        i11 = 144310272;
                    } else if (i12 != 1) {
                        if (i12 != 2) {
                            i11 = 131072;
                            if (i12 != 3 && i12 != 5 && i12 != 6) {
                                if (i12 != 7) {
                                    throw new IllegalArgumentException();
                                }
                                i11 = 0;
                            }
                        } else {
                            i11 = 131072000;
                        }
                    }
                    i10 += i11;
                }
                i3++;
            }
        }
        c1139h.f20808h = iMax;
        c1139h.f20802a.b(iMax);
    }

    public final Pair f(i0 i0Var) {
        long j = 0;
        if (i0Var.o()) {
            return Pair.create(N.f20672t, 0L);
        }
        int iA = i0Var.a(this.f20898D);
        Pair pairI = i0Var.i(this.j, this.k, iA, -9223372036854775807L);
        p146l4.q qVarL = this.f20921q.l(i0Var, pairI.first, 0L);
        long jLongValue = ((Long) pairI.second).longValue();
        if (qVarL.a()) {
            Object obj = qVarL.f35603a;
            g0 g0Var = this.k;
            i0Var.g(obj, g0Var);
            if (qVarL.c == g0Var.c(qVarL.f35604b)) {
                g0Var.f20801g.getClass();
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(qVarL, Long.valueOf(j));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.lang.Object, l4.o] */
    public final void f0() {
        O oB;
        F f10 = this.f20921q.f20652h;
        if (f10 == null) {
            return;
        }
        long jF = f10.f20628d ? f10.f20626a.f() : -9223372036854775807L;
        if (jF != -9223372036854775807L) {
            C(jF);
            if (jF != this.f20926v.f20688s) {
                N n6 = this.f20926v;
                this.f20926v = o(n6.f20674b, jF, n6.c, jF, true, 5);
            }
        } else {
            C1140i c1140i = this.f20917m;
            boolean z10 = f10 != this.f20921q.f20653i;
            C4.z zVar = (C4.z) c1140i.c;
            AbstractC1135d abstractC1135d = (AbstractC1135d) c1140i.f20827e;
            if (abstractC1135d == null || abstractC1135d.i() || (!((AbstractC1135d) c1140i.f20827e).j() && (z10 || ((AbstractC1135d) c1140i.f20827e).h()))) {
                c1140i.f20824a = true;
                if (c1140i.f20825b) {
                    zVar.e();
                }
            } else {
                C4.o oVar = (C4.o) c1140i.f20828f;
                oVar.getClass();
                long jC = oVar.c();
                if (!c1140i.f20824a) {
                    zVar.a(jC);
                    oB = oVar.b();
                    if (!oB.equals((O) zVar.f661e)) {
                        zVar.d(oB);
                        ((C1152v) c1140i.f20826d).f20913g.a(16, oB).b();
                    }
                } else if (jC >= zVar.c()) {
                    c1140i.f20824a = false;
                    if (c1140i.f20825b) {
                        zVar.e();
                    }
                    zVar.a(jC);
                    oB = oVar.b();
                    if (!oB.equals((O) zVar.f661e)) {
                        zVar.d(oB);
                        ((C1152v) c1140i.f20826d).f20913g.a(16, oB).b();
                    }
                } else if (zVar.c) {
                    zVar.a(zVar.c());
                    zVar.c = false;
                }
            }
            long jC2 = c1140i.c();
            this.f20904J = jC2;
            long j = jC2 - f10.f20637o;
            long j2 = this.f20926v.f20688s;
            if (!this.f20918n.isEmpty() && !this.f20926v.f20674b.a()) {
                if (this.f20906L) {
                    this.f20906L = false;
                }
                N n8 = this.f20926v;
                n8.f20673a.b(n8.f20674b.f35603a);
                int iMin = Math.min(this.f20905K, this.f20918n.size());
                if (iMin > 0 && this.f20918n.get(iMin - 1) != null) {
                    throw new ClassCastException();
                }
                if (iMin < this.f20918n.size() && this.f20918n.get(iMin) != null) {
                    throw new ClassCastException();
                }
                this.f20905K = iMin;
            }
            this.f20926v.f20688s = j;
        }
        this.f20926v.f20686q = this.f20921q.j.d();
        N n10 = this.f20926v;
        long j3 = n10.f20686q;
        F f11 = this.f20921q.j;
        n10.f20687r = f11 == null ? 0L : Math.max(0L, j3 - (this.f20904J - f11.f20637o));
        N n11 = this.f20926v;
        if (n11.f20681l && n11.f20676e == 3 && Y(n11.f20673a, n11.f20674b)) {
            N n12 = this.f20926v;
            float f12 = 1.0f;
            if (n12.f20683n.f20690a == 1.0f) {
                C1138g c1138g = this.f20923s;
                long jE = e(n12.f20673a, n12.f20674b.f35603a, n12.f20688s);
                long j9 = this.f20926v.f20686q;
                F f13 = this.f20921q.j;
                long jMax = f13 == null ? 0L : Math.max(0L, j9 - (this.f20904J - f13.f20637o));
                if (c1138g.c != r10) {
                    long j10 = jE - jMax;
                    long j11 = c1138g.f20794m;
                    if (j11 == r10) {
                        c1138g.f20794m = j10;
                        c1138g.f20795n = 0L;
                    } else {
                        long jMax2 = Math.max(j10, (long) ((j10 * 9.999871E-4f) + (j11 * 0.999f)));
                        c1138g.f20794m = jMax2;
                        c1138g.f20795n = (long) ((9.999871E-4f * Math.abs(j10 - jMax2)) + (0.999f * c1138g.f20795n));
                    }
                    if (c1138g.f20793l == r10 || SystemClock.elapsedRealtime() - c1138g.f20793l >= 1000) {
                        c1138g.f20793l = SystemClock.elapsedRealtime();
                        long j12 = (c1138g.f20795n * 3) + c1138g.f20794m;
                        if (c1138g.f20791h > j12) {
                            float fB = AbstractC1137f.b(1000L);
                            long[] jArr = {j12, c1138g.f20788e, c1138g.f20791h - (((long) ((c1138g.k - 1.0f) * fB)) + ((long) ((c1138g.f20792i - 1.0f) * fB)))};
                            long j13 = jArr[r13];
                            for (int i3 = 1; i3 < 3; i3++) {
                                long j14 = jArr[i3];
                                if (j14 > j13) {
                                    j13 = j14;
                                }
                            }
                            c1138g.f20791h = j13;
                        } else {
                            long jH = C4.G.h(jE - ((long) (Math.max(CropImageView.DEFAULT_ASPECT_RATIO, c1138g.k - 1.0f) / 1.0E-7f)), c1138g.f20791h, j12);
                            c1138g.f20791h = jH;
                            long j15 = c1138g.f20790g;
                            if (j15 != -9223372036854775807 && jH > j15) {
                                c1138g.f20791h = j15;
                            }
                        }
                        long j16 = jE - c1138g.f20791h;
                        if (Math.abs(j16) < c1138g.f20785a) {
                            c1138g.k = 1.0f;
                        } else {
                            c1138g.k = C4.G.f((1.0E-7f * j16) + 1.0f, c1138g.j, c1138g.f20792i);
                        }
                        f12 = c1138g.k;
                    } else {
                        f12 = c1138g.k;
                    }
                }
                if (this.f20917m.b().f20690a != f12) {
                    this.f20917m.d(new O(f12, this.f20926v.f20683n.f20691b));
                    n(this.f20926v.f20683n, this.f20917m.b().f20690a, false, false);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, l4.o] */
    public final void g(p146l4.o oVar) {
        F f10 = this.f20921q.j;
        if (f10 == null || f10.f20626a != oVar) {
            return;
        }
        long j = this.f20904J;
        if (f10 != null) {
            AbstractC0166a.i(f10.f20634l == null);
            if (f10.f20628d) {
                f10.f20626a.p(j - f10.f20637o);
            }
        }
        s();
    }

    public final synchronized void g0(C1147p c1147p, long j) {
        this.f20919o.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        boolean z10 = false;
        while (!((Boolean) c1147p.get()).booleanValue() && j > 0) {
            try {
                this.f20919o.getClass();
                wait(j);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            this.f20919o.getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public final void h(IOException iOException, int i3) {
        ExoPlaybackException exoPlaybackExceptionCreateForSource = ExoPlaybackException.createForSource(iOException, i3);
        F f10 = this.f20921q.f20652h;
        if (f10 != null) {
            exoPlaybackExceptionCreateForSource = exoPlaybackExceptionCreateForSource.copyWithMediaPeriodId(f10.f20630f.f20638a);
        }
        AbstractC0166a.l("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForSource);
        a0(false, false);
        this.f20926v = this.f20926v.e(exoPlaybackExceptionCreateForSource);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        int i3;
        F f10;
        int i10 = 1000;
        try {
            switch (message.what) {
                case 0:
                    w();
                    break;
                case 1:
                    R(message.arg2, 1, message.arg1 != 0, true);
                    break;
                case 2:
                    c();
                    break;
                case 3:
                    I((C1151u) message.obj);
                    break;
                case 4:
                    S((O) message.obj);
                    break;
                case 5:
                    this.f20925u = (Z) message.obj;
                    break;
                case 6:
                    a0(false, true);
                    break;
                case 7:
                    x();
                    return true;
                case 8:
                    m((p146l4.o) message.obj);
                    break;
                case 9:
                    g((p146l4.o) message.obj);
                    break;
                case 10:
                    z();
                    break;
                case 11:
                    T(message.arg1);
                    break;
                case 12:
                    U(message.arg1 != 0);
                    break;
                case 13:
                    N(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    W w = (W) message.obj;
                    w.getClass();
                    K(w);
                    break;
                case 15:
                    L((W) message.obj);
                    break;
                case 16:
                    O o3 = (O) message.obj;
                    n(o3, o3.f20690a, true, false);
                    break;
                case 17:
                    O((r) message.obj);
                    break;
                case 18:
                    a((r) message.obj, message.arg1);
                    break;
                case 19:
                    androidx.compose.foundation.text.o.A(message.obj);
                    v();
                    throw null;
                case 20:
                    y(message.arg1, message.arg2, (p146l4.I) message.obj);
                    break;
                case 21:
                    V((p146l4.I) message.obj);
                    break;
                case 22:
                    u();
                    break;
                case 23:
                    Q(message.arg1 != 0);
                    break;
                case 24:
                    P(message.arg1 == 1);
                    break;
                case 25:
                    H(true);
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e10) {
            e = e10;
            if (e.type == 1 && (f10 = this.f20921q.f20653i) != null) {
                e = e.copyWithMediaPeriodId(f10.f20630f.f20638a);
            }
            if (e.isRecoverable && this.f20907M == null) {
                AbstractC0166a.w("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.f20907M = e;
                C4.C c = this.f20913g;
                C4.B bA = c.a(25, e);
                Handler handler = c.f565a;
                Message message2 = bA.f563a;
                message2.getClass();
                handler.sendMessageAtFrontOfQueue(message2);
                bA.a();
            } else {
                ExoPlaybackException exoPlaybackException = this.f20907M;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.f20907M;
                }
                AbstractC0166a.l("ExoPlayerImplInternal", "Playback error", e);
                a0(true, false);
                this.f20926v = this.f20926v.e(e);
            }
        } catch (ParserException e11) {
            int i11 = e11.dataType;
            if (i11 == 1) {
                i3 = e11.contentIsMalformed ? 3001 : 3003;
            } else {
                if (i11 == 4) {
                    i3 = e11.contentIsMalformed ? 3002 : 3004;
                }
                h(e11, i10);
            }
            i10 = i3;
            h(e11, i10);
        } catch (DrmSession$DrmSessionException e12) {
            h(e12, e12.errorCode);
        } catch (BehindLiveWindowException e13) {
            h(e13, 1002);
        } catch (DataSourceException e14) {
            h(e14, e14.reason);
        } catch (IOException e15) {
            h(e15, 2000);
        } catch (RuntimeException e16) {
            ExoPlaybackException exoPlaybackExceptionCreateForUnexpected = ExoPlaybackException.createForUnexpected(e16, ((e16 instanceof IllegalStateException) || (e16 instanceof IllegalArgumentException)) ? 1004 : 1000);
            AbstractC0166a.l("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForUnexpected);
            a0(true, false);
            this.f20926v = this.f20926v.e(exoPlaybackExceptionCreateForUnexpected);
        }
        t();
        return true;
    }

    public final void i(boolean z10) {
        F f10 = this.f20921q.j;
        p146l4.q qVar = f10 == null ? this.f20926v.f20674b : f10.f20630f.f20638a;
        boolean zEquals = this.f20926v.k.equals(qVar);
        if (!zEquals) {
            this.f20926v = this.f20926v.a(qVar);
        }
        N n6 = this.f20926v;
        n6.f20686q = f10 == null ? n6.f20688s : f10.d();
        N n8 = this.f20926v;
        long j = n8.f20686q;
        F f11 = this.f20921q.j;
        n8.f20687r = f11 != null ? Math.max(0L, j - (this.f20904J - f11.f20637o)) : 0L;
        if ((!zEquals || z10) && f10 != null && f10.f20628d) {
            e0(f10.f20636n);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11291. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void j(com.google.android.exoplayer2.i0 r40, boolean r41) {
        /*
            Method dump skipped, instruction units count: 1129
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.C1152v.j(com.google.android.exoplayer2.i0, boolean):void");
    }

    @Override // p146l4.n
    public final void k(p146l4.o oVar) {
        this.f20913g.a(8, oVar).b();
    }

    @Override // p146l4.n
    public final void l(p146l4.o oVar) {
        this.f20913g.a(9, oVar).b();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, l4.o] */
    public final void m(p146l4.o oVar) throws ExoPlaybackException {
        H h10 = this.f20921q;
        F f10 = h10.j;
        if (f10 == null || f10.f20626a != oVar) {
            return;
        }
        float f11 = this.f20917m.b().f20690a;
        i0 i0Var = this.f20926v.f20673a;
        f10.f20628d = true;
        f10.f20635m = f10.f20626a.m();
        p301z4.o oVarG = f10.g(f11, i0Var);
        G g3 = f10.f20630f;
        long jMax = g3.f20639b;
        long j = g3.f20641e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = f10.a(oVarG, jMax, false, new boolean[f10.f20633i.length]);
        long j2 = f10.f20637o;
        G g10 = f10.f20630f;
        f10.f20637o = (g10.f20639b - jA) + j2;
        f10.f20630f = g10.b(jA);
        e0(f10.f20636n);
        if (f10 == h10.f20652h) {
            C(f10.f20630f.f20639b);
            d(new boolean[this.f20908a.length]);
            N n6 = this.f20926v;
            p146l4.q qVar = n6.f20674b;
            long j3 = f10.f20630f.f20639b;
            this.f20926v = o(qVar, j3, n6.c, j3, false, 5);
        }
        s();
    }

    public final void n(O o3, float f10, boolean z10, boolean z11) {
        O o5;
        int i3;
        if (z10) {
            if (z11) {
                this.w.a(1);
            }
            N n6 = this.f20926v;
            N n8 = new N(n6.f20673a, n6.f20674b, n6.c, n6.f20675d, n6.f20676e, n6.f20677f, n6.f20678g, n6.f20679h, n6.f20680i, n6.j, n6.k, n6.f20681l, n6.f20682m, o3, n6.f20686q, n6.f20687r, n6.f20688s, n6.f20684o, n6.f20685p);
            o5 = o3;
            this.f20926v = n8;
        } else {
            o5 = o3;
        }
        float f11 = o5.f20690a;
        F f12 = this.f20921q.f20652h;
        while (true) {
            i3 = 0;
            if (f12 == null) {
                break;
            }
            p301z4.b[] bVarArr = f12.f20636n.c;
            int length = bVarArr.length;
            while (i3 < length) {
                p301z4.b bVar = bVarArr[i3];
                i3++;
            }
            f12 = f12.f20634l;
        }
        AbstractC1135d[] abstractC1135dArr = this.f20908a;
        int length2 = abstractC1135dArr.length;
        while (i3 < length2) {
            AbstractC1135d abstractC1135d = abstractC1135dArr[i3];
            if (abstractC1135d != null) {
                abstractC1135d.v(f10, o5.f20690a);
            }
            i3++;
        }
    }

    public final N o(p146l4.q qVar, long j, long j2, long j3, boolean z10, int i3) {
        this.f20906L = (!this.f20906L && j == this.f20926v.f20688s && qVar.equals(this.f20926v.f20674b)) ? false : true;
        B();
        N n6 = this.f20926v;
        p146l4.L l3 = n6.f20679h;
        p301z4.o oVar = n6.f20680i;
        List listOf = n6.j;
        if (this.f20922r.f20664a) {
            F f10 = this.f20921q.f20652h;
            l3 = f10 == null ? p146l4.L.f35556d : f10.f20635m;
            oVar = f10 == null ? this.f20910d : f10.f20636n;
            p301z4.b[] bVarArr = oVar.c;
            C1196c1 c1196c1 = new C1196c1(4);
            boolean z11 = false;
            for (p301z4.b bVar : bVarArr) {
                if (bVar != null) {
                    p044d4.c cVar = bVar.f39495d[0].j;
                    if (cVar == null) {
                        c1196c1.d(new p044d4.c(new p044d4.b[0]));
                    } else {
                        c1196c1.d(cVar);
                        z11 = true;
                    }
                }
            }
            listOf = z11 ? c1196c1.b() : ImmutableList.of();
            if (f10 != null) {
                G g3 = f10.f20630f;
                if (g3.c != j2) {
                    f10.f20630f = g3.a(j2);
                }
            }
        } else if (!qVar.equals(n6.f20674b)) {
            l3 = p146l4.L.f35556d;
            oVar = this.f20910d;
            listOf = ImmutableList.of();
        }
        p146l4.L l10 = l3;
        p301z4.o oVar2 = oVar;
        List list = listOf;
        if (z10) {
            C1149s c1149s = this.w;
            if (!c1149s.f20865d || c1149s.f20866e == 5) {
                c1149s.f20863a = true;
                c1149s.f20865d = true;
                c1149s.f20866e = i3;
            } else {
                AbstractC0166a.e(i3 == 5);
            }
        }
        N n8 = this.f20926v;
        long j9 = n8.f20686q;
        F f11 = this.f20921q.j;
        return n8.b(qVar, j, j2, j3, f11 == null ? 0L : Math.max(0L, j9 - (this.f20904J - f11.f20637o)), l10, oVar2, list);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, l4.o] */
    public final boolean p() {
        F f10 = this.f20921q.j;
        if (f10 == null) {
            return false;
        }
        return (!f10.f20628d ? 0L : f10.f20626a.b()) != Long.MIN_VALUE;
    }

    public final boolean r() {
        F f10 = this.f20921q.f20652h;
        long j = f10.f20630f.f20641e;
        if (f10.f20628d) {
            return j == -9223372036854775807L || this.f20926v.f20688s < j || !X();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, l4.o] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, l4.o] */
    public final void s() {
        int i3;
        boolean z10;
        H h10 = this.f20921q;
        if (p()) {
            F f10 = h10.j;
            long jB = !f10.f20628d ? 0L : f10.f20626a.b();
            F f11 = this.f20921q.j;
            long jMax = f11 != null ? Math.max(0L, jB - (this.f20904J - f11.f20637o)) : 0L;
            C1139h c1139h = this.f20911e;
            float f12 = this.f20917m.b().f20690a;
            long j = c1139h.c;
            B4.n nVar = c1139h.f20802a;
            synchronized (nVar) {
                i3 = nVar.f256e * nVar.f254b;
            }
            boolean z11 = i3 >= c1139h.f20808h;
            long jMin = c1139h.f20803b;
            if (f12 > 1.0f) {
                jMin = Math.min(C4.G.k(f12, jMin), j);
            }
            if (jMax < Math.max(jMin, 500000L)) {
                c1139h.f20809i = !z11;
                if (z11 && jMax < 500000) {
                    Log.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                }
            } else if (jMax >= j || z11) {
                c1139h.f20809i = false;
            }
            z10 = c1139h.f20809i;
        } else {
            z10 = false;
        }
        this.f20896B = z10;
        if (z10) {
            F f13 = h10.j;
            long j2 = this.f20904J;
            AbstractC0166a.i(f13.f20634l == null);
            f13.f20626a.i(j2 - f13.f20637o);
        }
        c0();
    }

    public final void t() {
        C1149s c1149s = this.w;
        N n6 = this.f20926v;
        boolean z10 = c1149s.f20863a | (c1149s.f20864b != n6);
        c1149s.f20863a = z10;
        c1149s.f20864b = n6;
        if (z10) {
            C1146o c1146o = this.f20920p.f20833b;
            c1146o.f20841f.f565a.post(new A0.a(26, c1146o, c1149s));
            this.w = new C1149s(this.f20926v);
        }
    }

    public final void u() {
        j(this.f20922r.d(), true);
    }

    public final void v() {
        this.w.a(1);
        throw null;
    }

    public final void w() {
        this.w.a(1);
        A(false, false, false, true);
        this.f20911e.b(false);
        W(this.f20926v.f20673a.o() ? 4 : 2);
        B4.p pVar = (B4.p) this.f20912f;
        pVar.getClass();
        M m2 = this.f20922r;
        ArrayList arrayList = (ArrayList) m2.f20665b;
        AbstractC0166a.i(!m2.f20664a);
        m2.k = pVar;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            L l3 = (L) arrayList.get(i3);
            m2.g(l3);
            ((HashSet) m2.f20671i).add(l3);
        }
        m2.f20664a = true;
        this.f20913g.c(2);
    }

    public final void x() {
        A(true, false, true, false);
        this.f20911e.b(true);
        W(1);
        this.f20914h.quit();
        synchronized (this) {
            this.x = true;
            notifyAll();
        }
    }

    public final void y(int i3, int i10, p146l4.I i11) {
        this.w.a(1);
        M m2 = this.f20922r;
        m2.getClass();
        AbstractC0166a.e(i3 >= 0 && i3 <= i10 && i10 <= ((ArrayList) m2.f20665b).size());
        m2.j = i11;
        m2.i(i3, i10);
        j(m2.d(), false);
    }

    public final void z() throws ExoPlaybackException {
        int i3;
        float f10 = this.f20917m.b().f20690a;
        H h10 = this.f20921q;
        F f11 = h10.f20652h;
        F f12 = h10.f20653i;
        boolean z10 = true;
        for (F f13 = f11; f13 != null && f13.f20628d; f13 = f13.f20634l) {
            p301z4.o oVarG = f13.g(f10, this.f20926v.f20673a);
            p301z4.o oVar = f13.f20636n;
            p301z4.b[] bVarArr = oVarG.c;
            boolean z11 = false;
            if (oVar != null && oVar.c.length == bVarArr.length) {
                int i10 = 0;
                while (true) {
                    if (i10 >= bVarArr.length) {
                        if (f13 == f12) {
                            z10 = false;
                        }
                    } else if (oVarG.a(oVar, i10)) {
                        i10++;
                    }
                }
            }
            if (z10) {
                H h11 = this.f20921q;
                F f14 = h11.f20652h;
                boolean zK = h11.k(f14);
                boolean[] zArr = new boolean[this.f20908a.length];
                long jA = f14.a(oVarG, this.f20926v.f20688s, zK, zArr);
                N n6 = this.f20926v;
                if (n6.f20676e != 4 && jA != n6.f20688s) {
                    z11 = true;
                }
                N n8 = this.f20926v;
                i3 = 4;
                this.f20926v = o(n8.f20674b, jA, n8.c, n8.f20675d, z11, 5);
                if (z11) {
                    C(jA);
                }
                boolean[] zArr2 = new boolean[this.f20908a.length];
                int i11 = 0;
                while (true) {
                    AbstractC1135d[] abstractC1135dArr = this.f20908a;
                    if (i11 >= abstractC1135dArr.length) {
                        break;
                    }
                    AbstractC1135d abstractC1135d = abstractC1135dArr[i11];
                    boolean zQ = q(abstractC1135d);
                    zArr2[i11] = zQ;
                    p146l4.H h12 = f14.c[i11];
                    if (zQ) {
                        if (h12 != abstractC1135d.f20750f) {
                            b(abstractC1135d);
                        } else if (zArr[i11]) {
                            long j = this.f20904J;
                            abstractC1135d.j = false;
                            abstractC1135d.f20753i = j;
                            abstractC1135d.m(j, false);
                        }
                    }
                    i11++;
                }
                d(zArr2);
            } else {
                i3 = 4;
                this.f20921q.k(f13);
                if (f13.f20628d) {
                    f13.a(oVarG, Math.max(f13.f20630f.f20639b, this.f20904J - f13.f20637o), false, new boolean[f13.f20633i.length]);
                }
            }
            i(true);
            if (this.f20926v.f20676e != i3) {
                s();
                f0();
                this.f20913g.c(2);
                return;
            }
            return;
        }
    }
}
