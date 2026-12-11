package androidx.compose.runtime;

import B4.C0165e;
import android.os.Trace;
import androidx.compose.runtime.changelist.C0665a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.runtime.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0700s implements InterfaceC0715z, InterfaceC0693o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0695p f10843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.node.o0 f10844b;
    public final AtomicReference c = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10845d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.v f10846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z0 f10847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0165e f10848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.collection.w f10849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.collection.w f10850i;
    public final C0165e j;
    public final C0665a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0665a f10851l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0165e f10852m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0165e f10853n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10854o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final T f10855p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0691n f10856q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10857r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Function2 f10858s;

    public C0700s(AbstractC0695p abstractC0695p, androidx.compose.ui.node.o0 o0Var) {
        this.f10843a = abstractC0695p;
        this.f10844b = o0Var;
        androidx.collection.v vVar = new androidx.collection.v(new androidx.collection.w());
        this.f10846e = vVar;
        z0 z0Var = new z0();
        if (abstractC0695p.c()) {
            z0Var.j = new androidx.collection.p();
        }
        if (abstractC0695p.e()) {
            z0Var.b();
        }
        this.f10847f = z0Var;
        this.f10848g = new C0165e(20);
        this.f10849h = new androidx.collection.w();
        this.f10850i = new androidx.collection.w();
        this.j = new C0165e(20);
        C0665a c0665a = new C0665a();
        this.k = c0665a;
        C0665a c0665a2 = new C0665a();
        this.f10851l = c0665a2;
        this.f10852m = new C0165e(20);
        this.f10853n = new C0165e(20);
        this.f10855p = new T(6);
        C0691n c0691n = new C0691n(o0Var, abstractC0695p, z0Var, vVar, c0665a, c0665a2, this);
        abstractC0695p.l(c0691n);
        this.f10856q = c0691n;
        this.f10858s = AbstractC0677g.f10752a;
    }

    public final void a() {
        this.c.set(null);
        this.k.f10698a.c();
        this.f10851l.f10698a.c();
        androidx.collection.v vVar = this.f10846e;
        if (vVar.f8089a.b()) {
            return;
        }
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        if (vVar.f8089a.b()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = vVar.iterator();
            while (true) {
                androidx.collection.u uVar = (androidx.collection.u) it;
                if (!uVar.hasNext()) {
                    Trace.endSection();
                    return;
                } else {
                    InterfaceC0710u0 interfaceC0710u0 = (InterfaceC0710u0) uVar.next();
                    uVar.remove();
                    interfaceC0710u0.c();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    public final void b(Object obj, boolean z10) {
        int i3;
        Object objB = ((androidx.collection.t) this.f10848g.f234b).b(obj);
        if (objB == null) {
            return;
        }
        boolean z11 = objB instanceof androidx.collection.w;
        androidx.collection.w wVar = this.f10849h;
        androidx.collection.w wVar2 = this.f10850i;
        C0165e c0165e = this.f10852m;
        if (!z11) {
            C0699r0 c0699r0 = (C0699r0) objB;
            if (c0165e.P(obj, c0699r0) || c0699r0.c(obj) == InvalidationResult.IGNORED) {
                return;
            }
            if (c0699r0.f10842g == null || z10) {
                wVar.d(c0699r0);
                return;
            } else {
                wVar2.d(c0699r0);
                return;
            }
        }
        androidx.collection.w wVar3 = (androidx.collection.w) objB;
        Object[] objArr = wVar3.f8028b;
        long[] jArr = wVar3.f8027a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j = jArr[i10];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8;
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                int i13 = 0;
                while (i13 < i12) {
                    if ((255 & j) < 128) {
                        C0699r0 c0699r1 = (C0699r0) objArr[(i10 << 3) + i13];
                        if (c0165e.P(obj, c0699r1)) {
                            i3 = i11;
                        } else {
                            i3 = i11;
                            if (c0699r1.c(obj) != InvalidationResult.IGNORED) {
                                if (c0699r1.f10842g == null || z10) {
                                    wVar.d(c0699r1);
                                } else {
                                    wVar2.d(c0699r1);
                                }
                            }
                        }
                    } else {
                        i3 = i11;
                    }
                    j >>= i3;
                    i13++;
                    i11 = i3;
                }
                if (i12 != i11) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0241 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0243 A[LOOP:6: B:94:0x01ef->B:111:0x0243, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x0250 A[EDGE_INSN: B:204:0x0250->B:113:0x0250 BREAK  A[LOOP:6: B:94:0x01ef->B:111:0x0243], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0126 A[EDGE_INSN: B:224:0x0126->B:219:0x0126 BREAK  A[LOOP:13: B:63:0x0159->B:74:0x018d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x018d A[LOOP:13: B:63:0x0159->B:74:0x018d, LOOP_END] */
    public final void c(Set set, boolean z10) {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j9;
        boolean zA;
        long[] jArr3;
        long j10;
        long[] jArr4;
        long[] jArr5;
        int i3;
        long j11;
        boolean zB;
        int i10;
        long j12;
        long[] jArr6;
        long[] jArr7;
        char c10;
        long j13;
        int i11;
        int i12;
        boolean z11 = set instanceof androidx.compose.runtime.collection.e;
        C0165e c0165e = this.j;
        Object obj = null;
        int i13 = 8;
        if (z11) {
            androidx.collection.B b10 = ((androidx.compose.runtime.collection.e) set).f10721a;
            Object[] objArr = b10.f8028b;
            long[] jArr8 = b10.f8027a;
            int length = jArr8.length - 2;
            if (length >= 0) {
                int i14 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j14 = jArr8[i14];
                    char c11 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i15 = 8 - ((~(i14 - length)) >>> 31);
                        int i16 = 0;
                        while (i16 < i15) {
                            if ((j14 & 255) < 128) {
                                Object obj2 = objArr[(i14 << 3) + i16];
                                c10 = c11;
                                if (obj2 instanceof C0699r0) {
                                    ((C0699r0) obj2).c(obj);
                                } else {
                                    b(obj2, z10);
                                    Object objB = ((androidx.collection.t) c0165e.f234b).b(obj2);
                                    if (objB != null) {
                                        if (objB instanceof androidx.collection.w) {
                                            androidx.collection.w wVar = (androidx.collection.w) objB;
                                            Object[] objArr2 = wVar.f8028b;
                                            long[] jArr9 = wVar.f8027a;
                                            int length2 = jArr9.length - 2;
                                            if (length2 >= 0) {
                                                int i17 = i13;
                                                i11 = length;
                                                int i18 = 0;
                                                while (true) {
                                                    long j15 = jArr9[i18];
                                                    j13 = j14;
                                                    long[] jArr10 = jArr9;
                                                    if ((((~j15) << c10) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                                        int i20 = 0;
                                                        while (i20 < i19) {
                                                            if ((j15 & 255) < 128) {
                                                                b((D) objArr2[(i18 << 3) + i20], z10);
                                                            }
                                                            j15 >>= i17;
                                                            i20++;
                                                            jArr8 = jArr8;
                                                        }
                                                        jArr7 = jArr8;
                                                        if (i19 != i17) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr7 = jArr8;
                                                    }
                                                    if (i18 == length2) {
                                                        break;
                                                    }
                                                    i18++;
                                                    jArr9 = jArr10;
                                                    j14 = j13;
                                                    jArr8 = jArr7;
                                                    i17 = 8;
                                                }
                                            }
                                        } else {
                                            jArr7 = jArr8;
                                            j13 = j14;
                                            i11 = length;
                                            b((D) objB, z10);
                                        }
                                    }
                                    i12 = 8;
                                }
                                jArr7 = jArr8;
                                j13 = j14;
                                i11 = length;
                                i12 = 8;
                            } else {
                                jArr7 = jArr8;
                                c10 = c11;
                                j13 = j14;
                                i11 = length;
                                i12 = i13;
                            }
                            j14 = j13 >> i12;
                            i16++;
                            length = i11;
                            i13 = i12;
                            c11 = c10;
                            jArr8 = jArr7;
                            obj = null;
                        }
                        jArr6 = jArr8;
                        c = c11;
                        int i21 = length;
                        if (i15 != i13) {
                            break;
                        } else {
                            length = i21;
                        }
                    } else {
                        jArr6 = jArr8;
                        c = 7;
                    }
                    if (i14 == length) {
                        break;
                    }
                    i14++;
                    jArr8 = jArr6;
                    obj = null;
                    i13 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof C0699r0) {
                    ((C0699r0) obj3).c(null);
                } else {
                    b(obj3, z10);
                    Object objB2 = ((androidx.collection.t) c0165e.f234b).b(obj3);
                    if (objB2 != null) {
                        if (objB2 instanceof androidx.collection.w) {
                            androidx.collection.w wVar2 = (androidx.collection.w) objB2;
                            Object[] objArr3 = wVar2.f8028b;
                            long[] jArr11 = wVar2.f8027a;
                            int length3 = jArr11.length - 2;
                            if (length3 >= 0) {
                                int i22 = 0;
                                while (true) {
                                    long j16 = jArr11[i22];
                                    if ((((~j16) << 7) & j16 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i22 != length3) {
                                            break;
                                            break;
                                        }
                                        i22++;
                                    } else {
                                        int i23 = 8 - ((~(i22 - length3)) >>> 31);
                                        for (int i24 = 0; i24 < i23; i24++) {
                                            if ((j16 & 255) < 128) {
                                                b((D) objArr3[(i22 << 3) + i24], z10);
                                            }
                                            j16 >>= 8;
                                        }
                                        if (i23 != 8) {
                                            break;
                                        } else if (i22 != length3) {
                                            break;
                                        } else {
                                            i22++;
                                        }
                                    }
                                }
                            }
                        } else {
                            b((D) objB2, z10);
                        }
                    }
                }
            }
        }
        C0165e c0165e2 = this.f10848g;
        androidx.collection.w wVar3 = this.f10849h;
        if (z10) {
            androidx.collection.w wVar4 = this.f10850i;
            if (wVar4.c()) {
                androidx.collection.t tVar = (androidx.collection.t) c0165e2.f234b;
                long[] jArr12 = tVar.f8093a;
                int length4 = jArr12.length - 2;
                if (length4 >= 0) {
                    int i25 = 0;
                    while (true) {
                        long j17 = jArr12[i25];
                        if ((((~j17) << c) & j17 & j3) != j3) {
                            int i26 = 8 - ((~(i25 - length4)) >>> 31);
                            int i27 = 0;
                            while (i27 < i26) {
                                if ((j17 & j2) < j) {
                                    int i28 = (i25 << 3) + i27;
                                    Object obj4 = tVar.f8094b[i28];
                                    Object obj5 = tVar.c[i28];
                                    if (obj5 instanceof androidx.collection.w) {
                                        androidx.collection.w wVar5 = (androidx.collection.w) obj5;
                                        Object[] objArr4 = wVar5.f8028b;
                                        long[] jArr13 = wVar5.f8027a;
                                        int length5 = jArr13.length - 2;
                                        if (length5 >= 0) {
                                            j11 = j17;
                                            int i29 = 0;
                                            while (true) {
                                                long j18 = jArr13[i29];
                                                jArr5 = jArr12;
                                                i3 = length4;
                                                if ((((~j18) << c) & j18 & j3) != j3) {
                                                    int i30 = 8 - ((~(i29 - length5)) >>> 31);
                                                    for (int i31 = 0; i31 < i30; i31 = i10 + 1) {
                                                        if ((j18 & j2) < j) {
                                                            i10 = i31;
                                                            int i32 = (i29 << 3) + i10;
                                                            j12 = j18;
                                                            C0699r0 c0699r0 = (C0699r0) objArr4[i32];
                                                            if (wVar4.a(c0699r0) || wVar3.a(c0699r0)) {
                                                                wVar5.k(i32);
                                                            }
                                                        } else {
                                                            i10 = i31;
                                                            j12 = j18;
                                                        }
                                                        j18 = j12 >> 8;
                                                    }
                                                    if (i30 != 8) {
                                                        break;
                                                    }
                                                    if (i29 != length5) {
                                                        break;
                                                    }
                                                    i29++;
                                                    length4 = i3;
                                                    jArr12 = jArr5;
                                                } else if (i29 != length5) {
                                                    break;
                                                    break;
                                                } else {
                                                    i29++;
                                                    length4 = i3;
                                                    jArr12 = jArr5;
                                                }
                                            }
                                        } else {
                                            jArr5 = jArr12;
                                            i3 = length4;
                                            j11 = j17;
                                        }
                                        zB = wVar5.b();
                                    } else {
                                        jArr5 = jArr12;
                                        i3 = length4;
                                        j11 = j17;
                                        kotlin.jvm.internal.h.e(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                        C0699r0 c0699r1 = (C0699r0) obj5;
                                        zB = wVar4.a(c0699r1) || wVar3.a(c0699r1);
                                    }
                                    if (zB) {
                                        tVar.h(i28);
                                    }
                                } else {
                                    jArr5 = jArr12;
                                    i3 = length4;
                                    j11 = j17;
                                }
                                j17 = j11 >> 8;
                                i27++;
                                length4 = i3;
                                jArr12 = jArr5;
                            }
                            jArr4 = jArr12;
                            int i33 = length4;
                            if (i26 != 8) {
                                break;
                            } else {
                                length4 = i33;
                            }
                        } else {
                            jArr4 = jArr12;
                        }
                        if (i25 == length4) {
                            break;
                        }
                        i25++;
                        jArr12 = jArr4;
                    }
                }
                wVar4.e();
                h();
                return;
            }
        }
        if (wVar3.c()) {
            androidx.collection.t tVar2 = (androidx.collection.t) c0165e2.f234b;
            long[] jArr14 = tVar2.f8093a;
            int length6 = jArr14.length - 2;
            if (length6 >= 0) {
                int i34 = 0;
                while (true) {
                    long j19 = jArr14[i34];
                    if ((((~j19) << c) & j19 & j3) != j3) {
                        int i35 = 8 - ((~(i34 - length6)) >>> 31);
                        int i36 = 0;
                        while (i36 < i35) {
                            if ((j19 & j2) < j) {
                                int i37 = (i34 << 3) + i36;
                                Object obj6 = tVar2.f8094b[i37];
                                Object obj7 = tVar2.c[i37];
                                if (obj7 instanceof androidx.collection.w) {
                                    androidx.collection.w wVar6 = (androidx.collection.w) obj7;
                                    Object[] objArr5 = wVar6.f8028b;
                                    long[] jArr15 = wVar6.f8027a;
                                    int length7 = jArr15.length - 2;
                                    if (length7 >= 0) {
                                        j9 = j19;
                                        int i38 = 0;
                                        while (true) {
                                            long j20 = jArr15[i38];
                                            Object[] objArr6 = objArr5;
                                            long[] jArr16 = jArr15;
                                            if ((((~j20) << c) & j20 & j3) != j3) {
                                                int i39 = 8 - ((~(i38 - length7)) >>> 31);
                                                int i40 = 0;
                                                while (i40 < i39) {
                                                    if ((j20 & j2) < j) {
                                                        jArr3 = jArr14;
                                                        int i41 = (i38 << 3) + i40;
                                                        j10 = j20;
                                                        if (wVar3.a((C0699r0) objArr6[i41])) {
                                                            wVar6.k(i41);
                                                        }
                                                    } else {
                                                        jArr3 = jArr14;
                                                        j10 = j20;
                                                    }
                                                    i40++;
                                                    jArr14 = jArr3;
                                                    j20 = j10 >> 8;
                                                }
                                                jArr2 = jArr14;
                                                if (i39 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr14;
                                            }
                                            if (i38 == length7) {
                                                break;
                                            }
                                            i38++;
                                            objArr5 = objArr6;
                                            jArr15 = jArr16;
                                            jArr14 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr14;
                                        j9 = j19;
                                    }
                                    zA = wVar6.b();
                                } else {
                                    jArr2 = jArr14;
                                    j9 = j19;
                                    kotlin.jvm.internal.h.e(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                    zA = wVar3.a((C0699r0) obj7);
                                }
                                if (zA) {
                                    tVar2.h(i37);
                                }
                            } else {
                                jArr2 = jArr14;
                                j9 = j19;
                            }
                            i36++;
                            j19 = j9 >> 8;
                            jArr14 = jArr2;
                        }
                        jArr = jArr14;
                        if (i35 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr14;
                    }
                    if (i34 == length6) {
                        break;
                    }
                    i34++;
                    jArr14 = jArr;
                }
            }
            h();
            wVar3.e();
        }
    }

    public final void d() {
        synchronized (this.f10845d) {
            try {
                e(this.k);
                n();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f10846e.f8089a.b()) {
                            androidx.collection.v vVar = this.f10846e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!vVar.f8089a.b()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = vVar.iterator();
                                    while (((androidx.collection.u) it).f8088b.hasNext()) {
                                        InterfaceC0710u0 interfaceC0710u0 = (InterfaceC0710u0) ((androidx.collection.u) it).f8088b.next();
                                        ((androidx.collection.u) it).remove();
                                        interfaceC0710u0.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e10) {
                        a();
                        throw e10;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:128:0x0120 A[EDGE_INSN: B:128:0x0120->B:62:0x0120 BREAK  A[LOOP:3: B:114:0x00d5->B:60:0x0115], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0115 A[Catch: all -> 0x0105, LOOP:3: B:114:0x00d5->B:60:0x0115, LOOP_END, TryCatch #4 {all -> 0x0105, blocks: (B:45:0x00d5, B:47:0x00e3, B:49:0x00ed, B:51:0x00f3, B:53:0x0101, B:56:0x0108, B:62:0x0120, B:70:0x0144, B:73:0x0157, B:60:0x0115, B:65:0x012a, B:79:0x0177, B:81:0x0185), top: B:114:0x00d5 }] */
    public final void e(C0665a c0665a) throws Throwable {
        r rVar;
        long[] jArr;
        int i3;
        r rVar2;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i10;
        boolean zB;
        androidx.compose.ui.node.o0 o0Var = this.f10844b;
        C0665a c0665a2 = this.f10851l;
        r rVar3 = new r(this.f10846e);
        try {
            if (c0665a.f10698a.f()) {
                if (c0665a2.f10698a.f()) {
                    rVar3.a();
                    return;
                }
                return;
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    B0 b0E = this.f10847f.e();
                    int i11 = 0;
                    try {
                        c0665a.f10698a.d(o0Var, b0E, rVar3);
                        b0E.e(true);
                        o0Var.h();
                        Trace.endSection();
                        rVar3.b();
                        ArrayList arrayList = rVar3.f10832d;
                        if (!arrayList.isEmpty()) {
                            Trace.beginSection("Compose:sideeffects");
                            try {
                                int size = arrayList.size();
                                for (int i12 = 0; i12 < size; i12++) {
                                    ((p051dc.a) arrayList.get(i12)).invoke();
                                }
                                arrayList.clear();
                                Trace.endSection();
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        }
                        if (this.f10854o) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.f10854o = false;
                                androidx.collection.t tVar = (androidx.collection.t) this.f10848g.f234b;
                                long[] jArr3 = tVar.f8093a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i13 = 0;
                                    while (true) {
                                        long j3 = jArr3[i13];
                                        char c10 = 7;
                                        long j9 = -9187201950435737472L;
                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i14 = 8;
                                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                                            int i16 = i11;
                                            while (i16 < i15) {
                                                if ((j3 & 255) < 128) {
                                                    c = c10;
                                                    int i17 = (i13 << 3) + i16;
                                                    j2 = j9;
                                                    Object obj = tVar.f8094b[i17];
                                                    Object obj2 = tVar.c[i17];
                                                    if (obj2 instanceof androidx.collection.w) {
                                                        androidx.collection.w wVar = (androidx.collection.w) obj2;
                                                        Object[] objArr = wVar.f8028b;
                                                        long[] jArr4 = wVar.f8027a;
                                                        int i18 = i14;
                                                        int length2 = jArr4.length - 2;
                                                        i3 = i16;
                                                        rVar2 = rVar3;
                                                        jArr2 = jArr3;
                                                        if (length2 >= 0) {
                                                            int i19 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j10 = jArr4[i19];
                                                                    j = j3;
                                                                    if ((((~j10) << c) & j10 & j2) != j2) {
                                                                        int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                                                        for (int i21 = 0; i21 < i20; i21++) {
                                                                            if ((j10 & 255) < 128) {
                                                                                int i22 = (i19 << 3) + i21;
                                                                                if (!((C0699r0) objArr[i22]).b()) {
                                                                                    wVar.k(i22);
                                                                                }
                                                                            }
                                                                            j10 >>= i18;
                                                                        }
                                                                        if (i20 != i18) {
                                                                            break;
                                                                        }
                                                                        if (i19 != length2) {
                                                                            break;
                                                                        }
                                                                        i19++;
                                                                        i18 = 8;
                                                                        j3 = j;
                                                                    } else if (i19 != length2) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i19++;
                                                                        i18 = 8;
                                                                        j3 = j;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j = j3;
                                                        }
                                                        zB = wVar.b();
                                                    } else {
                                                        i3 = i16;
                                                        rVar2 = rVar3;
                                                        jArr2 = jArr3;
                                                        j = j3;
                                                        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                                        zB = !((C0699r0) obj2).b();
                                                    }
                                                    if (zB) {
                                                        tVar.h(i17);
                                                    }
                                                    i10 = 8;
                                                } else {
                                                    i3 = i16;
                                                    rVar2 = rVar3;
                                                    jArr2 = jArr3;
                                                    j = j3;
                                                    c = c10;
                                                    j2 = j9;
                                                    i10 = i14;
                                                }
                                                j3 = j >> i10;
                                                i16 = i3 + 1;
                                                i14 = i10;
                                                c10 = c;
                                                j9 = j2;
                                                rVar3 = rVar2;
                                                jArr3 = jArr2;
                                            }
                                            rVar = rVar3;
                                            jArr = jArr3;
                                            if (i15 != i14) {
                                                break;
                                            }
                                        } else {
                                            rVar = rVar3;
                                            jArr = jArr3;
                                        }
                                        if (i13 == length) {
                                            break;
                                        }
                                        i13++;
                                        rVar3 = rVar;
                                        jArr3 = jArr;
                                        i11 = 0;
                                    }
                                } else {
                                    rVar = rVar3;
                                }
                                h();
                                Trace.endSection();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            rVar = rVar3;
                        }
                        if (c0665a2.f10698a.f()) {
                            rVar.a();
                        }
                    } catch (Throwable th4) {
                        try {
                            b0E.e(false);
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                if (c0665a2.f10698a.f()) {
                    rVar3.a();
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            if (c0665a2.f10698a.f()) {
                rVar3.a();
            }
            throw th;
        }
    }

    public final void f() {
        synchronized (this.f10845d) {
            try {
                if (this.f10851l.f10698a.g()) {
                    e(this.f10851l);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f10846e.f8089a.b()) {
                            androidx.collection.v vVar = this.f10846e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!vVar.f8089a.b()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = vVar.iterator();
                                    while (true) {
                                        androidx.collection.u uVar = (androidx.collection.u) it;
                                        if (!uVar.hasNext()) {
                                            break;
                                        }
                                        InterfaceC0710u0 interfaceC0710u0 = (InterfaceC0710u0) uVar.next();
                                        uVar.remove();
                                        interfaceC0710u0.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e10) {
                        a();
                        throw e10;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void g() {
        synchronized (this.f10845d) {
            try {
                this.f10856q.f10816u = null;
                if (!this.f10846e.f8089a.b()) {
                    androidx.collection.v vVar = this.f10846e;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!vVar.f8089a.b()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = vVar.iterator();
                            while (true) {
                                androidx.collection.u uVar = (androidx.collection.u) it;
                                if (!uVar.hasNext()) {
                                    break;
                                }
                                InterfaceC0710u0 interfaceC0710u0 = (InterfaceC0710u0) uVar.next();
                                uVar.remove();
                                interfaceC0710u0.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.f10846e.f8089a.b()) {
                            androidx.collection.v vVar2 = this.f10846e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!vVar2.f8089a.b()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = vVar2.iterator();
                                    while (true) {
                                        androidx.collection.u uVar2 = (androidx.collection.u) it2;
                                        if (!uVar2.hasNext()) {
                                            break;
                                        }
                                        InterfaceC0710u0 interfaceC0710u1 = (InterfaceC0710u0) uVar2.next();
                                        uVar2.remove();
                                        interfaceC0710u1.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e10) {
                        a();
                        throw e10;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a9 A[LOOP:2: B:16:0x005e->B:30:0x00a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x00b8 A[EDGE_INSN: B:83:0x00b8->B:32:0x00b8 BREAK  A[LOOP:2: B:16:0x005e->B:30:0x00a9], SYNTHETIC] */
    public final void h() {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i3;
        long j9;
        char c10;
        long j10;
        long j11;
        int i10;
        boolean zB;
        int i11;
        long j12;
        androidx.collection.t tVar = (androidx.collection.t) this.j.f234b;
        long[] jArr3 = tVar.f8093a;
        int length = jArr3.length - 2;
        char c11 = 7;
        long j13 = -9187201950435737472L;
        int i12 = 8;
        if (length >= 0) {
            int i13 = 0;
            long j14 = 128;
            while (true) {
                long j15 = jArr3[i13];
                j2 = 255;
                if ((((~j15) << c11) & j15 & j13) != j13) {
                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j15 & 255) < j14) {
                            c10 = c11;
                            int i16 = (i13 << 3) + i15;
                            j10 = j13;
                            Object obj = tVar.f8094b[i16];
                            Object obj2 = tVar.c[i16];
                            boolean z10 = obj2 instanceof androidx.collection.w;
                            C0165e c0165e = this.f10848g;
                            if (z10) {
                                androidx.collection.w wVar = (androidx.collection.w) obj2;
                                Object[] objArr = wVar.f8028b;
                                long[] jArr4 = wVar.f8027a;
                                j11 = j14;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j9 = j15;
                                    int i17 = i12;
                                    int i18 = 0;
                                    while (true) {
                                        long j16 = jArr4[i18];
                                        jArr2 = jArr3;
                                        i3 = length;
                                        if ((((~j16) << c10) & j16 & j10) == j10) {
                                            if (i18 != length2) {
                                                break;
                                                break;
                                            }
                                            i18++;
                                            jArr3 = jArr2;
                                            length = i3;
                                            i17 = 8;
                                        } else {
                                            int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                            int i20 = 0;
                                            while (i20 < i19) {
                                                if ((j16 & 255) < j11) {
                                                    i11 = i20;
                                                    int i21 = (i18 << 3) + i11;
                                                    j12 = j16;
                                                    if (!((androidx.collection.t) c0165e.f234b).a((D) objArr[i21])) {
                                                        wVar.k(i21);
                                                    }
                                                } else {
                                                    i11 = i20;
                                                    j12 = j16;
                                                }
                                                j16 = j12 >> i17;
                                                i20 = i11 + 1;
                                            }
                                            if (i19 != i17) {
                                                break;
                                            }
                                            if (i18 != length2) {
                                                break;
                                            }
                                            i18++;
                                            jArr3 = jArr2;
                                            length = i3;
                                            i17 = 8;
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i3 = length;
                                    j9 = j15;
                                }
                                zB = wVar.b();
                            } else {
                                jArr2 = jArr3;
                                i3 = length;
                                j9 = j15;
                                j11 = j14;
                                kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                zB = !((androidx.collection.t) c0165e.f234b).a((D) obj2);
                            }
                            if (zB) {
                                tVar.h(i16);
                            }
                            i10 = 8;
                        } else {
                            jArr2 = jArr3;
                            i3 = length;
                            j9 = j15;
                            c10 = c11;
                            j10 = j13;
                            j11 = j14;
                            i10 = i12;
                        }
                        j15 = j9 >> i10;
                        i15++;
                        i12 = i10;
                        c11 = c10;
                        j13 = j10;
                        j14 = j11;
                        jArr3 = jArr2;
                        length = i3;
                    }
                    jArr = jArr3;
                    int i22 = length;
                    c = c11;
                    j = j13;
                    j3 = j14;
                    if (i14 != i12) {
                        break;
                    } else {
                        length = i22;
                    }
                } else {
                    jArr = jArr3;
                    c = c11;
                    j = j13;
                    j3 = j14;
                }
                if (i13 == length) {
                    break;
                }
                i13++;
                c11 = c;
                j13 = j;
                j14 = j3;
                jArr3 = jArr;
                i12 = 8;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 255;
            j3 = 128;
        }
        androidx.collection.w wVar2 = this.f10850i;
        if (!wVar2.c()) {
            return;
        }
        Object[] objArr2 = wVar2.f8028b;
        long[] jArr5 = wVar2.f8027a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i23 = 0;
        while (true) {
            long j17 = jArr5[i23];
            if ((((~j17) << c) & j17 & j) != j) {
                int i24 = 8 - ((~(i23 - length3)) >>> 31);
                for (int i25 = 0; i25 < i24; i25++) {
                    if ((j17 & j2) < j3) {
                        int i26 = (i23 << 3) + i25;
                        if (!(((C0699r0) objArr2[i26]).f10842g != null)) {
                            wVar2.k(i26);
                        }
                    }
                    j17 >>= 8;
                }
                if (i24 != 8) {
                    return;
                }
            }
            if (i23 == length3) {
                return;
            } else {
                i23++;
            }
        }
    }

    public final void i(androidx.compose.runtime.internal.a aVar) throws Exception {
        try {
            synchronized (this.f10845d) {
                m();
                C0165e c0165e = this.f10853n;
                this.f10853n = new C0165e(20);
                try {
                    this.f10855p.getClass();
                    this.f10843a.getClass();
                    C0691n c0691n = this.f10856q;
                    if (!c0691n.f10802e.f10698a.f()) {
                        C0663c.u("Expected applyChanges() to have been called");
                        throw null;
                    }
                    c0691n.o(c0165e, aVar);
                } catch (Exception e10) {
                    this.f10853n = c0165e;
                    throw e10;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.f10846e.f8089a.b()) {
                    androidx.collection.v vVar = this.f10846e;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!vVar.f8089a.b()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = vVar.iterator();
                            while (((androidx.collection.u) it).f8088b.hasNext()) {
                                InterfaceC0710u0 interfaceC0710u0 = (InterfaceC0710u0) ((androidx.collection.u) it).f8088b.next();
                                ((androidx.collection.u) it).remove();
                                interfaceC0710u0.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e11) {
                a();
                throw e11;
            }
        }
    }

    public final void j(androidx.compose.runtime.internal.a aVar) {
        if (this.f10857r) {
            C0663c.U("The composition is disposed");
            throw null;
        }
        this.f10858s = aVar;
        this.f10843a.a(this, aVar);
    }

    public final void k() {
        synchronized (this.f10845d) {
            try {
                boolean z10 = this.f10847f.f11006b > 0;
                if (z10 || !this.f10846e.f8089a.b()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        r rVar = new r(this.f10846e);
                        if (z10) {
                            B0 b0E = this.f10847f.e();
                            try {
                                C0663c.x(b0E, rVar);
                                b0E.e(true);
                                this.f10844b.h();
                                rVar.b();
                            } catch (Throwable th) {
                                b0E.e(false);
                                throw th;
                            }
                        }
                        rVar.a();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                ((androidx.collection.t) this.f10848g.f234b).c();
                ((androidx.collection.t) this.j.f234b).c();
                ((androidx.collection.t) this.f10853n.f234b).c();
                this.k.f10698a.c();
                this.f10851l.f10698a.c();
                C0691n c0691n = this.f10856q;
                c0691n.f10786D.f10663b.clear();
                c0691n.f10813r.clear();
                c0691n.f10802e.f10698a.c();
                c0691n.f10816u = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void l() {
        synchronized (this.f10845d) {
            try {
                C0691n c0691n = this.f10856q;
                if (c0691n.f10787E) {
                    C0663c.U("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!this.f10857r) {
                    this.f10857r = true;
                    this.f10858s = AbstractC0677g.f10753b;
                    C0665a c0665a = c0691n.f10793K;
                    if (c0665a != null) {
                        e(c0665a);
                    }
                    boolean z10 = this.f10847f.f11006b > 0;
                    if (z10 || !this.f10846e.f8089a.b()) {
                        r rVar = new r(this.f10846e);
                        if (z10) {
                            B0 b0E = this.f10847f.e();
                            try {
                                C0663c.O(b0E, rVar);
                                b0E.e(true);
                                this.f10844b.g();
                                this.f10844b.h();
                                rVar.b();
                            } catch (Throwable th) {
                                b0E.e(false);
                                throw th;
                            }
                        }
                        rVar.a();
                    }
                    C0691n c0691n2 = this.f10856q;
                    c0691n2.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        c0691n2.f10800b.o(c0691n2);
                        c0691n2.f10786D.f10663b.clear();
                        c0691n2.f10813r.clear();
                        c0691n2.f10802e.f10698a.c();
                        c0691n2.f10816u = null;
                        c0691n2.f10799a.g();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f10843a.p(this);
    }

    public final void m() {
        Object obj = C0663c.f10682g;
        AtomicReference atomicReference = this.c;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                C0663c.v("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                C0663c.v("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.c;
        Object andSet = atomicReference.getAndSet(null);
        if (kotlin.jvm.internal.h.b(andSet, C0663c.f10682g)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            C0663c.v("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        C0663c.v("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    public final void o(ArrayList arrayList) throws Exception {
        androidx.collection.v vVar = this.f10846e;
        if (arrayList.size() > 0) {
            ((X) ((Pair) arrayList.get(0)).getFirst()).getClass();
            throw null;
        }
        C0663c.P(true);
        try {
            C0691n c0691n = this.f10856q;
            c0691n.getClass();
            try {
                c0691n.B(arrayList);
                c0691n.i();
            } catch (Throwable th) {
                c0691n.a();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                if (!vVar.f8089a.b()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!vVar.f8089a.b()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = vVar.iterator();
                            while (true) {
                                androidx.collection.u uVar = (androidx.collection.u) it;
                                if (!uVar.hasNext()) {
                                    break;
                                }
                                InterfaceC0710u0 interfaceC0710u0 = (InterfaceC0710u0) uVar.next();
                                uVar.remove();
                                interfaceC0710u0.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e10) {
                a();
                throw e10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e8 A[Catch: all -> 0x0069, LOOP:0: B:53:0x00b1->B:65:0x00e8, LOOP_END, TryCatch #0 {, blocks: (B:28:0x0052, B:30:0x0059, B:35:0x0064, B:40:0x006c, B:42:0x0078, B:43:0x0085, B:45:0x0089, B:46:0x0095, B:48:0x00a1, B:50:0x00a5, B:53:0x00b1, B:55:0x00c1, B:57:0x00cd, B:59:0x00d6, B:62:0x00e0, B:65:0x00e8, B:66:0x00eb, B:69:0x00f0), top: B:82:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f0 A[Catch: all -> 0x0069, EDGE_INSN: B:69:0x00f0->B:70:0x00f5 BREAK  A[LOOP:0: B:53:0x00b1->B:65:0x00e8], TRY_LEAVE, TryCatch #0 {, blocks: (B:28:0x0052, B:30:0x0059, B:35:0x0064, B:40:0x006c, B:42:0x0078, B:43:0x0085, B:45:0x0089, B:46:0x0095, B:48:0x00a1, B:50:0x00a5, B:53:0x00b1, B:55:0x00c1, B:57:0x00cd, B:59:0x00d6, B:62:0x00e0, B:65:0x00e8, B:66:0x00eb, B:69:0x00f0), top: B:82:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f0 A[SYNTHETIC] */
    public final InvalidationResult p(C0699r0 c0699r0, Object obj) {
        int iQ;
        int i3 = c0699r0.f10837a;
        if ((i3 & 2) != 0) {
            c0699r0.f10837a = i3 | 4;
        }
        C0661b c0661b = c0699r0.c;
        if (c0661b == null || !c0661b.a()) {
            return InvalidationResult.IGNORED;
        }
        z0 z0Var = this.f10847f;
        z0Var.getClass();
        if (!(c0661b.a() && (iQ = C0663c.Q(z0Var.f11011h, c0661b.f10676a, z0Var.f11006b)) >= 0 && kotlin.jvm.internal.h.b(z0Var.f11011h.get(iQ), c0661b))) {
            synchronized (this.f10845d) {
            }
            return InvalidationResult.IGNORED;
        }
        if (c0699r0.f10839d == null) {
            return InvalidationResult.IGNORED;
        }
        synchronized (this.f10845d) {
            C0691n c0691n = this.f10856q;
            if (c0691n.f10787E && c0691n.Z(c0699r0, obj)) {
                return InvalidationResult.IMMINENT;
            }
            this.f10855p.getClass();
            this.f10843a.getClass();
            if (obj == null) {
                ((androidx.collection.t) this.f10853n.f234b).j(c0699r0, T.f10670e);
            } else if (obj instanceof D) {
                Object objB = ((androidx.collection.t) this.f10853n.f234b).b(c0699r0);
                if (objB == null) {
                    this.f10853n.I(c0699r0, obj);
                    break;
                }
                if (objB instanceof androidx.collection.w) {
                    androidx.collection.w wVar = (androidx.collection.w) objB;
                    Object[] objArr = wVar.f8028b;
                    long[] jArr = wVar.f8027a;
                    int length = jArr.length - 2;
                    if (length < 0) {
                        this.f10853n.I(c0699r0, obj);
                        break;
                    }
                    int i10 = 0;
                    loop0: while (true) {
                        long j = jArr[i10];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j) < 128 && objArr[(i10 << 3) + i12] == T.f10670e) {
                                    break loop0;
                                }
                                j >>= 8;
                            }
                            if (i11 == 8) {
                                if (i10 == length) {
                                    i10++;
                                }
                            }
                            this.f10853n.I(c0699r0, obj);
                            break;
                        }
                        if (i10 == length) {
                            this.f10853n.I(c0699r0, obj);
                            break;
                        }
                        i10++;
                    }
                } else {
                    if (objB != T.f10670e) {
                        this.f10853n.I(c0699r0, obj);
                        break;
                    }
                }
            } else {
                ((androidx.collection.t) this.f10853n.f234b).j(c0699r0, T.f10670e);
            }
            this.f10843a.j(this);
            return this.f10856q.f10787E ? InvalidationResult.DEFERRED : InvalidationResult.SCHEDULED;
        }
    }

    public final void q() {
        C0700s c0700s;
        synchronized (this.f10845d) {
            try {
                for (Object obj : this.f10847f.c) {
                    C0699r0 c0699r0 = obj instanceof C0699r0 ? (C0699r0) obj : null;
                    if (c0699r0 != null && (c0700s = c0699r0.f10838b) != null) {
                        c0700s.p(c0699r0, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(Object obj) {
        Object objB = ((androidx.collection.t) this.f10848g.f234b).b(obj);
        if (objB == null) {
            return;
        }
        boolean z10 = objB instanceof androidx.collection.w;
        C0165e c0165e = this.f10852m;
        if (!z10) {
            C0699r0 c0699r0 = (C0699r0) objB;
            if (c0699r0.c(obj) == InvalidationResult.IMMINENT) {
                c0165e.I(obj, c0699r0);
                return;
            }
            return;
        }
        androidx.collection.w wVar = (androidx.collection.w) objB;
        Object[] objArr = wVar.f8028b;
        long[] jArr = wVar.f8027a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i3 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j) < 128) {
                        C0699r0 c0699r1 = (C0699r0) objArr[(i3 << 3) + i11];
                        if (c0699r1.c(obj) == InvalidationResult.IMMINENT) {
                            c0165e.I(obj, c0699r1);
                        }
                    }
                    j >>= 8;
                }
                if (i10 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[LOOP:0: B:7:0x001c->B:21:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[SYNTHETIC] */
    public final boolean s(Set set) {
        boolean z10 = set instanceof androidx.compose.runtime.collection.e;
        C0165e c0165e = this.j;
        C0165e c0165e2 = this.f10848g;
        if (z10) {
            androidx.collection.B b10 = ((androidx.compose.runtime.collection.e) set).f10721a;
            Object[] objArr = b10.f8028b;
            long[] jArr = b10.f8027a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i10 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i11 = 0; i11 < i10; i11++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i3 << 3) + i11];
                                if (((androidx.collection.t) c0165e2.f234b).a(obj) || ((androidx.collection.t) c0165e.f234b).a(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i10 == 8) {
                            if (i3 != length) {
                                i3++;
                            }
                        }
                    } else if (i3 != length) {
                        i3++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (((androidx.collection.t) c0165e2.f234b).a(obj2) || ((androidx.collection.t) c0165e.f234b).a(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean t() {
        boolean zE;
        synchronized (this.f10845d) {
            try {
                m();
                try {
                    C0165e c0165e = this.f10853n;
                    this.f10853n = new C0165e(20);
                    try {
                        this.f10855p.getClass();
                        this.f10843a.getClass();
                        zE = this.f10856q.E(c0165e);
                        if (!zE) {
                            n();
                        }
                    } catch (Exception e10) {
                        this.f10853n = c0165e;
                        throw e10;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.f10846e.f8089a.b()) {
                            androidx.collection.v vVar = this.f10846e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!vVar.f8089a.b()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = vVar.iterator();
                                    while (((androidx.collection.u) it).f8088b.hasNext()) {
                                        InterfaceC0710u0 interfaceC0710u0 = (InterfaceC0710u0) ((androidx.collection.u) it).f8088b.next();
                                        ((androidx.collection.u) it).remove();
                                        interfaceC0710u0.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e11) {
                        a();
                        throw e11;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return zE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(androidx.compose.runtime.collection.e eVar) {
        Object obj;
        boolean z10;
        Object obj2;
        do {
            obj = this.c.get();
            z10 = true;
            if (obj == null ? true : obj.equals(C0663c.f10682g)) {
                obj2 = eVar;
            } else if (obj instanceof Set) {
                obj2 = new Set[]{obj, eVar};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.c).toString());
                }
                Set[] setArr = (Set[]) obj;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = eVar;
                obj2 = objArrCopyOf;
            }
            AtomicReference atomicReference = this.c;
            while (!atomicReference.compareAndSet(obj, obj2)) {
                if (atomicReference.get() != obj) {
                    z10 = false;
                    break;
                }
            }
        } while (!z10);
        if (obj == null) {
            synchronized (this.f10845d) {
                n();
            }
        }
    }

    public final void v(Object obj) {
        C0699r0 c0699r0X;
        boolean z10;
        boolean z11;
        int i3;
        C0691n c0691n = this.f10856q;
        if (c0691n.f10819z <= 0 && (c0699r0X = c0691n.x()) != null) {
            boolean z12 = true;
            int i10 = c0699r0X.f10837a | 1;
            c0699r0X.f10837a = i10;
            if ((i10 & 32) == 0) {
                androidx.collection.r rVar = c0699r0X.f10841f;
                if (rVar == null) {
                    rVar = new androidx.collection.r();
                    c0699r0X.f10841f = rVar;
                }
                int i11 = c0699r0X.f10840e;
                int iB = rVar.b(obj);
                if (iB < 0) {
                    iB = ~iB;
                    i3 = -1;
                } else {
                    i3 = rVar.c[iB];
                }
                rVar.f8082b[iB] = obj;
                rVar.c[iB] = i11;
                if (i3 == c0699r0X.f10840e) {
                    return;
                }
            }
            if (obj instanceof androidx.compose.runtime.snapshots.z) {
                ((androidx.compose.runtime.snapshots.z) obj).j(1);
            }
            this.f10848g.I(obj, c0699r0X);
            if (obj instanceof D) {
                D d10 = (D) obj;
                C cL = d10.l();
                C0165e c0165e = this.j;
                c0165e.Q(obj);
                androidx.collection.r rVar2 = cL.f10626e;
                Object[] objArr = rVar2.f8082b;
                long[] jArr = rVar2.f8081a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j = jArr[i12];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8;
                            int i14 = 8 - ((~(i12 - length)) >>> 31);
                            int i15 = 0;
                            while (i15 < i14) {
                                if ((j & 255) < 128) {
                                    androidx.compose.runtime.snapshots.y yVar = (androidx.compose.runtime.snapshots.y) objArr[(i12 << 3) + i15];
                                    if (yVar instanceof androidx.compose.runtime.snapshots.z) {
                                        z11 = true;
                                        ((androidx.compose.runtime.snapshots.z) yVar).j(1);
                                    } else {
                                        z11 = true;
                                    }
                                    c0165e.I(yVar, obj);
                                } else {
                                    z11 = z12;
                                }
                                j >>= i13;
                                i15++;
                                z12 = z11;
                                i13 = i13;
                            }
                            z10 = z12;
                            if (i14 != i13) {
                                break;
                            }
                        } else {
                            z10 = z12;
                        }
                        if (i12 == length) {
                            break;
                        }
                        i12++;
                        z12 = z10;
                    }
                }
                Object obj2 = cL.f10627f;
                androidx.collection.t tVar = c0699r0X.f10842g;
                if (tVar == null) {
                    tVar = new androidx.collection.t();
                    c0699r0X.f10842g = tVar;
                }
                tVar.j(d10, obj2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[EDGE_INSN: B:31:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    public final void w(Object obj) {
        synchronized (this.f10845d) {
            try {
                r(obj);
                Object objB = ((androidx.collection.t) this.j.f234b).b(obj);
                if (objB != null) {
                    if (objB instanceof androidx.collection.w) {
                        androidx.collection.w wVar = (androidx.collection.w) objB;
                        Object[] objArr = wVar.f8028b;
                        long[] jArr = wVar.f8027a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i3 = 0;
                            while (true) {
                                long j = jArr[i3];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i3 != length) {
                                        break;
                                        break;
                                    }
                                    i3++;
                                } else {
                                    int i10 = 8 - ((~(i3 - length)) >>> 31);
                                    for (int i11 = 0; i11 < i10; i11++) {
                                        if ((255 & j) < 128) {
                                            r((D) objArr[(i3 << 3) + i11]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i10 != 8) {
                                        break;
                                    } else if (i3 != length) {
                                        break;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    } else {
                        r((D) objB);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
