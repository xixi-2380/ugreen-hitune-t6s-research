package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.AtomicInt;
import androidx.compose.runtime.U0;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Function1 f10936a = new Function1() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$emptyLambda$1
        public final void invoke(k kVar) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((k) obj);
            return kotlin.m.f33901a;
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.jl.operate.c f10937b = new com.ugreen.unisdk.h6magic.jl.operate.c(13);
    public static final Object c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static k f10938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f10939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j f10940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final B5.b f10941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Object f10942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Object f10943i;
    public static final AtomicReference j;
    public static final g k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicInt f10944l;

    static {
        k kVar = k.f10932e;
        f10938d = kVar;
        f10939e = 2;
        j jVar = new j();
        jVar.c = new int[16];
        jVar.f10930d = new int[16];
        int[] iArr = new int[16];
        int i3 = 0;
        while (i3 < 16) {
            int i10 = i3 + 1;
            iArr[i3] = i10;
            i3 = i10;
        }
        jVar.f10931e = iArr;
        f10940f = jVar;
        B5.b bVar = new B5.b();
        bVar.f320b = new int[16];
        bVar.c = new U0[16];
        f10941g = bVar;
        EmptyList emptyList = EmptyList.INSTANCE;
        f10942h = emptyList;
        f10943i = emptyList;
        int i11 = f10939e;
        f10939e = i11 + 1;
        C0702a c0702a = new C0702a(i11, kVar);
        f10938d = f10938d.f(c0702a.f10926b);
        AtomicReference atomicReference = new AtomicReference(c0702a);
        j = atomicReference;
        k = (g) atomicReference.get();
        f10944l = new AtomicInt(0);
    }

    public static final void a() {
        f(new Function1() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$advanceGlobalSnapshot$3
            public final void invoke(k kVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((k) obj);
                return kotlin.m.f33901a;
            }
        });
    }

    public static final Function1 b(final Function1 function1, final Function1 function2) {
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new Function1() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$mergedWriteObserver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m288invoke(obj);
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m288invoke(Object obj) {
                function1.invoke(obj);
                function2.invoke(obj);
            }
        };
    }

    public static final HashMap c(C0703b c0703b, C0703b c0703b2, k kVar) {
        long[] jArr;
        int i3;
        k kVar2;
        long[] jArr2;
        int i10;
        androidx.collection.w wVarW = c0703b2.w();
        int iD = c0703b.d();
        if (wVarW != null) {
            k kVarE = c0703b2.e().f(c0703b2.d()).e(c0703b2.j);
            Object[] objArr = wVarW.f8028b;
            long[] jArr3 = wVarW.f8027a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i11 = 0;
                HashMap map = null;
                while (true) {
                    long j2 = jArr3[i11];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8;
                        int i13 = 8 - ((~(i11 - length)) >>> 31);
                        int i14 = 0;
                        while (i14 < i13) {
                            if ((255 & j2) < 128) {
                                y yVar = (y) objArr[(i11 << 3) + i14];
                                A aF = yVar.f();
                                i10 = i12;
                                A aS = s(aF, iD, kVar);
                                if (aS == null) {
                                    jArr2 = jArr3;
                                } else {
                                    jArr2 = jArr3;
                                    A aS2 = s(aF, iD, kVarE);
                                    if (aS2 != null && !aS.equals(aS2)) {
                                        A aS3 = s(aF, c0703b2.d(), c0703b2.e());
                                        if (aS3 == null) {
                                            r();
                                            throw null;
                                        }
                                        A aG = yVar.g(aS2, aS, aS3);
                                        if (aG == null) {
                                            return null;
                                        }
                                        if (map == null) {
                                            map = new HashMap();
                                        }
                                        map.put(aS, aG);
                                        map = map;
                                    }
                                }
                            } else {
                                jArr2 = jArr3;
                                i10 = i12;
                            }
                            j2 >>= i10;
                            i14++;
                            i12 = i10;
                            jArr3 = jArr2;
                            iD = iD;
                            kVarE = kVarE;
                        }
                        jArr = jArr3;
                        i3 = iD;
                        kVar2 = kVarE;
                        if (i13 != i12) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        i3 = iD;
                        kVar2 = kVarE;
                    }
                    if (i11 == length) {
                        return map;
                    }
                    i11++;
                    jArr3 = jArr;
                    iD = i3;
                    kVarE = kVar2;
                }
            }
        }
        return null;
    }

    public static final void d(g gVar) {
        int i3;
        if (f10938d.d(gVar.d())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Snapshot is not open: id=");
        sb2.append(gVar.d());
        sb2.append(", disposed=");
        sb2.append(gVar.c);
        sb2.append(", applied=");
        C0703b c0703b = gVar instanceof C0703b ? (C0703b) gVar : null;
        sb2.append(c0703b != null ? Boolean.valueOf(c0703b.f10917m) : "read-only");
        sb2.append(", lowestPin=");
        synchronized (c) {
            j jVar = f10940f;
            i3 = jVar.f10928a > 0 ? ((int[]) jVar.c)[0] : -1;
        }
        sb2.append(i3);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static final k e(k kVar, int i3, int i10) {
        while (i3 < i10) {
            kVar = kVar.f(i3);
            i3++;
        }
        return kVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3 A[LOOP:1: B:30:0x0069->B:43:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[EDGE_INSN: B:58:0x00a6->B:44:0x00a6 BREAK  A[LOOP:1: B:30:0x0069->B:43:0x00a3], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    public static final Object f(Function1 function1) {
        Object obj;
        androidx.collection.w wVar;
        Object objV;
        g gVar = k;
        kotlin.jvm.internal.h.e(gVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (c) {
            try {
                obj = j.get();
                wVar = ((C0702a) obj).f10914h;
                if (wVar != null) {
                    f10944l.add(1);
                }
                objV = v((g) obj, function1);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (wVar != null) {
            try {
                ?? r5 = f10942h;
                int size = r5.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((Function2) r5.get(i3)).invoke(new androidx.compose.runtime.collection.e(wVar), obj);
                }
                f10944l.add(-1);
            } catch (Throwable th2) {
                f10944l.add(-1);
                throw th2;
            }
        }
        synchronized (c) {
            g();
            if (wVar != null) {
                Object[] objArr = wVar.f8028b;
                long[] jArr = wVar.f8027a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j2 = jArr[i10];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i10 != length) {
                                break;
                                break;
                            }
                            i10++;
                        } else {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j2) < 128) {
                                    q((y) objArr[(i10 << 3) + i12]);
                                }
                                j2 >>= 8;
                            }
                            if (i11 != 8) {
                                break;
                            }
                            if (i10 != length) {
                                break;
                            }
                            i10++;
                        }
                    }
                }
            }
        }
        return objV;
    }

    public static final void g() {
        B5.b bVar = f10941g;
        int i3 = bVar.f319a;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= i3) {
                break;
            }
            U0 u3 = ((U0[]) bVar.c)[i10];
            Object obj = u3 != null ? u3.get() : null;
            if (obj != null && p((y) obj)) {
                if (i11 != i10) {
                    ((U0[]) bVar.c)[i11] = u3;
                    int[] iArr = (int[]) bVar.f320b;
                    iArr[i11] = iArr[i10];
                }
                i11++;
            }
            i10++;
        }
        for (int i12 = i11; i12 < i3; i12++) {
            ((U0[]) bVar.c)[i12] = null;
            ((int[]) bVar.f320b)[i12] = 0;
        }
        if (i11 != i3) {
            bVar.f319a = i11;
        }
    }

    public static final g h(g gVar, Function1 function1, boolean z10) {
        boolean z11 = gVar instanceof C0703b;
        if (z11 || gVar == null) {
            return new D(z11 ? (C0703b) gVar : null, function1, null, false, z10);
        }
        return new E(gVar, function1, z10);
    }

    public static final A i(A a2) {
        A aS;
        g gVarK = k();
        A aS2 = s(a2, gVarK.d(), gVarK.e());
        if (aS2 != null) {
            return aS2;
        }
        synchronized (c) {
            g gVarK2 = k();
            aS = s(a2, gVarK2.d(), gVarK2.e());
        }
        if (aS != null) {
            return aS;
        }
        r();
        throw null;
    }

    public static final A j(A a2, g gVar) {
        A aS = s(a2, gVar.d(), gVar.e());
        if (aS != null) {
            return aS;
        }
        r();
        throw null;
    }

    public static final g k() {
        g gVar = (g) f10937b.get();
        return gVar == null ? (g) j.get() : gVar;
    }

    public static final Function1 l(boolean z10, final Function1 function1, final Function1 function2) {
        if (!z10) {
            function2 = null;
        }
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new Function1() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$mergedReadObserver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m287invoke(obj);
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m287invoke(Object obj) {
                function1.invoke(obj);
                function2.invoke(obj);
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055 A[EDGE_INSN: B:31:0x0055->B:33:0x005a BREAK  A[LOOP:0: B:6:0x0017->B:32:0x0057]] */
    /* JADX WARN: Code duplicated, block: B:41:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r6 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.runtime.snapshots.A m(androidx.compose.runtime.snapshots.A r12, androidx.compose.runtime.snapshots.y r13) {
        /*
            androidx.compose.runtime.snapshots.A r0 = r13.f()
            int r1 = androidx.compose.runtime.snapshots.l.f10939e
            androidx.compose.runtime.snapshots.j r2 = androidx.compose.runtime.snapshots.l.f10940f
            int r3 = r2.f10928a
            r4 = 0
            if (r3 <= 0) goto L13
            java.lang.Object r1 = r2.c
            int[] r1 = (int[]) r1
            r1 = r1[r4]
        L13:
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r5 = r3
        L17:
            if (r0 == 0) goto L5a
            int r6 = r0.f10894a
            if (r6 != 0) goto L1e
            goto L53
        L1e:
            if (r6 == 0) goto L57
            if (r6 > r1) goto L57
            int r6 = r6 + 0
            r7 = 0
            r9 = 1
            r11 = 64
            if (r6 < 0) goto L38
            if (r6 >= r11) goto L38
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L36
        L34:
            r6 = r2
            goto L47
        L36:
            r6 = r4
            goto L47
        L38:
            if (r6 < r11) goto L36
            r11 = 128(0x80, float:1.794E-43)
            if (r6 >= r11) goto L36
            int r6 = r6 + (-64)
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L36
            goto L34
        L47:
            if (r6 != 0) goto L57
            if (r5 != 0) goto L4d
            r5 = r0
            goto L57
        L4d:
            int r1 = r0.f10894a
            int r2 = r5.f10894a
            if (r1 >= r2) goto L55
        L53:
            r3 = r0
            goto L5a
        L55:
            r3 = r5
            goto L5a
        L57:
            androidx.compose.runtime.snapshots.A r0 = r0.f10895b
            goto L17
        L5a:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto L62
            r3.f10894a = r0
            return r3
        L62:
            androidx.compose.runtime.snapshots.A r12 = r12.b()
            r12.f10894a = r0
            androidx.compose.runtime.snapshots.A r0 = r13.f()
            r12.f10895b = r0
            r13.b(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.l.m(androidx.compose.runtime.snapshots.A, androidx.compose.runtime.snapshots.y):androidx.compose.runtime.snapshots.A");
    }

    public static final void n(g gVar, y yVar) {
        gVar.s(gVar.h() + 1);
        Function1 function1I = gVar.i();
        if (function1I != null) {
            function1I.invoke(yVar);
        }
    }

    public static final A o(A a2, z zVar, g gVar, A a10) {
        A aM;
        if (gVar.g()) {
            gVar.n(zVar);
        }
        int iD = gVar.d();
        if (a10.f10894a == iD) {
            return a10;
        }
        synchronized (c) {
            aM = m(a2, zVar);
        }
        aM.f10894a = iD;
        if (a10.f10894a != 1) {
            gVar.n(zVar);
        }
        return aM;
    }

    public static final boolean p(y yVar) {
        A a2;
        int i3 = f10939e;
        j jVar = f10940f;
        if (jVar.f10928a > 0) {
            i3 = ((int[]) jVar.c)[0];
        }
        A a10 = null;
        A aF = null;
        int i10 = 0;
        for (A aF2 = yVar.f(); aF2 != null; aF2 = aF2.f10895b) {
            int i11 = aF2.f10894a;
            if (i11 != 0) {
                if (i11 >= i3) {
                    i10++;
                } else if (a10 == null) {
                    i10++;
                    a10 = aF2;
                } else {
                    if (i11 < a10.f10894a) {
                        a2 = a10;
                        a10 = aF2;
                    } else {
                        a2 = aF2;
                    }
                    if (aF == null) {
                        aF = yVar.f();
                        A a11 = aF;
                        while (true) {
                            if (aF == null) {
                                aF = a11;
                                break;
                            }
                            int i12 = aF.f10894a;
                            if (i12 >= i3) {
                                break;
                            }
                            if (a11.f10894a < i12) {
                                a11 = aF;
                            }
                            aF = aF.f10895b;
                        }
                    }
                    a10.f10894a = 0;
                    a10.a(aF);
                    a10 = a2;
                }
            }
        }
        return i10 > 1;
    }

    public static final void q(y yVar) {
        if (p(yVar)) {
            B5.b bVar = f10941g;
            int i3 = bVar.f319a;
            int iIdentityHashCode = System.identityHashCode(yVar);
            int i10 = -1;
            if (i3 > 0) {
                int i11 = bVar.f319a - 1;
                int i12 = 0;
                while (true) {
                    if (i12 > i11) {
                        i10 = -(i12 + 1);
                        break;
                    }
                    int i13 = (i12 + i11) >>> 1;
                    int i14 = ((int[]) bVar.f320b)[i13];
                    if (i14 < iIdentityHashCode) {
                        i12 = i13 + 1;
                    } else if (i14 > iIdentityHashCode) {
                        i11 = i13 - 1;
                    } else {
                        U0 u3 = ((U0[]) bVar.c)[i13];
                        if (yVar == (u3 != null ? u3.get() : null)) {
                            i10 = i13;
                            break;
                        }
                        int i15 = i13 - 1;
                        while (true) {
                            if (-1 >= i15 || ((int[]) bVar.f320b)[i15] != iIdentityHashCode) {
                                i13++;
                                int i16 = bVar.f319a;
                                while (true) {
                                    if (i13 >= i16) {
                                        i10 = -(bVar.f319a + 1);
                                        break;
                                    }
                                    if (((int[]) bVar.f320b)[i13] != iIdentityHashCode) {
                                        i10 = -(i13 + 1);
                                        break;
                                    }
                                    U0 u5 = ((U0[]) bVar.c)[i13];
                                    if ((u5 != null ? u5.get() : null) == yVar) {
                                        i10 = i13;
                                        break;
                                    }
                                    i13++;
                                }
                            } else {
                                U0 u9 = ((U0[]) bVar.c)[i15];
                                if ((u9 != null ? u9.get() : null) == yVar) {
                                    i10 = i15;
                                    break;
                                }
                                i15--;
                            }
                        }
                    }
                }
                if (i10 >= 0) {
                    return;
                }
            }
            int i17 = -(i10 + 1);
            U0[] u0Arr = (U0[]) bVar.c;
            int length = u0Arr.length;
            if (i3 == length) {
                int i18 = length * 2;
                U0[] u0Arr2 = new U0[i18];
                int[] iArr = new int[i18];
                int i19 = i17 + 1;
                kotlin.collections.p.i0(u0Arr, i19, u0Arr2, i17, i3);
                kotlin.collections.p.l0((U0[]) bVar.c, 0, u0Arr2, i17, 6);
                kotlin.collections.p.f0(i19, i17, (int[]) bVar.f320b, iArr, i3);
                kotlin.collections.p.j0(0, i17, (int[]) bVar.f320b, iArr, 6);
                bVar.c = u0Arr2;
                bVar.f320b = iArr;
            } else {
                int i20 = i17 + 1;
                kotlin.collections.p.i0(u0Arr, i20, u0Arr, i17, i3);
                int[] iArr2 = (int[]) bVar.f320b;
                kotlin.collections.p.f0(i20, i17, iArr2, iArr2, i3);
            }
            ((U0[]) bVar.c)[i17] = new U0(yVar);
            ((int[]) bVar.f320b)[i17] = iIdentityHashCode;
            bVar.f319a++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final A s(A a2, int i3, k kVar) {
        A a10 = null;
        while (a2 != null) {
            int i10 = a2.f10894a;
            if (i10 != 0 && i10 <= i3 && !kVar.d(i10) && (a10 == null || a10.f10894a < a2.f10894a)) {
                a10 = a2;
            }
            a2 = a2.f10895b;
        }
        if (a10 != null) {
            return a10;
        }
        return null;
    }

    public static final A t(A a2, y yVar) {
        A aS;
        g gVarK = k();
        Function1 function1F = gVarK.f();
        if (function1F != null) {
            function1F.invoke(yVar);
        }
        A aS2 = s(a2, gVarK.d(), gVarK.e());
        if (aS2 != null) {
            return aS2;
        }
        synchronized (c) {
            g gVarK2 = k();
            A aF = yVar.f();
            kotlin.jvm.internal.h.e(aF, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            aS = s(aF, gVarK2.d(), gVarK2.e());
            if (aS == null) {
                r();
                throw null;
            }
        }
        return aS;
    }

    public static final void u(int i3) {
        int i10;
        j jVar = f10940f;
        int i11 = ((int[]) jVar.f10931e)[i3];
        jVar.c(i11, jVar.f10928a - 1);
        jVar.f10928a--;
        int[] iArr = (int[]) jVar.c;
        int i12 = iArr[i11];
        int i13 = i11;
        while (i13 > 0) {
            int i14 = ((i13 + 1) >> 1) - 1;
            if (iArr[i14] <= i12) {
                break;
            }
            jVar.c(i14, i13);
            i13 = i14;
        }
        int[] iArr2 = (int[]) jVar.c;
        int i15 = jVar.f10928a >> 1;
        while (i11 < i15) {
            int i16 = (i11 + 1) << 1;
            int i17 = i16 - 1;
            if (i16 < jVar.f10928a && (i10 = iArr2[i16]) < iArr2[i17]) {
                if (i10 >= iArr2[i11]) {
                    break;
                }
                jVar.c(i16, i11);
                i11 = i16;
            } else {
                if (iArr2[i17] >= iArr2[i11]) {
                    break;
                }
                jVar.c(i17, i11);
                i11 = i17;
            }
        }
        ((int[]) jVar.f10931e)[i3] = jVar.f10929b;
        jVar.f10929b = i3;
    }

    public static final Object v(g gVar, Function1 function1) {
        Object objInvoke = function1.invoke(f10938d.b(gVar.d()));
        synchronized (c) {
            int i3 = f10939e;
            f10939e = i3 + 1;
            k kVarB = f10938d.b(gVar.d());
            f10938d = kVarB;
            j.set(new C0702a(i3, kVarB));
            gVar.c();
            f10938d = f10938d.f(i3);
        }
        return objInvoke;
    }

    public static final A w(A a2, y yVar, g gVar) {
        A aS;
        if (gVar.g()) {
            gVar.n(yVar);
        }
        int iD = gVar.d();
        A aS2 = s(a2, iD, gVar.e());
        if (aS2 == null) {
            r();
            throw null;
        }
        if (aS2.f10894a == gVar.d()) {
            return aS2;
        }
        synchronized (c) {
            aS = s(yVar.f(), iD, gVar.e());
            if (aS == null) {
                r();
                throw null;
            }
            if (aS.f10894a != iD) {
                A aM = m(aS, yVar);
                aM.a(aS);
                aM.f10894a = gVar.d();
                aS = aM;
            }
        }
        if (aS2.f10894a != 1) {
            gVar.n(yVar);
        }
        return aS;
    }
}
