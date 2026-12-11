package com.google.android.exoplayer2;

import B4.C0164d;
import B4.C0165e;
import C4.AbstractC0166a;
import C4.C0171f;
import C4.C0172g;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.SparseBooleanArray;
import com.bumptech.glide.load.resource.bitmap.C1041c;
import com.facebook.imagepipeline.producers.C1092p;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.google.android.exoplayer2.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1146o extends Ac.c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f20838A;
    public final p301z4.o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q f20839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ac.c f20840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C4.C f20841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1152v f20842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4.m f20843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArraySet f20844i;
    public final g0 j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f20845l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final M3.b f20846m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Looper f20847n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final B4.f f20848o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C4.A f20849p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f20850q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f20851r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f20852s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f20853t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f20854u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p146l4.I f20855v;
    public Q w;
    public E x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public N f20856y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f20857z;

    public C1146o(AbstractC1135d[] abstractC1135dArr, p301z4.j jVar, C1139h c1139h, B4.p pVar, M3.b bVar, boolean z10, Z z11, C1138g c1138g, long j, C4.A a2, Looper looper, d0 d0Var, Q q3) {
        super(9);
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = C4.G.f578e;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(AbstractC1141j.b(30, hexString), str));
        sb2.append("Init ");
        sb2.append(hexString);
        sb2.append(" [ExoPlayerLib/2.15.0] [");
        sb2.append(str);
        sb2.append("]");
        Log.i("ExoPlayerImpl", sb2.toString());
        AbstractC0166a.i(abstractC1135dArr.length > 0);
        jVar.getClass();
        this.f20840e = jVar;
        this.f20848o = pVar;
        this.f20846m = bVar;
        this.f20845l = z10;
        this.f20847n = looper;
        this.f20849p = a2;
        this.f20850q = 0;
        this.f20843h = new C4.m(looper, a2, new C1041c(d0Var));
        this.f20844i = new CopyOnWriteArraySet();
        this.k = new ArrayList();
        this.f20855v = new p146l4.I();
        p301z4.o oVar = new p301z4.o(new Y[abstractC1135dArr.length], new p301z4.b[abstractC1135dArr.length], null);
        this.c = oVar;
        this.j = new g0();
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = {1, 2, 12, 13, 14, 15, 16, 17, 18, 19};
        int i3 = 0;
        for (int i10 = 10; i3 < i10; i10 = 10) {
            int i11 = iArr[i3];
            AbstractC0166a.i(!false);
            sparseBooleanArray.append(i11, true);
            i3++;
        }
        C0172g c0172g = q3.f20694a;
        for (int i12 = 0; i12 < c0172g.f601a.size(); i12++) {
            int iA = c0172g.a(i12);
            AbstractC0166a.i(!false);
            sparseBooleanArray.append(iA, true);
        }
        AbstractC0166a.i(!false);
        C0172g c0172g2 = new C0172g(sparseBooleanArray);
        this.f20839d = new Q(c0172g2);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i13 = 0; i13 < c0172g2.f601a.size(); i13++) {
            int iA2 = c0172g2.a(i13);
            AbstractC0166a.i(!false);
            sparseBooleanArray2.append(iA2, true);
        }
        AbstractC0166a.i(!false);
        sparseBooleanArray2.append(3, true);
        AbstractC0166a.i(!false);
        sparseBooleanArray2.append(9, true);
        AbstractC0166a.i(!false);
        this.w = new Q(new C0172g(sparseBooleanArray2));
        this.x = E.f20610s;
        this.f20857z = -1;
        this.f20841f = a2.a(looper, null);
        C1143l c1143l = new C1143l(this, 0);
        this.f20856y = N.h(oVar);
        if (bVar != null) {
            AbstractC0166a.i(bVar.f3350f == null || ((ImmutableList) bVar.c.f2553b).isEmpty());
            bVar.f3350f = d0Var;
            bVar.f3351g = new C4.C(new Handler(looper, null));
            C4.m mVar = bVar.f3349e;
            bVar.f3349e = new C4.m(mVar.f612d, looper, mVar.f610a, new D4.k(bVar, d0Var));
            E1(bVar);
            Handler handler = new Handler(looper);
            pVar.getClass();
            C0165e c0165e = pVar.f269b;
            c0165e.getClass();
            CopyOnWriteArrayList<C0164d> copyOnWriteArrayList = (CopyOnWriteArrayList) c0165e.f234b;
            for (C0164d c0164d : copyOnWriteArrayList) {
                if (c0164d.f232b == bVar) {
                    c0164d.c = true;
                    copyOnWriteArrayList.remove(c0164d);
                }
            }
            copyOnWriteArrayList.add(new C0164d(bVar, handler));
        }
        this.f20842g = new C1152v(abstractC1135dArr, jVar, oVar, c1139h, pVar, this.f20850q, bVar, z11, c1138g, j, looper, a2, c1143l);
    }

    public static long H1(N n6) {
        h0 h0Var = new h0();
        g0 g0Var = new g0();
        n6.f20673a.g(n6.f20674b.f35603a, g0Var);
        long j = n6.c;
        return j == -9223372036854775807L ? n6.f20673a.m(g0Var.c, h0Var, 0L).f20820l : g0Var.f20799e + j;
    }

    public static boolean I1(N n6) {
        return n6.f20676e == 3 && n6.f20681l && n6.f20682m == 0;
    }

    public final void E1(S s10) {
        C4.m mVar = this.f20843h;
        if (mVar.f615g) {
            return;
        }
        s10.getClass();
        mVar.f612d.add(new C4.l(s10));
    }

    public final long F1(N n6) {
        if (n6.f20673a.o()) {
            return AbstractC1137f.b(this.f20838A);
        }
        if (n6.f20674b.a()) {
            return n6.f20688s;
        }
        i0 i0Var = n6.f20673a;
        p146l4.q qVar = n6.f20674b;
        long j = n6.f20688s;
        Object obj = qVar.f35603a;
        g0 g0Var = this.j;
        i0Var.g(obj, g0Var);
        return j + g0Var.f20799e;
    }

    public final int G1() {
        if (this.f20856y.f20673a.o()) {
            return this.f20857z;
        }
        N n6 = this.f20856y;
        return n6.f20673a.g(n6.f20674b.f35603a, this.j).c;
    }

    public final void J1(ExoPlaybackException exoPlaybackException) {
        N n6 = this.f20856y;
        N nA = n6.a(n6.f20674b);
        nA.f20686q = nA.f20688s;
        nA.f20687r = 0L;
        N nF = nA.f(1);
        if (exoPlaybackException != null) {
            nF = nF.e(exoPlaybackException);
        }
        N n8 = nF;
        this.f20851r++;
        C4.C c = this.f20842g.f20913g;
        c.getClass();
        C4.B b10 = C4.C.b();
        b10.f563a = c.f565a.obtainMessage(6);
        b10.b();
        L1(n8, 0, 1, n8.f20673a.o() && !this.f20856y.f20673a.o(), 4, F1(n8));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0091  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1  */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x00f1, please report this as an issue */
    public final void K1() {
        boolean z10;
        boolean z11;
        h0 h0Var = (h0) this.f158b;
        Q q3 = this.w;
        P p3 = new P(0);
        C0171f c0171f = (C0171f) p3.f20693b;
        C0172g c0172g = this.f20839d.f20694a;
        c0171f.getClass();
        boolean z12 = false;
        for (int i3 = 0; i3 < c0172g.f601a.size(); i3++) {
            c0171f.c(c0172g.a(i3));
        }
        p3.c(3, !s1());
        p3.c(4, r1() && !s1());
        p3.c(5, q1() && !s1());
        if (this.f20856y.f20673a.o()) {
            z10 = false;
        } else if (!q1()) {
            i0 i0VarH1 = h1();
            if (!i0VarH1.o() && i0VarH1.m(i1(), h0Var, 0L).a() && !r1()) {
                z10 = false;
            } else if (s1()) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else if (s1()) {
            z10 = true;
        } else {
            z10 = false;
        }
        p3.c(6, z10);
        p3.c(7, p1() && !s1());
        if (!this.f20856y.f20673a.o()) {
            if (!p1()) {
                i0 i0VarH2 = h1();
                if (!i0VarH2.o() && i0VarH2.m(i1(), h0Var, 0L).a()) {
                    i0 i0Var = this.f20856y.f20673a;
                    if (!i0Var.o() && i0Var.m(i1(), h0Var, 0L).f20818h) {
                        z11 = s1();
                    }
                }
            } else if (s1()) {
            }
        }
        p3.c(8, z11);
        p3.c(9, !s1());
        p3.c(10, r1() && !s1());
        if (r1() && !s1()) {
            z12 = true;
        }
        p3.c(11, z12);
        Q q6 = new Q(c0171f.f());
        this.w = q6;
        if (q6.equals(q3)) {
            return;
        }
        this.f20843h.b(14, new C1143l(this, 2));
    }

    public final void L1(final N n6, final int i3, final int i10, boolean z10, int i11, long j) {
        int i12;
        Pair pair;
        int i13;
        C c;
        Object obj;
        int i14;
        Object obj2;
        int iB;
        long jH1;
        long jH2;
        Object obj3;
        Object obj4;
        int iB2;
        N n8 = this.f20856y;
        this.f20856y = n6;
        boolean zEquals = n8.f20673a.equals(n6.f20673a);
        h0 h0Var = (h0) this.f158b;
        g0 g0Var = this.j;
        i0 i0Var = n8.f20673a;
        p146l4.q qVar = n8.f20674b;
        i0 i0Var2 = n6.f20673a;
        p146l4.q qVar2 = n6.f20674b;
        if (i0Var2.o() && i0Var.o()) {
            pair = new Pair(Boolean.FALSE, -1);
            i12 = 3;
        } else {
            i12 = 3;
            if (i0Var2.o() != i0Var.o()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (i0Var.m(i0Var.g(qVar.f35603a, g0Var).c, h0Var, 0L).f20812a.equals(i0Var2.m(i0Var2.g(qVar2.f35603a, g0Var).c, h0Var, 0L).f20812a)) {
                pair = (z10 && i11 == 0 && qVar.f35605d < qVar2.f35605d) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
            } else {
                if (z10 && i11 == 0) {
                    i13 = 1;
                } else if (z10 && i11 == 1) {
                    i13 = 2;
                } else {
                    if (zEquals) {
                        throw new IllegalStateException();
                    }
                    i13 = 3;
                }
                pair = new Pair(Boolean.TRUE, Integer.valueOf(i13));
            }
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        int iIntValue = ((Integer) pair.second).intValue();
        E e10 = this.x;
        if (zBooleanValue) {
            C c10 = n6.f20673a.o() ? null : n6.f20673a.m(n6.f20673a.g(n6.f20674b.f35603a, this.j).c, (h0) this.f158b, 0L).c;
            c = c10;
            e10 = c10 != null ? c10.f20593d : E.f20610s;
        } else {
            c = null;
        }
        if (!n8.j.equals(n6.j)) {
            D dA = e10.a();
            List list = n6.j;
            for (int i15 = 0; i15 < list.size(); i15++) {
                p044d4.c cVar = (p044d4.c) list.get(i15);
                int i16 = 0;
                while (true) {
                    p044d4.b[] bVarArr = cVar.f30001a;
                    if (i16 < bVarArr.length) {
                        bVarArr[i16].e(dA);
                        i16++;
                    }
                }
            }
            e10 = new E(dA);
        }
        boolean zEquals2 = e10.equals(this.x);
        this.x = e10;
        if (!n8.f20673a.equals(n6.f20673a)) {
            final int i17 = 0;
            this.f20843h.b(0, new C4.j() { // from class: com.google.android.exoplayer2.m
                @Override // C4.j
                public final void invoke(Object obj5) {
                    S s10 = (S) obj5;
                    switch (i17) {
                        case 0:
                            i0 i0Var3 = n6.f20673a;
                            s10.g(i3);
                            break;
                        default:
                            s10.o(i3, n6.f20681l);
                            break;
                    }
                }
            });
        }
        if (z10) {
            g0 g0Var2 = new g0();
            if (n8.f20673a.o()) {
                obj = null;
                i14 = -1;
                obj2 = null;
                iB = -1;
            } else {
                Object obj5 = n8.f20674b.f35603a;
                n8.f20673a.g(obj5, g0Var2);
                int i18 = g0Var2.c;
                obj2 = obj5;
                i14 = i18;
                iB = n8.f20673a.b(obj5);
                obj = n8.f20673a.m(i18, (h0) this.f158b, 0L).f20812a;
            }
            if (i11 == 0) {
                jH1 = g0Var2.f20799e + g0Var2.f20798d;
                if (n8.f20674b.a()) {
                    p146l4.q qVar3 = n8.f20674b;
                    jH1 = g0Var2.a(qVar3.f35604b, qVar3.c);
                    jH2 = H1(n8);
                } else {
                    if (n8.f20674b.f35606e != -1 && this.f20856y.f20674b.a()) {
                        jH1 = H1(this.f20856y);
                    }
                    jH2 = jH1;
                }
            } else if (n8.f20674b.a()) {
                jH1 = n8.f20688s;
                jH2 = H1(n8);
            } else {
                jH1 = g0Var2.f20799e + n8.f20688s;
                jH2 = jH1;
            }
            long jC = AbstractC1137f.c(jH1);
            long jC2 = AbstractC1137f.c(jH2);
            p146l4.q qVar4 = n8.f20674b;
            U u3 = new U(obj, i14, obj2, iB, jC, jC2, qVar4.f35604b, qVar4.c);
            int iI1 = i1();
            if (this.f20856y.f20673a.o()) {
                obj3 = null;
                obj4 = null;
                iB2 = -1;
            } else {
                N n10 = this.f20856y;
                Object obj6 = n10.f20674b.f35603a;
                n10.f20673a.g(obj6, this.j);
                iB2 = this.f20856y.f20673a.b(obj6);
                obj4 = obj6;
                obj3 = this.f20856y.f20673a.m(iI1, (h0) this.f158b, 0L).f20812a;
            }
            long jC3 = AbstractC1137f.c(j);
            long jC4 = this.f20856y.f20674b.a() ? AbstractC1137f.c(H1(this.f20856y)) : jC3;
            p146l4.q qVar5 = this.f20856y.f20674b;
            this.f20843h.b(12, new C1092p(i11, u3, new U(obj3, iI1, obj4, iB2, jC3, jC4, qVar5.f35604b, qVar5.c)));
        }
        if (zBooleanValue) {
            this.f20843h.b(1, new F8.i(c, iIntValue));
        }
        if (n8.f20677f != n6.f20677f) {
            final int i19 = 8;
            this.f20843h.b(11, new C4.j() { // from class: com.google.android.exoplayer2.k
                @Override // C4.j
                public final void invoke(Object obj7) {
                    S s10 = (S) obj7;
                    switch (i19) {
                        case 0:
                            s10.w(n6.f20677f);
                            break;
                        case 1:
                            s10.r(n6.j);
                            break;
                        case 2:
                            N n11 = n6;
                            boolean z11 = n11.f20678g;
                            s10.getClass();
                            s10.n(n11.f20678g);
                            break;
                        case 3:
                            N n12 = n6;
                            s10.x(n12.f20676e, n12.f20681l);
                            break;
                        case 4:
                            s10.s(n6.f20676e);
                            break;
                        case 5:
                            s10.c(n6.f20682m);
                            break;
                        case 6:
                            s10.q(C1146o.I1(n6));
                            break;
                        case 7:
                            s10.i(n6.f20683n);
                            break;
                        default:
                            ExoPlaybackException exoPlaybackException = n6.f20677f;
                            s10.getClass();
                            break;
                    }
                }
            });
            if (n6.f20677f != null) {
                final int i20 = 0;
                this.f20843h.b(11, new C4.j() { // from class: com.google.android.exoplayer2.k
                    @Override // C4.j
                    public final void invoke(Object obj7) {
                        S s10 = (S) obj7;
                        switch (i20) {
                            case 0:
                                s10.w(n6.f20677f);
                                break;
                            case 1:
                                s10.r(n6.j);
                                break;
                            case 2:
                                N n11 = n6;
                                boolean z11 = n11.f20678g;
                                s10.getClass();
                                s10.n(n11.f20678g);
                                break;
                            case 3:
                                N n12 = n6;
                                s10.x(n12.f20676e, n12.f20681l);
                                break;
                            case 4:
                                s10.s(n6.f20676e);
                                break;
                            case 5:
                                s10.c(n6.f20682m);
                                break;
                            case 6:
                                s10.q(C1146o.I1(n6));
                                break;
                            case 7:
                                s10.i(n6.f20683n);
                                break;
                            default:
                                ExoPlaybackException exoPlaybackException = n6.f20677f;
                                s10.getClass();
                                break;
                        }
                    }
                });
            }
        }
        p301z4.o oVar = n8.f20680i;
        p301z4.o oVar2 = n6.f20680i;
        if (oVar != oVar2) {
            Ac.c cVar2 = this.f20840e;
            Object obj7 = oVar2.f39585d;
            cVar2.getClass();
            this.f20843h.b(2, new F8.d(6, n6, new p301z4.m(n6.f20680i.c)));
        }
        if (!n8.j.equals(n6.j)) {
            final int i21 = 1;
            this.f20843h.b(i12, new C4.j() { // from class: com.google.android.exoplayer2.k
                @Override // C4.j
                public final void invoke(Object obj8) {
                    S s10 = (S) obj8;
                    switch (i21) {
                        case 0:
                            s10.w(n6.f20677f);
                            break;
                        case 1:
                            s10.r(n6.j);
                            break;
                        case 2:
                            N n11 = n6;
                            boolean z11 = n11.f20678g;
                            s10.getClass();
                            s10.n(n11.f20678g);
                            break;
                        case 3:
                            N n12 = n6;
                            s10.x(n12.f20676e, n12.f20681l);
                            break;
                        case 4:
                            s10.s(n6.f20676e);
                            break;
                        case 5:
                            s10.c(n6.f20682m);
                            break;
                        case 6:
                            s10.q(C1146o.I1(n6));
                            break;
                        case 7:
                            s10.i(n6.f20683n);
                            break;
                        default:
                            ExoPlaybackException exoPlaybackException = n6.f20677f;
                            s10.getClass();
                            break;
                    }
                }
            });
        }
        if (!zEquals2) {
            this.f20843h.b(15, new D4.k(this.x, 13));
        }
        if (n8.f20678g != n6.f20678g) {
            final int i22 = 2;
            this.f20843h.b(4, new C4.j() { // from class: com.google.android.exoplayer2.k
                @Override // C4.j
                public final void invoke(Object obj8) {
                    S s10 = (S) obj8;
                    switch (i22) {
                        case 0:
                            s10.w(n6.f20677f);
                            break;
                        case 1:
                            s10.r(n6.j);
                            break;
                        case 2:
                            N n11 = n6;
                            boolean z11 = n11.f20678g;
                            s10.getClass();
                            s10.n(n11.f20678g);
                            break;
                        case 3:
                            N n12 = n6;
                            s10.x(n12.f20676e, n12.f20681l);
                            break;
                        case 4:
                            s10.s(n6.f20676e);
                            break;
                        case 5:
                            s10.c(n6.f20682m);
                            break;
                        case 6:
                            s10.q(C1146o.I1(n6));
                            break;
                        case 7:
                            s10.i(n6.f20683n);
                            break;
                        default:
                            ExoPlaybackException exoPlaybackException = n6.f20677f;
                            s10.getClass();
                            break;
                    }
                }
            });
        }
        if (n8.f20676e != n6.f20676e || n8.f20681l != n6.f20681l) {
            final int i23 = 3;
            this.f20843h.b(-1, new C4.j() { // from class: com.google.android.exoplayer2.k
                @Override // C4.j
                public final void invoke(Object obj8) {
                    S s10 = (S) obj8;
                    switch (i23) {
                        case 0:
                            s10.w(n6.f20677f);
                            break;
                        case 1:
                            s10.r(n6.j);
                            break;
                        case 2:
                            N n11 = n6;
                            boolean z11 = n11.f20678g;
                            s10.getClass();
                            s10.n(n11.f20678g);
                            break;
                        case 3:
                            N n12 = n6;
                            s10.x(n12.f20676e, n12.f20681l);
                            break;
                        case 4:
                            s10.s(n6.f20676e);
                            break;
                        case 5:
                            s10.c(n6.f20682m);
                            break;
                        case 6:
                            s10.q(C1146o.I1(n6));
                            break;
                        case 7:
                            s10.i(n6.f20683n);
                            break;
                        default:
                            ExoPlaybackException exoPlaybackException = n6.f20677f;
                            s10.getClass();
                            break;
                    }
                }
            });
        }
        if (n8.f20676e != n6.f20676e) {
            final int i24 = 4;
            this.f20843h.b(5, new C4.j() { // from class: com.google.android.exoplayer2.k
                @Override // C4.j
                public final void invoke(Object obj8) {
                    S s10 = (S) obj8;
                    switch (i24) {
                        case 0:
                            s10.w(n6.f20677f);
                            break;
                        case 1:
                            s10.r(n6.j);
                            break;
                        case 2:
                            N n11 = n6;
                            boolean z11 = n11.f20678g;
                            s10.getClass();
                            s10.n(n11.f20678g);
                            break;
                        case 3:
                            N n12 = n6;
                            s10.x(n12.f20676e, n12.f20681l);
                            break;
                        case 4:
                            s10.s(n6.f20676e);
                            break;
                        case 5:
                            s10.c(n6.f20682m);
                            break;
                        case 6:
                            s10.q(C1146o.I1(n6));
                            break;
                        case 7:
                            s10.i(n6.f20683n);
                            break;
                        default:
                            ExoPlaybackException exoPlaybackException = n6.f20677f;
                            s10.getClass();
                            break;
                    }
                }
            });
        }
        if (n8.f20681l != n6.f20681l) {
            final int i25 = 1;
            this.f20843h.b(6, new C4.j() { // from class: com.google.android.exoplayer2.m
                @Override // C4.j
                public final void invoke(Object obj8) {
                    S s10 = (S) obj8;
                    switch (i25) {
                        case 0:
                            i0 i0Var3 = n6.f20673a;
                            s10.g(i10);
                            break;
                        default:
                            s10.o(i10, n6.f20681l);
                            break;
                    }
                }
            });
        }
        if (n8.f20682m != n6.f20682m) {
            final int i26 = 5;
            this.f20843h.b(7, new C4.j() { // from class: com.google.android.exoplayer2.k
                @Override // C4.j
                public final void invoke(Object obj8) {
                    S s10 = (S) obj8;
                    switch (i26) {
                        case 0:
                            s10.w(n6.f20677f);
                            break;
                        case 1:
                            s10.r(n6.j);
                            break;
                        case 2:
                            N n11 = n6;
                            boolean z11 = n11.f20678g;
                            s10.getClass();
                            s10.n(n11.f20678g);
                            break;
                        case 3:
                            N n12 = n6;
                            s10.x(n12.f20676e, n12.f20681l);
                            break;
                        case 4:
                            s10.s(n6.f20676e);
                            break;
                        case 5:
                            s10.c(n6.f20682m);
                            break;
                        case 6:
                            s10.q(C1146o.I1(n6));
                            break;
                        case 7:
                            s10.i(n6.f20683n);
                            break;
                        default:
                            ExoPlaybackException exoPlaybackException = n6.f20677f;
                            s10.getClass();
                            break;
                    }
                }
            });
        }
        if (I1(n8) != I1(n6)) {
            final int i27 = 6;
            this.f20843h.b(8, new C4.j() { // from class: com.google.android.exoplayer2.k
                @Override // C4.j
                public final void invoke(Object obj8) {
                    S s10 = (S) obj8;
                    switch (i27) {
                        case 0:
                            s10.w(n6.f20677f);
                            break;
                        case 1:
                            s10.r(n6.j);
                            break;
                        case 2:
                            N n11 = n6;
                            boolean z11 = n11.f20678g;
                            s10.getClass();
                            s10.n(n11.f20678g);
                            break;
                        case 3:
                            N n12 = n6;
                            s10.x(n12.f20676e, n12.f20681l);
                            break;
                        case 4:
                            s10.s(n6.f20676e);
                            break;
                        case 5:
                            s10.c(n6.f20682m);
                            break;
                        case 6:
                            s10.q(C1146o.I1(n6));
                            break;
                        case 7:
                            s10.i(n6.f20683n);
                            break;
                        default:
                            ExoPlaybackException exoPlaybackException = n6.f20677f;
                            s10.getClass();
                            break;
                    }
                }
            });
        }
        if (!n8.f20683n.equals(n6.f20683n)) {
            final int i28 = 7;
            this.f20843h.b(13, new C4.j() { // from class: com.google.android.exoplayer2.k
                @Override // C4.j
                public final void invoke(Object obj8) {
                    S s10 = (S) obj8;
                    switch (i28) {
                        case 0:
                            s10.w(n6.f20677f);
                            break;
                        case 1:
                            s10.r(n6.j);
                            break;
                        case 2:
                            N n11 = n6;
                            boolean z11 = n11.f20678g;
                            s10.getClass();
                            s10.n(n11.f20678g);
                            break;
                        case 3:
                            N n12 = n6;
                            s10.x(n12.f20676e, n12.f20681l);
                            break;
                        case 4:
                            s10.s(n6.f20676e);
                            break;
                        case 5:
                            s10.c(n6.f20682m);
                            break;
                        case 6:
                            s10.q(C1146o.I1(n6));
                            break;
                        case 7:
                            s10.i(n6.f20683n);
                            break;
                        default:
                            ExoPlaybackException exoPlaybackException = n6.f20677f;
                            s10.getClass();
                            break;
                    }
                }
            });
        }
        K1();
        this.f20843h.a();
        if (n8.f20684o != n6.f20684o) {
            Iterator it = this.f20844i.iterator();
            while (it.hasNext()) {
                ((b0) it.next()).getClass();
            }
        }
        if (n8.f20685p != n6.f20685p) {
            Iterator it2 = this.f20844i.iterator();
            while (it2.hasNext()) {
                d0.F1(((b0) it2.next()).f20738a);
            }
        }
    }

    @Override // Ac.c
    public final long b1() {
        if (!s1()) {
            return g1();
        }
        N n6 = this.f20856y;
        i0 i0Var = n6.f20673a;
        Object obj = n6.f20674b.f35603a;
        g0 g0Var = this.j;
        i0Var.g(obj, g0Var);
        N n8 = this.f20856y;
        if (n8.c == -9223372036854775807L) {
            return AbstractC1137f.c(n8.f20673a.m(i1(), (h0) this.f158b, 0L).f20820l);
        }
        return AbstractC1137f.c(this.f20856y.c) + AbstractC1137f.c(g0Var.f20799e);
    }

    @Override // Ac.c
    public final int d1() {
        if (s1()) {
            return this.f20856y.f20674b.f35604b;
        }
        return -1;
    }

    @Override // Ac.c
    public final int e1() {
        if (s1()) {
            return this.f20856y.f20674b.c;
        }
        return -1;
    }

    @Override // Ac.c
    public final int f1() {
        if (this.f20856y.f20673a.o()) {
            return 0;
        }
        N n6 = this.f20856y;
        return n6.f20673a.b(n6.f20674b.f35603a);
    }

    @Override // Ac.c
    public final long g1() {
        return AbstractC1137f.c(F1(this.f20856y));
    }

    @Override // Ac.c
    public final i0 h1() {
        return this.f20856y.f20673a;
    }

    @Override // Ac.c
    public final int i1() {
        int iG1 = G1();
        if (iG1 == -1) {
            return 0;
        }
        return iG1;
    }

    @Override // Ac.c
    public final int k1() {
        return this.f20850q;
    }

    @Override // Ac.c
    public final long n1() {
        return AbstractC1137f.c(this.f20856y.f20687r);
    }

    @Override // Ac.c
    public final boolean s1() {
        return this.f20856y.f20674b.a();
    }

    @Override // Ac.c
    public final void l1() {
    }
}
