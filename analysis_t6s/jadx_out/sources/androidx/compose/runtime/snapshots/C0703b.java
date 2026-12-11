package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.C0663c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.runtime.snapshots.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class C0703b extends g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f10910n = new int[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f10911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f10912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.collection.w f10914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f10915i;
    public k j;
    public int[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10916l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10917m;

    public C0703b(int i3, k kVar, Function1 function1, Function1 function2) {
        super(i3, kVar);
        this.f10911e = function1;
        this.f10912f = function2;
        this.j = k.f10932e;
        this.k = f10910n;
        this.f10916l = 1;
    }

    public void A(androidx.collection.w wVar) {
        this.f10914h = wVar;
    }

    public C0703b B(Function1 function1, Function1 function2) throws Throwable {
        if (this.c) {
            C0663c.T("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f10917m && this.f10927d < 0) {
            C0663c.U("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        z(d());
        Object obj = l.c;
        synchronized (obj) {
            try {
                int i3 = l.f10939e;
                l.f10939e = i3 + 1;
                l.f10938d = l.f10938d.f(i3);
                k kVarE = e();
                r(kVarE.f(i3));
                try {
                    C0704c c0704c = new C0704c(i3, l.e(kVarE, d() + 1, i3), l.l(true, function1, f()), l.b(function2, i()), this);
                    if (this.f10917m || this.c) {
                        return c0704c;
                    }
                    int iD = d();
                    synchronized (obj) {
                        int i10 = l.f10939e;
                        l.f10939e = i10 + 1;
                        q(i10);
                        l.f10938d = l.f10938d.f(d());
                    }
                    r(l.e(e(), iD + 1, d()));
                    return c0704c;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void b() {
        l.f10938d = l.f10938d.b(d()).a(this.j);
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        synchronized (l.c) {
            int i3 = this.f10927d;
            if (i3 >= 0) {
                l.u(i3);
                this.f10927d = -1;
            }
        }
        l();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public boolean g() {
        return false;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public int h() {
        return this.f10913g;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public Function1 i() {
        return this.f10912f;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void k() {
        this.f10916l++;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007a A[LOOP:0: B:15:0x002b->B:32:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0083 A[EDGE_INSN: B:40:0x0083->B:35:0x0083 BREAK  A[LOOP:0: B:15:0x002b->B:32:0x007a], SYNTHETIC] */
    @Override // androidx.compose.runtime.snapshots.g
    public void l() {
        int i3 = this.f10916l;
        if (i3 <= 0) {
            C0663c.T("no pending nested snapshots");
            throw null;
        }
        int i10 = i3 - 1;
        this.f10916l = i10;
        if (i10 != 0 || this.f10917m) {
            return;
        }
        androidx.collection.w wVarW = w();
        if (wVarW != null) {
            if (this.f10917m) {
                C0663c.U("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            A(null);
            int iD = d();
            Object[] objArr = wVarW.f8028b;
            long[] jArr = wVarW.f8027a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j = jArr[i11];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i11 != length) {
                            break;
                            break;
                        }
                        i11++;
                    } else {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j) < 128) {
                                for (A aF = ((y) objArr[(i11 << 3) + i13]).f(); aF != null; aF = aF.f10895b) {
                                    int i14 = aF.f10894a;
                                    if (i14 != iD) {
                                        if (kotlin.collections.s.x0(Integer.valueOf(i14), this.j)) {
                                            aF.f10894a = 0;
                                        }
                                    } else {
                                        aF.f10894a = 0;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i12 != 8) {
                            break;
                        } else if (i11 != length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void m() {
        if (this.f10917m || this.c) {
            return;
        }
        u();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void n(y yVar) {
        androidx.collection.w wVarW = w();
        if (wVarW == null) {
            int i3 = androidx.collection.C.f8030a;
            wVarW = new androidx.collection.w();
            A(wVarW);
        }
        wVarW.d(yVar);
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void o() {
        int length = this.k.length;
        for (int i3 = 0; i3 < length; i3++) {
            l.u(this.k[i3]);
        }
        int i10 = this.f10927d;
        if (i10 >= 0) {
            l.u(i10);
            this.f10927d = -1;
        }
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void s(int i3) {
        this.f10913g = i3;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public g t(Function1 function1) {
        C0705d c0705d;
        if (this.c) {
            C0663c.T("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f10917m && this.f10927d < 0) {
            C0663c.U("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int iD = d();
        z(d());
        Object obj = l.c;
        synchronized (obj) {
            int i3 = l.f10939e;
            l.f10939e = i3 + 1;
            l.f10938d = l.f10938d.f(i3);
            c0705d = new C0705d(i3, l.e(e(), iD + 1, i3), l.l(true, function1, f()), this);
        }
        if (this.f10917m || this.c) {
            return c0705d;
        }
        int iD2 = d();
        synchronized (obj) {
            int i10 = l.f10939e;
            l.f10939e = i10 + 1;
            q(i10);
            l.f10938d = l.f10938d.f(d());
        }
        r(l.e(e(), iD2 + 1, d()));
        return c0705d;
    }

    public final void u() {
        z(d());
        if (this.f10917m || this.c) {
            return;
        }
        int iD = d();
        synchronized (l.c) {
            int i3 = l.f10939e;
            l.f10939e = i3 + 1;
            q(i3);
            l.f10938d = l.f10938d.f(d());
        }
        r(l.e(e(), iD + 1, d()));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015e A[EDGE_INSN: B:101:0x015e->B:77:0x015e BREAK  A[LOOP:4: B:66:0x012f->B:76:0x015b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x011c A[Catch: all -> 0x0112, LOOP:2: B:48:0x00ea->B:60:0x011c, LOOP_END, TryCatch #0 {all -> 0x0112, blocks: (B:43:0x00ce, B:45:0x00de, B:48:0x00ea, B:50:0x00f6, B:52:0x0100, B:54:0x0106, B:57:0x0114, B:63:0x0125, B:66:0x012f, B:68:0x0139, B:70:0x0143, B:72:0x0149, B:73:0x0153, B:76:0x015b, B:77:0x015e, B:79:0x0162, B:81:0x0169, B:82:0x0175, B:60:0x011c), top: B:90:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:61:0x011f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x015b A[Catch: all -> 0x0112, LOOP:4: B:66:0x012f->B:76:0x015b, LOOP_END, TryCatch #0 {all -> 0x0112, blocks: (B:43:0x00ce, B:45:0x00de, B:48:0x00ea, B:50:0x00f6, B:52:0x0100, B:54:0x0106, B:57:0x0114, B:63:0x0125, B:66:0x012f, B:68:0x0139, B:70:0x0143, B:72:0x0149, B:73:0x0153, B:76:0x015b, B:77:0x015e, B:79:0x0162, B:81:0x0169, B:82:0x0175, B:60:0x011c), top: B:90:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0123 A[EDGE_INSN: B:96:0x0123->B:62:0x0123 BREAK  A[LOOP:2: B:48:0x00ea->B:60:0x011c], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    public q v() {
        HashMap mapC;
        androidx.collection.w wVar;
        ?? r5;
        long j;
        long j2;
        androidx.collection.w wVarW = w();
        if (wVarW != null) {
            AtomicReference atomicReference = l.j;
            mapC = l.c((C0703b) atomicReference.get(), this, l.f10938d.b(((C0702a) atomicReference.get()).f10926b));
        } else {
            mapC = null;
        }
        EmptyList emptyList = EmptyList.INSTANCE;
        synchronized (l.c) {
            try {
                l.d(this);
                if (wVarW == null || wVarW.f8029d == 0) {
                    b();
                    C0702a c0702a = (C0702a) l.j.get();
                    l.v(c0702a, l.f10936a);
                    wVar = c0702a.f10914h;
                    if (wVar == null || !wVar.c()) {
                        wVar = null;
                        r5 = emptyList;
                    } else {
                        r5 = l.f10942h;
                    }
                } else {
                    C0702a c0702a2 = (C0702a) l.j.get();
                    q qVarY = y(l.f10939e, mapC, l.f10938d.b(c0702a2.f10926b));
                    if (!qVarY.equals(i.c)) {
                        return qVarY;
                    }
                    b();
                    l.v(c0702a2, l.f10936a);
                    wVar = c0702a2.f10914h;
                    A(null);
                    c0702a2.f10914h = null;
                    r5 = l.f10942h;
                }
                this.f10917m = true;
                if (wVar != null) {
                    androidx.compose.runtime.collection.e eVar = new androidx.compose.runtime.collection.e(wVar);
                    if (!wVar.b()) {
                        int size = r5.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            ((Function2) r5.get(i3)).invoke(eVar, this);
                        }
                    }
                }
                if (wVarW != null && wVarW.c()) {
                    androidx.compose.runtime.collection.e eVar2 = new androidx.compose.runtime.collection.e(wVarW);
                    int size2 = r5.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        ((Function2) r5.get(i10)).invoke(eVar2, this);
                    }
                }
                synchronized (l.c) {
                    try {
                        o();
                        l.g();
                        if (wVar != null) {
                            Object[] objArr = wVar.f8028b;
                            long[] jArr = wVar.f8027a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i11 = 0;
                                j = 128;
                                while (true) {
                                    long j3 = jArr[i11];
                                    j2 = 255;
                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i11 != length) {
                                            break;
                                            break;
                                        }
                                        i11++;
                                    } else {
                                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                                        for (int i13 = 0; i13 < i12; i13++) {
                                            if ((j3 & 255) < 128) {
                                                l.q((y) objArr[(i11 << 3) + i13]);
                                            }
                                            j3 >>= 8;
                                        }
                                        if (i12 != 8) {
                                            break;
                                        }
                                        if (i11 != length) {
                                            break;
                                        }
                                        i11++;
                                    }
                                }
                            } else {
                                j = 128;
                                j2 = 255;
                            }
                        } else {
                            j = 128;
                            j2 = 255;
                        }
                        if (wVarW != null) {
                            Object[] objArr2 = wVarW.f8028b;
                            long[] jArr2 = wVarW.f8027a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i14 = 0;
                                while (true) {
                                    long j9 = jArr2[i14];
                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i14 != length2) {
                                            break;
                                            break;
                                        }
                                        i14++;
                                    } else {
                                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                        for (int i16 = 0; i16 < i15; i16++) {
                                            if ((j9 & j2) < j) {
                                                l.q((y) objArr2[(i14 << 3) + i16]);
                                            }
                                            j9 >>= 8;
                                        }
                                        if (i15 != 8) {
                                            break;
                                        }
                                        if (i14 != length2) {
                                            break;
                                        }
                                        i14++;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = this.f10915i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i17 = 0; i17 < size3; i17++) {
                                l.q((y) arrayList.get(i17));
                            }
                        }
                        this.f10915i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return i.c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public androidx.collection.w w() {
        return this.f10914h;
    }

    @Override // androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Function1 f() {
        return this.f10911e;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0148  */
    /* JADX WARN: Code duplicated, block: B:64:0x0152  */
    /* JADX WARN: Code duplicated, block: B:73:0x017f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0186 A[LOOP:3: B:74:0x0184->B:75:0x0186, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0197  */
    /* JADX WARN: Code duplicated, block: B:83:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final q y(int i3, HashMap map, k kVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayListP0;
        ArrayList arrayList3;
        int size;
        int i10;
        ArrayList arrayList4;
        int size2;
        int i11;
        y yVar;
        A a2;
        k kVar2;
        Object[] objArr;
        long[] jArr;
        k kVar3;
        Object[] objArr2;
        long[] jArr2;
        int i12;
        int i13;
        A aS;
        A aG;
        k kVarE = e().f(d()).e(this.j);
        androidx.collection.w wVarW = w();
        kotlin.jvm.internal.h.d(wVarW);
        Object[] objArr3 = wVarW.f8028b;
        long[] jArr3 = wVarW.f8027a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i14 = 0;
            arrayList3 = null;
            arrayListP0 = null;
            while (true) {
                long j = jArr3[i14];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i15 = 8;
                    int i16 = 8 - ((~(i14 - length)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j & 255) < 128) {
                            y yVar2 = (y) objArr3[(i14 << 3) + i17];
                            i13 = i15;
                            A aF = yVar2.f();
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i12 = i17;
                            A aS2 = l.s(aF, i3, kVar);
                            if (aS2 == null || (aS = l.s(aF, d(), kVarE)) == null) {
                                kVar3 = kVarE;
                            } else {
                                kVar3 = kVarE;
                                if (aS.f10894a != 1 && !aS2.equals(aS)) {
                                    A aS3 = l.s(aF, d(), e());
                                    if (aS3 == null) {
                                        l.r();
                                        throw null;
                                    }
                                    if (map == null || (aG = (A) map.get(aS2)) == null) {
                                        aG = yVar2.g(aS, aS2, aS3);
                                    }
                                    if (aG == null) {
                                        return new h();
                                    }
                                    if (!aG.equals(aS3)) {
                                        if (aG.equals(aS2)) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(new Pair(yVar2, aS2.b()));
                                            if (arrayListP0 == null) {
                                                arrayListP0 = new ArrayList();
                                            }
                                            arrayListP0.add(yVar2);
                                        } else {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(!aG.equals(aS) ? new Pair(yVar2, aG) : new Pair(yVar2, aS.b()));
                                        }
                                    }
                                }
                            }
                        } else {
                            kVar3 = kVarE;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i12 = i17;
                            i13 = i15;
                        }
                        j >>= i13;
                        i17 = i12 + 1;
                        i15 = i13;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        kVarE = kVar3;
                    }
                    kVar2 = kVarE;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i16 != i15) {
                        break;
                    }
                } else {
                    kVar2 = kVarE;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i14 != length) {
                    i14++;
                    objArr3 = objArr;
                    jArr3 = jArr;
                    kVarE = kVar2;
                } else {
                    arrayList2 = arrayList3;
                    arrayList = arrayListP0;
                }
            }
            if (arrayList3 != null) {
                u();
                size2 = arrayList3.size();
                for (i11 = 0; i11 < size2; i11++) {
                    Pair pair = (Pair) arrayList3.get(i11);
                    yVar = (y) pair.component1();
                    a2 = (A) pair.component2();
                    a2.f10894a = d();
                    synchronized (l.c) {
                        a2.f10895b = yVar.f();
                        yVar.b(a2);
                    }
                }
            }
            if (arrayListP0 != null) {
                size = arrayListP0.size();
                for (i10 = 0; i10 < size; i10++) {
                    wVarW.j((y) arrayListP0.get(i10));
                }
                arrayList4 = this.f10915i;
                if (arrayList4 != null) {
                    arrayListP0 = kotlin.collections.s.P0(arrayListP0, arrayList4);
                }
                this.f10915i = arrayListP0;
            }
            return i.c;
        }
        arrayList = null;
        arrayList2 = null;
        arrayList3 = arrayList2;
        arrayListP0 = arrayList;
        if (arrayList3 != null) {
            u();
            size2 = arrayList3.size();
            while (i11 < size2) {
                Pair pair2 = (Pair) arrayList3.get(i11);
                yVar = (y) pair2.component1();
                a2 = (A) pair2.component2();
                a2.f10894a = d();
                synchronized (l.c) {
                    a2.f10895b = yVar.f();
                    yVar.b(a2);
                }
            }
        }
        if (arrayListP0 != null) {
            size = arrayListP0.size();
            while (i10 < size) {
                wVarW.j((y) arrayListP0.get(i10));
            }
            arrayList4 = this.f10915i;
            if (arrayList4 != null) {
                arrayListP0 = kotlin.collections.s.P0(arrayListP0, arrayList4);
            }
            this.f10915i = arrayListP0;
        }
        return i.c;
    }

    public final void z(int i3) {
        synchronized (l.c) {
            this.j = this.j.f(i3);
        }
    }
}
