package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D extends androidx.compose.runtime.snapshots.z implements Q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f10629b;
    public final L0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C f10630d = new C();

    public D(L0 l3, p051dc.a aVar) {
        this.f10629b = aVar;
        this.c = l3;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final void b(androidx.compose.runtime.snapshots.A a2) {
        this.f10630d = (C) a2;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final androidx.compose.runtime.snapshots.A f() {
        return this.f10630d;
    }

    @Override // androidx.compose.runtime.Q0
    public final Object getValue() {
        Function1 function1F = androidx.compose.runtime.snapshots.l.k().f();
        if (function1F != null) {
            function1F.invoke(this);
        }
        androidx.compose.runtime.snapshots.g gVarK = androidx.compose.runtime.snapshots.l.k();
        return k((C) androidx.compose.runtime.snapshots.l.j(this.f10630d, gVarK), gVarK, true, this.f10629b).f10627f;
    }

    public final C k(C c, androidx.compose.runtime.snapshots.g gVar, boolean z10, p051dc.a aVar) throws Throwable {
        L0 l3;
        boolean z11;
        boolean z12;
        int i3;
        C c10 = c;
        boolean z13 = true;
        if (!c10.c(this, gVar)) {
            final androidx.collection.r rVar = new androidx.collection.r();
            com.ugreen.unisdk.h6magic.jl.operate.c cVar = M0.f10648a;
            final androidx.compose.runtime.internal.d dVar = (androidx.compose.runtime.internal.d) cVar.get();
            if (dVar == null) {
                dVar = new androidx.compose.runtime.internal.d();
                cVar.w(dVar);
            }
            final int i10 = dVar.f10761a;
            androidx.compose.runtime.collection.d dVarY = C0663c.y();
            int i11 = dVarY.c;
            if (i11 > 0) {
                Object[] objArr = dVarY.f10719a;
                int i12 = 0;
                do {
                    ((C0689m) objArr[i12]).b();
                    i12++;
                } while (i12 < i11);
            }
            try {
                dVar.f10761a = i10 + 1;
                Object objC = androidx.compose.runtime.snapshots.q.c(aVar, new Function1() { // from class: androidx.compose.runtime.DerivedSnapshotState$currentRecord$result$1$1$result$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m277invoke(obj);
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m277invoke(Object obj) {
                        if (obj == this.this$0) {
                            throw new IllegalStateException("A derived state calculation cannot read itself");
                        }
                        if (obj instanceof androidx.compose.runtime.snapshots.y) {
                            int i13 = dVar.f10761a;
                            androidx.collection.r rVar2 = rVar;
                            int i14 = i13 - i10;
                            int iC = rVar2.c(obj);
                            int iMin = Math.min(i14, iC >= 0 ? rVar2.c[iC] : Integer.MAX_VALUE);
                            int iB = rVar2.b(obj);
                            if (iB < 0) {
                                iB = ~iB;
                            }
                            rVar2.f8082b[iB] = obj;
                            rVar2.c[iB] = iMin;
                        }
                    }
                });
                dVar.f10761a = i10;
                int i13 = dVarY.c;
                if (i13 > 0) {
                    Object[] objArr2 = dVarY.f10719a;
                    int i14 = 0;
                    do {
                        ((C0689m) objArr2[i14]).a();
                        i14++;
                    } while (i14 < i13);
                }
                Object obj = androidx.compose.runtime.snapshots.l.c;
                synchronized (obj) {
                    try {
                        androidx.compose.runtime.snapshots.g gVarK = androidx.compose.runtime.snapshots.l.k();
                        Object obj2 = c10.f10627f;
                        if (obj2 == C.f10624h || (l3 = this.c) == null || !l3.a(objC, obj2)) {
                            C c11 = this.f10630d;
                            synchronized (obj) {
                                androidx.compose.runtime.snapshots.A aM = androidx.compose.runtime.snapshots.l.m(c11, this);
                                aM.a(c11);
                                aM.f10894a = gVarK.d();
                                c10 = (C) aM;
                                c10.f10626e = rVar;
                                c10.f10628g = c10.d(this, gVarK);
                                c10.f10627f = objC;
                            }
                            return c10;
                        }
                        c10.f10626e = rVar;
                        c10.f10628g = c10.d(this, gVarK);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                androidx.compose.runtime.internal.d dVar2 = (androidx.compose.runtime.internal.d) M0.f10648a.get();
                if (dVar2 == null || dVar2.f10761a != 0) {
                    return c10;
                }
                androidx.compose.runtime.snapshots.l.k().m();
                synchronized (obj) {
                    androidx.compose.runtime.snapshots.g gVarK2 = androidx.compose.runtime.snapshots.l.k();
                    c10.c = gVarK2.d();
                    c10.f10625d = gVarK2.h();
                    return c10;
                }
            } catch (Throwable th2) {
                int i15 = dVarY.c;
                if (i15 > 0) {
                    Object[] objArr3 = dVarY.f10719a;
                    int i16 = 0;
                    do {
                        ((C0689m) objArr3[i16]).a();
                        i16++;
                    } while (i16 < i15);
                }
                throw th2;
            }
        }
        if (z10) {
            androidx.compose.runtime.collection.d dVarY2 = C0663c.y();
            int i17 = dVarY2.c;
            if (i17 > 0) {
                Object[] objArr4 = dVarY2.f10719a;
                int i18 = 0;
                do {
                    ((C0689m) objArr4[i18]).b();
                    i18++;
                } while (i18 < i17);
            }
            try {
                androidx.collection.r rVar2 = c10.f10626e;
                com.ugreen.unisdk.h6magic.jl.operate.c cVar2 = M0.f10648a;
                androidx.compose.runtime.internal.d dVar3 = (androidx.compose.runtime.internal.d) cVar2.get();
                if (dVar3 == null) {
                    dVar3 = new androidx.compose.runtime.internal.d();
                    cVar2.w(dVar3);
                }
                int i19 = dVar3.f10761a;
                Object[] objArr5 = rVar2.f8082b;
                int[] iArr = rVar2.c;
                long[] jArr = rVar2.f8081a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i20 = 0;
                    while (true) {
                        long j = jArr[i20];
                        long[] jArr2 = jArr;
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i21 = 8;
                            int i22 = 8 - ((~(i20 - length)) >>> 31);
                            int i23 = 0;
                            while (i23 < i22) {
                                if ((j & 255) < 128) {
                                    int i24 = (i20 << 3) + i23;
                                    z12 = z13;
                                    try {
                                        androidx.compose.runtime.snapshots.y yVar = (androidx.compose.runtime.snapshots.y) objArr5[i24];
                                        i3 = i21;
                                        dVar3.f10761a = i19 + iArr[i24];
                                        Function1 function1F = gVar.f();
                                        if (function1F != null) {
                                            function1F.invoke(yVar);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        int i25 = dVarY2.c;
                                        if (i25 > 0) {
                                            Object[] objArr6 = dVarY2.f10719a;
                                            int i26 = 0;
                                            do {
                                                ((C0689m) objArr6[i26]).a();
                                                i26++;
                                            } while (i26 < i25);
                                        }
                                        throw th;
                                    }
                                } else {
                                    z12 = z13;
                                    i3 = i21;
                                }
                                j >>= i3;
                                i23++;
                                i21 = i3;
                                z13 = z12;
                            }
                            z11 = z13;
                            if (i22 != i21) {
                                break;
                            }
                        } else {
                            z11 = z13;
                        }
                        if (i20 == length) {
                            break;
                        }
                        i20++;
                        jArr = jArr2;
                        z13 = z11;
                    }
                }
                dVar3.f10761a = i19;
                int i27 = dVarY2.c;
                if (i27 > 0) {
                    Object[] objArr7 = dVarY2.f10719a;
                    int i28 = 0;
                    do {
                        ((C0689m) objArr7[i28]).a();
                        i28++;
                    } while (i28 < i27);
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return c10;
    }

    public final C l() {
        androidx.compose.runtime.snapshots.g gVarK = androidx.compose.runtime.snapshots.l.k();
        return k((C) androidx.compose.runtime.snapshots.l.j(this.f10630d, gVarK), gVarK, false, this.f10629b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DerivedState(value=");
        C c = (C) androidx.compose.runtime.snapshots.l.i(this.f10630d);
        sb2.append(c.c(this, androidx.compose.runtime.snapshots.l.k()) ? String.valueOf(c.f10627f) : "<Not calculated>");
        sb2.append(")@");
        sb2.append(hashCode());
        return sb2.toString();
    }
}
