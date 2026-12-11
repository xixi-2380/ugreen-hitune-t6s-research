package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.C0663c;
import androidx.core.view.C0896t;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.AbstractC1940j;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends AbstractC1940j implements Collection, p065ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f10732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f10733b;
    public Object[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public D.b f10735e = new D.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f10736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f10737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10738h;

    public f(b bVar, Object[] objArr, Object[] objArr2, int i3) {
        this.f10732a = bVar;
        this.f10733b = objArr;
        this.c = objArr2;
        this.f10734d = i3;
        this.f10736f = objArr;
        this.f10737g = objArr2;
        this.f10738h = bVar.size();
    }

    public static void b(Object[] objArr, int i3, Iterator it) {
        while (i3 < 32 && it.hasNext()) {
            objArr[i3] = it.next();
            i3++;
        }
    }

    public final Object[] A(Object[] objArr, int i3, int i10, d dVar) {
        int iF = p095h3.d.F(i10, i3);
        if (i3 == 0) {
            Object obj = objArr[iF];
            Object[] objArrJ = j(objArr);
            p.i0(objArr, iF, objArrJ, iF + 1, 32);
            objArrJ[31] = dVar.f10728a;
            dVar.f10728a = obj;
            return objArrJ;
        }
        int iF2 = objArr[31] == null ? p095h3.d.F(C() - 1, i3) : 31;
        Object[] objArrJ2 = j(objArr);
        int i11 = i3 - 5;
        int i12 = iF + 1;
        if (i12 <= iF2) {
            while (true) {
                Object obj2 = objArrJ2[iF2];
                kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrJ2[iF2] = A((Object[]) obj2, i11, 0, dVar);
                if (iF2 == i12) {
                    break;
                }
                iF2--;
            }
        }
        Object obj3 = objArrJ2[iF];
        kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrJ2[iF] = A((Object[]) obj3, i11, i10, dVar);
        return objArrJ2;
    }

    public final Object B(Object[] objArr, int i3, int i10, int i11) {
        int size = size() - i3;
        if (size == 1) {
            Object obj = this.f10737g[0];
            r(objArr, i3, i10);
            return obj;
        }
        Object[] objArr2 = this.f10737g;
        Object obj2 = objArr2[i11];
        Object[] objArrJ = j(objArr2);
        p.i0(objArr2, i11, objArrJ, i11 + 1, size);
        objArrJ[size - 1] = null;
        this.f10736f = objArr;
        this.f10737g = objArrJ;
        this.f10738h = (i3 + size) - 1;
        this.f10734d = i10;
        return obj2;
    }

    public final int C() {
        if (size() <= 32) {
            return 0;
        }
        return (size() - 1) & (-32);
    }

    public final Object[] D(Object[] objArr, int i3, int i10, Object obj, d dVar) {
        int iF = p095h3.d.F(i10, i3);
        Object[] objArrJ = j(objArr);
        if (i3 != 0) {
            Object obj2 = objArrJ[iF];
            kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrJ[iF] = D((Object[]) obj2, i3 - 5, i10, obj, dVar);
            return objArrJ;
        }
        if (objArrJ != objArr) {
            ((AbstractList) this).modCount++;
        }
        dVar.f10728a = objArrJ[iF];
        objArrJ[iF] = obj;
        return objArrJ;
    }

    public final void E(Collection collection, int i3, Object[] objArr, int i10, Object[][] objArr2, int i11, Object[] objArr3) {
        Object[] objArrN;
        if (i11 < 1) {
            C0663c.T("requires at least one nullBuffer");
            throw null;
        }
        Object[] objArrJ = j(objArr);
        objArr2[0] = objArrJ;
        int i12 = i3 & 31;
        int size = ((collection.size() + i3) - 1) & 31;
        int i13 = (i10 - i12) + size;
        if (i13 < 32) {
            p.i0(objArrJ, size + 1, objArr3, i12, i10);
        } else {
            int i14 = i13 - 31;
            if (i11 == 1) {
                objArrN = objArrJ;
            } else {
                objArrN = n();
                i11--;
                objArr2[i11] = objArrN;
            }
            int i15 = i10 - i14;
            p.i0(objArrJ, 0, objArr3, i15, i10);
            p.i0(objArrJ, size + 1, objArrN, i12, i15);
            objArr3 = objArrN;
        }
        Iterator it = collection.iterator();
        b(objArrJ, i12, it);
        for (int i16 = 1; i16 < i11; i16++) {
            Object[] objArrN2 = n();
            b(objArrN2, 0, it);
            objArr2[i16] = objArrN2;
        }
        b(objArr3, 0, it);
    }

    public final int F() {
        int size = size();
        return size <= 32 ? size : size - ((size - 1) & (-32));
    }

    public final b a() {
        b eVar;
        Object[] objArr = this.f10736f;
        if (objArr == this.f10733b && this.f10737g == this.c) {
            eVar = this.f10732a;
        } else {
            this.f10735e = new D.b();
            this.f10733b = objArr;
            Object[] objArr2 = this.f10737g;
            this.c = objArr2;
            if (objArr != null) {
                eVar = new e(objArr, objArr2, size(), this.f10734d);
            } else if (objArr2.length == 0) {
                eVar = i.f10743b;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, size());
                kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
                eVar = new i(objArrCopyOf);
            }
        }
        this.f10732a = eVar;
        return eVar;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iF = F();
        if (iF < 32) {
            Object[] objArrJ = j(this.f10737g);
            objArrJ[iF] = obj;
            this.f10737g = objArrJ;
            this.f10738h = size() + 1;
        } else {
            u(this.f10736f, this.f10737g, o(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iF = F();
        Iterator it = collection.iterator();
        if (32 - iF >= collection.size()) {
            Object[] objArrJ = j(this.f10737g);
            b(objArrJ, iF, it);
            this.f10737g = objArrJ;
            this.f10738h = collection.size() + size();
            return true;
        }
        int size = ((collection.size() + iF) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrJ2 = j(this.f10737g);
        b(objArrJ2, iF, it);
        objArr[0] = objArrJ2;
        for (int i3 = 1; i3 < size; i3++) {
            Object[] objArrN = n();
            b(objArrN, 0, it);
            objArr[i3] = objArrN;
        }
        this.f10736f = t(this.f10736f, C(), objArr);
        Object[] objArrN2 = n();
        b(objArrN2, 0, it);
        this.f10737g = objArrN2;
        this.f10738h = collection.size() + size();
        return true;
    }

    public final int d() {
        return ((AbstractList) this).modCount;
    }

    public final void e(Collection collection, int i3, int i10, Object[][] objArr, int i11, Object[] objArr2) {
        if (this.f10736f == null) {
            throw new IllegalStateException("root is null");
        }
        int i12 = i3 >> 5;
        a aVarI = i(C() >> 5);
        int i13 = i11;
        Object[] objArrK = objArr2;
        while (aVarI.f10725a - 1 != i12) {
            Object[] objArr3 = (Object[]) aVarI.previous();
            p.i0(objArr3, 0, objArrK, 32 - i10, 32);
            objArrK = k(objArr3, i10);
            i13--;
            objArr[i13] = objArrK;
        }
        Object[] objArr4 = (Object[]) aVarI.previous();
        int iC = i11 - (((C() >> 5) - 1) - i12);
        if (iC < i11) {
            objArr2 = objArr[iC];
            kotlin.jvm.internal.h.d(objArr2);
        }
        E(collection, i3, objArr4, 32, objArr, iC, objArr2);
    }

    public final Object[] f(Object[] objArr, int i3, int i10, Object obj, d dVar) {
        Object obj2;
        int iF = p095h3.d.F(i10, i3);
        if (i3 == 0) {
            dVar.f10728a = objArr[31];
            Object[] objArrJ = j(objArr);
            p.i0(objArr, iF + 1, objArrJ, iF, 31);
            objArrJ[iF] = obj;
            return objArrJ;
        }
        Object[] objArrJ2 = j(objArr);
        int i11 = i3 - 5;
        Object obj3 = objArrJ2[iF];
        kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrJ2[iF] = f((Object[]) obj3, i11, i10, obj, dVar);
        while (true) {
            iF++;
            if (iF >= 32 || (obj2 = objArrJ2[iF]) == null) {
                break;
            }
            objArrJ2[iF] = f((Object[]) obj2, i11, 0, dVar.f10728a, dVar);
        }
        return objArrJ2;
    }

    public final void g(Object obj, Object[] objArr, int i3) {
        int iF = F();
        Object[] objArrJ = j(this.f10737g);
        if (iF < 32) {
            p.i0(this.f10737g, i3 + 1, objArrJ, i3, iF);
            objArrJ[i3] = obj;
            this.f10736f = objArr;
            this.f10737g = objArrJ;
            this.f10738h = size() + 1;
            return;
        }
        Object[] objArr2 = this.f10737g;
        Object obj2 = objArr2[31];
        p.i0(objArr2, i3 + 1, objArrJ, i3, 31);
        objArrJ[i3] = obj;
        u(objArr, objArrJ, o(obj2));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        Object[] objArr;
        ve.a.q(i3, size());
        if (C() <= i3) {
            objArr = this.f10737g;
        } else {
            objArr = this.f10736f;
            kotlin.jvm.internal.h.d(objArr);
            for (int i10 = this.f10734d; i10 > 0; i10 -= 5) {
                Object obj = objArr[p095h3.d.F(i3, i10)];
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i3 & 31];
    }

    @Override // kotlin.collections.AbstractC1940j
    /* JADX INFO: renamed from: getSize */
    public final int getLength() {
        return this.f10738h;
    }

    public final boolean h(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f10735e;
    }

    public final a i(int i3) {
        Object[] objArr = this.f10736f;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iC = C() >> 5;
        ve.a.r(i3, iC);
        int i10 = this.f10734d;
        return i10 == 0 ? new c(objArr, i3) : new j(objArr, i3, iC, i10 / 5);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final Object[] j(Object[] objArr) {
        if (objArr == null) {
            return n();
        }
        if (h(objArr)) {
            return objArr;
        }
        Object[] objArrN = n();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        p.l0(objArr, 0, objArrN, length, 6);
        return objArrN;
    }

    public final Object[] k(Object[] objArr, int i3) {
        if (h(objArr)) {
            p.i0(objArr, i3, objArr, 0, 32 - i3);
            return objArr;
        }
        Object[] objArrN = n();
        p.i0(objArr, i3, objArrN, 0, 32 - i3);
        return objArrN;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final Object[] n() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f10735e;
        return objArr;
    }

    public final Object[] o(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f10735e;
        return objArr;
    }

    public final Object[] p(Object[] objArr, int i3, int i10) {
        if (i10 < 0) {
            C0663c.T("shift should be positive");
            throw null;
        }
        if (i10 == 0) {
            return objArr;
        }
        int iF = p095h3.d.F(i3, i10);
        Object obj = objArr[iF];
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objP = p((Object[]) obj, i3, i10 - 5);
        if (iF < 31) {
            int i11 = iF + 1;
            if (objArr[i11] != null) {
                if (h(objArr)) {
                    Arrays.fill(objArr, i11, 32, (Object) null);
                }
                Object[] objArrN = n();
                p.i0(objArr, 0, objArrN, 0, i11);
                objArr = objArrN;
            }
        }
        if (objP == objArr[iF]) {
            return objArr;
        }
        Object[] objArrJ = j(objArr);
        objArrJ[iF] = objP;
        return objArrJ;
    }

    public final Object[] q(Object[] objArr, int i3, int i10, d dVar) {
        Object[] objArrQ;
        int iF = p095h3.d.F(i10 - 1, i3);
        if (i3 == 5) {
            dVar.f10728a = objArr[iF];
            objArrQ = null;
        } else {
            Object obj = objArr[iF];
            kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrQ = q((Object[]) obj, i3 - 5, i10, dVar);
        }
        if (objArrQ == null && iF == 0) {
            return null;
        }
        Object[] objArrJ = j(objArr);
        objArrJ[iF] = objArrQ;
        return objArrJ;
    }

    public final void r(Object[] objArr, int i3, int i10) {
        if (i10 == 0) {
            this.f10736f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f10737g = objArr;
            this.f10738h = i3;
            this.f10734d = i10;
            return;
        }
        d dVar = new d(null);
        kotlin.jvm.internal.h.d(objArr);
        Object[] objArrQ = q(objArr, i10, i3, dVar);
        kotlin.jvm.internal.h.d(objArrQ);
        Object obj = dVar.f10728a;
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f10737g = (Object[]) obj;
        this.f10738h = i3;
        if (objArrQ[1] == null) {
            this.f10736f = (Object[]) objArrQ[0];
            this.f10734d = i10 - 5;
        } else {
            this.f10736f = objArrQ;
            this.f10734d = i10;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(final Collection collection) {
        return z(new Function1() { // from class: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder$removeAll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(collection.contains(obj));
            }
        });
    }

    @Override // kotlin.collections.AbstractC1940j
    public final Object removeAt(int i3) {
        ve.a.q(i3, size());
        ((AbstractList) this).modCount++;
        int iC = C();
        if (i3 >= iC) {
            return B(this.f10736f, iC, this.f10734d, i3 - iC);
        }
        d dVar = new d(this.f10737g[0]);
        Object[] objArr = this.f10736f;
        kotlin.jvm.internal.h.d(objArr);
        B(A(objArr, this.f10734d, i3, dVar), iC, this.f10734d, 0);
        return dVar.f10728a;
    }

    public final Object[] s(Object[] objArr, int i3, int i10, Iterator it) {
        if (!it.hasNext()) {
            C0663c.T("invalid buffersIterator");
            throw null;
        }
        if (!(i10 >= 0)) {
            C0663c.T("negative shift");
            throw null;
        }
        if (i10 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrJ = j(objArr);
        int iF = p095h3.d.F(i3, i10);
        int i11 = i10 - 5;
        objArrJ[iF] = s((Object[]) objArrJ[iF], i3, i11, it);
        while (true) {
            iF++;
            if (iF >= 32 || !it.hasNext()) {
                break;
            }
            objArrJ[iF] = s((Object[]) objArrJ[iF], 0, i11, it);
        }
        return objArrJ;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        ve.a.q(i3, size());
        if (C() > i3) {
            d dVar = new d(null);
            Object[] objArr = this.f10736f;
            kotlin.jvm.internal.h.d(objArr);
            this.f10736f = D(objArr, this.f10734d, i3, obj, dVar);
            return dVar.f10728a;
        }
        Object[] objArrJ = j(this.f10737g);
        if (objArrJ != this.f10737g) {
            ((AbstractList) this).modCount++;
        }
        int i10 = i3 & 31;
        Object obj2 = objArrJ[i10];
        objArrJ[i10] = obj;
        this.f10737g = objArrJ;
        return obj2;
    }

    public final Object[] t(Object[] objArr, int i3, Object[][] objArr2) {
        C0896t c0896tK = kotlin.jvm.internal.h.k(objArr2);
        int i10 = i3 >> 5;
        int i11 = this.f10734d;
        Object[] objArrS = i10 < (1 << i11) ? s(objArr, i3, i11, c0896tK) : j(objArr);
        while (c0896tK.hasNext()) {
            this.f10734d += 5;
            objArrS = o(objArrS);
            int i12 = this.f10734d;
            s(objArrS, 1 << i12, i12, c0896tK);
        }
        return objArrS;
    }

    public final void u(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i3 = this.f10734d;
        if (size > (1 << i3)) {
            this.f10736f = v(o(objArr), objArr2, this.f10734d + 5);
            this.f10737g = objArr3;
            this.f10734d += 5;
            this.f10738h = size() + 1;
            return;
        }
        if (objArr == null) {
            this.f10736f = objArr2;
            this.f10737g = objArr3;
            this.f10738h = size() + 1;
        } else {
            this.f10736f = v(objArr, objArr2, i3);
            this.f10737g = objArr3;
            this.f10738h = size() + 1;
        }
    }

    public final Object[] v(Object[] objArr, Object[] objArr2, int i3) {
        int iF = p095h3.d.F(size() - 1, i3);
        Object[] objArrJ = j(objArr);
        if (i3 == 5) {
            objArrJ[iF] = objArr2;
            return objArrJ;
        }
        objArrJ[iF] = v((Object[]) objArrJ[iF], objArr2, i3 - 5);
        return objArrJ;
    }

    public final int w(Function1 function1, Object[] objArr, int i3, int i10, d dVar, ArrayList arrayList, ArrayList arrayList2) {
        if (h(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = dVar.f10728a;
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrN = objArr2;
        for (int i11 = 0; i11 < i3; i11++) {
            Object obj2 = objArr[i11];
            if (!((Boolean) function1.invoke(obj2)).booleanValue()) {
                if (i10 == 32) {
                    objArrN = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : n();
                    i10 = 0;
                }
                objArrN[i10] = obj2;
                i10++;
            }
        }
        dVar.f10728a = objArrN;
        if (objArr2 != objArrN) {
            arrayList2.add(objArr2);
        }
        return i10;
    }

    public final int x(Function1 function1, Object[] objArr, int i3, d dVar) {
        Object[] objArrJ = objArr;
        int i10 = i3;
        boolean z10 = false;
        for (int i11 = 0; i11 < i3; i11++) {
            Object obj = objArr[i11];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z10) {
                    objArrJ = j(objArr);
                    z10 = true;
                    i10 = i11;
                }
            } else if (z10) {
                objArrJ[i10] = obj;
                i10++;
            }
        }
        dVar.f10728a = objArrJ;
        return i10;
    }

    public final int y(Function1 function1, int i3, d dVar) {
        int iX = x(function1, this.f10737g, i3, dVar);
        if (iX == i3) {
            return i3;
        }
        Object obj = dVar.f10728a;
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iX, i3, (Object) null);
        this.f10737g = objArr;
        this.f10738h = size() - (i3 - iX);
        return iX;
    }

    public final boolean z(Function1 function1) {
        Object[] objArrS;
        int i3;
        Function1 function2 = function1;
        int iF = F();
        Object[] objArrP = null;
        d dVar = new d(null);
        boolean z10 = false;
        if (this.f10736f != null) {
            a aVarI = i(0);
            int iX = 32;
            while (iX == 32 && aVarI.hasNext()) {
                iX = x(function2, (Object[]) aVarI.next(), 32, dVar);
            }
            if (iX == 32) {
                int iY = y(function2, iF, dVar);
                if (iY == 0) {
                    r(this.f10736f, size(), this.f10734d);
                }
                if (iY != iF) {
                }
            } else {
                int i10 = (aVarI.f10725a - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iW = iX;
                while (aVarI.hasNext()) {
                    iW = w(function2, (Object[]) aVarI.next(), 32, iW, dVar, arrayList2, arrayList);
                    function2 = function1;
                }
                int iW2 = w(function1, this.f10737g, iF, iW, dVar, arrayList2, arrayList);
                Object obj = dVar.f10728a;
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iW2, 32, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrS = this.f10736f;
                    kotlin.jvm.internal.h.d(objArrS);
                } else {
                    objArrS = s(this.f10736f, i10, this.f10734d, arrayList.iterator());
                }
                int size = i10 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    C0663c.T("invalid size");
                    throw null;
                }
                if (size == 0) {
                    this.f10734d = 0;
                } else {
                    int i11 = size - 1;
                    while (true) {
                        i3 = this.f10734d;
                        if ((i11 >> i3) != 0) {
                            break;
                        }
                        this.f10734d = i3 - 5;
                        Object[] objArr2 = objArrS[0];
                        kotlin.jvm.internal.h.e(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrS = objArr2;
                    }
                    objArrP = p(objArrS, i11, i3);
                }
                this.f10736f = objArrP;
                this.f10737g = objArr;
                this.f10738h = size + iW2;
            }
            z10 = true;
        } else if (y(function2, iF, dVar) != iF) {
            z10 = true;
        }
        if (z10) {
            ((AbstractList) this).modCount++;
        }
        return z10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        ve.a.r(i3, size());
        return new h(this, i3);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        ve.a.r(i3, size());
        if (i3 == size()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iC = C();
        if (i3 >= iC) {
            g(obj, this.f10736f, i3 - iC);
            return;
        }
        d dVar = new d(null);
        Object[] objArr = this.f10736f;
        kotlin.jvm.internal.h.d(objArr);
        g(dVar.f10728a, f(objArr, this.f10734d, i3, obj, dVar), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        Collection collection2;
        f fVar;
        Object[] objArrN;
        ve.a.r(i3, size());
        if (i3 == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i10 = (i3 >> 5) << 5;
        int size = ((collection.size() + (size() - i10)) - 1) / 32;
        if (size == 0) {
            C();
            int i11 = i3 & 31;
            int size2 = ((collection.size() + i3) - 1) & 31;
            Object[] objArr = this.f10737g;
            Object[] objArrJ = j(objArr);
            p.i0(objArr, size2 + 1, objArrJ, i11, F());
            b(objArrJ, i11, collection.iterator());
            this.f10737g = objArrJ;
            this.f10738h = collection.size() + size();
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iF = F();
        int size3 = collection.size() + size();
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i3 >= C()) {
            objArrN = n();
            collection2 = collection;
            E(collection2, i3, this.f10737g, iF, objArr2, size, objArrN);
            fVar = this;
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            fVar = this;
            if (size3 > iF) {
                int i12 = size3 - iF;
                Object[] objArrK = k(fVar.f10737g, i12);
                fVar.e(collection2, i3, i12, objArr2, size, objArrK);
                objArr2 = objArr2;
                objArrN = objArrK;
            } else {
                Object[] objArr3 = fVar.f10737g;
                objArrN = n();
                int i13 = iF - size3;
                p.i0(objArr3, 0, objArrN, i13, iF);
                int i14 = 32 - i13;
                Object[] objArrK2 = k(fVar.f10737g, i14);
                int i15 = size - 1;
                objArr2[i15] = objArrK2;
                fVar.e(collection2, i3, i14, objArr2, i15, objArrK2);
                collection2 = collection2;
            }
        }
        fVar.f10736f = t(fVar.f10736f, i10, objArr2);
        fVar.f10737g = objArrN;
        fVar.f10738h = collection2.size() + size();
        return true;
    }
}
