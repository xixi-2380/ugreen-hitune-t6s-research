package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C extends androidx.compose.runtime.snapshots.A {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f10624h = new Object();
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.collection.r f10626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f10627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10628g;

    public C() {
        androidx.collection.r rVar = androidx.collection.x.f8092a;
        kotlin.jvm.internal.h.e(rVar, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f10626e = rVar;
        this.f10627f = f10624h;
    }

    @Override // androidx.compose.runtime.snapshots.A
    public final void a(androidx.compose.runtime.snapshots.A a2) {
        kotlin.jvm.internal.h.e(a2, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        C c = (C) a2;
        this.f10626e = c.f10626e;
        this.f10627f = c.f10627f;
        this.f10628g = c.f10628g;
    }

    @Override // androidx.compose.runtime.snapshots.A
    public final androidx.compose.runtime.snapshots.A b() {
        return new C();
    }

    public final boolean c(D d10, androidx.compose.runtime.snapshots.g gVar) {
        boolean z10;
        boolean z11;
        Object obj = androidx.compose.runtime.snapshots.l.c;
        synchronized (obj) {
            z10 = true;
            z11 = (this.c == gVar.d() && this.f10625d == gVar.h()) ? false : true;
        }
        if (this.f10627f == f10624h || (z11 && this.f10628g != d(d10, gVar))) {
            z10 = false;
        }
        if (!z10 || !z11) {
            return z10;
        }
        synchronized (obj) {
            this.c = gVar.d();
            this.f10625d = gVar.h();
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    public final int d(D d10, androidx.compose.runtime.snapshots.g gVar) throws Throwable {
        androidx.collection.r rVar;
        int i3;
        int i10;
        Object[] objArr;
        int i11;
        int i12;
        int iIdentityHashCode;
        int i13;
        Object[] objArr2;
        int i14;
        int i15;
        int i16;
        androidx.compose.runtime.snapshots.A aJ;
        synchronized (androidx.compose.runtime.snapshots.l.c) {
            rVar = this.f10626e;
        }
        int i17 = 7;
        if (rVar.f8084e == 0) {
            return 7;
        }
        androidx.compose.runtime.collection.d dVarY = C0663c.y();
        int i18 = dVarY.c;
        int i19 = 1;
        if (i18 > 0) {
            Object[] objArr3 = dVarY.f10719a;
            int i20 = 0;
            do {
                ((C0689m) objArr3[i20]).b();
                i20++;
            } while (i20 < i18);
        }
        try {
            Object[] objArr4 = rVar.f8082b;
            int[] iArr = rVar.c;
            long[] jArr = rVar.f8081a;
            int length = jArr.length - 2;
            if (length >= 0) {
                iIdentityHashCode = 7;
                int i21 = 0;
                while (true) {
                    long j = jArr[i21];
                    if ((((~j) << i17) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i22 = 8;
                        int i23 = 8 - ((~(i21 - length)) >>> 31);
                        int i24 = 0;
                        while (i24 < i23) {
                            if ((j & 255) < 128) {
                                int i25 = (i21 << 3) + i24;
                                i16 = i22;
                                androidx.compose.runtime.snapshots.y yVar = (androidx.compose.runtime.snapshots.y) objArr4[i25];
                                if (iArr[i25] == i19) {
                                    if (yVar instanceof D) {
                                        D d11 = (D) yVar;
                                        try {
                                            i3 = 0;
                                            try {
                                                aJ = d11.k((C) androidx.compose.runtime.snapshots.l.j(d11.f10630d, gVar), gVar, false, d11.f10629b);
                                            } catch (Throwable th) {
                                                th = th;
                                                i10 = dVarY.c;
                                                if (i10 > 0) {
                                                    objArr = dVarY.f10719a;
                                                    i11 = i3;
                                                    do {
                                                        ((C0689m) objArr[i11]).a();
                                                        i11++;
                                                    } while (i11 < i10);
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i3 = 0;
                                            i10 = dVarY.c;
                                            if (i10 > 0) {
                                                objArr = dVarY.f10719a;
                                                i11 = i3;
                                                do {
                                                    ((C0689m) objArr[i11]).a();
                                                    i11++;
                                                } while (i11 < i10);
                                            }
                                            throw th;
                                        }
                                    } else {
                                        aJ = androidx.compose.runtime.snapshots.l.j(yVar.f(), gVar);
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(aJ)) * 31) + aJ.f10894a;
                                }
                                j >>= i16;
                                i24++;
                                i19 = i19;
                                i22 = i16;
                            } else {
                                i16 = i22;
                            }
                            j >>= i16;
                            i24++;
                            i19 = i19;
                            i22 = i16;
                        }
                        i15 = i19;
                        i12 = 0;
                        if (i23 != i22) {
                            break;
                        }
                    } else {
                        i15 = i19;
                        i12 = 0;
                    }
                    if (i21 != length) {
                        i21++;
                        i17 = i17;
                        i19 = i15;
                    } else {
                        i17 = iIdentityHashCode;
                    }
                }
                i13 = dVarY.c;
                if (i13 > 0) {
                    objArr2 = dVarY.f10719a;
                    i14 = i12;
                    do {
                        ((C0689m) objArr2[i14]).a();
                        i14++;
                    } while (i14 < i13);
                }
                return iIdentityHashCode;
            }
            i12 = 0;
            iIdentityHashCode = i17;
            i13 = dVarY.c;
            if (i13 > 0) {
                objArr2 = dVarY.f10719a;
                i14 = i12;
                do {
                    ((C0689m) objArr2[i14]).a();
                    i14++;
                } while (i14 < i13);
            }
            return iIdentityHashCode;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
