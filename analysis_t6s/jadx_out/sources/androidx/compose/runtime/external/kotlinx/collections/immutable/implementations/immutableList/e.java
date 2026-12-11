package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.C0663c;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f10729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f10730b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10731d;

    public e(Object[] objArr, Object[] objArr2, int i3, int i10) {
        this.f10729a = objArr;
        this.f10730b = objArr2;
        this.c = i3;
        this.f10731d = i10;
        if (size() > 32) {
            size();
            size();
            int length = objArr2.length;
        } else {
            C0663c.T("Trie-based persistent vector should have at least 33 elements, got " + size());
            throw null;
        }
    }

    public static Object[] j(Object[] objArr, int i3, int i10, Object obj, d dVar) {
        Object[] objArrCopyOf;
        int iF = p095h3.d.F(i10, i3);
        if (i3 == 0) {
            if (iF == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            }
            p.i0(objArr, iF + 1, objArrCopyOf, iF, 31);
            dVar.f10728a = objArr[31];
            objArrCopyOf[iF] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        kotlin.jvm.internal.h.f(objArrCopyOf2, "copyOf(this, newSize)");
        int i11 = i3 - 5;
        Object obj2 = objArr[iF];
        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iF] = j((Object[]) obj2, i11, i10, obj, dVar);
        while (true) {
            iF++;
            if (iF >= 32 || objArrCopyOf2[iF] == null) {
                break;
            }
            Object obj3 = objArr[iF];
            kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iF] = j((Object[]) obj3, i11, 0, dVar.f10728a, dVar);
        }
        return objArrCopyOf2;
    }

    public static Object[] n(Object[] objArr, int i3, int i10, d dVar) {
        Object[] objArrN;
        int iF = p095h3.d.F(i10, i3);
        if (i3 == 5) {
            dVar.f10728a = objArr[iF];
            objArrN = null;
        } else {
            Object obj = objArr[iF];
            kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrN = n((Object[]) obj, i3 - 5, i10, dVar);
        }
        if (objArrN == null && iF == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iF] = objArrN;
        return objArrCopyOf;
    }

    public static Object[] t(int i3, int i10, Object obj, Object[] objArr) {
        int iF = p095h3.d.F(i10, i3);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
        if (i3 == 0) {
            objArrCopyOf[iF] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iF];
        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iF] = t(i3 - 5, i10, obj, (Object[]) obj2);
        return objArrCopyOf;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final b a(int i3, Object obj) {
        ve.a.r(i3, size());
        if (i3 == size()) {
            return b(obj);
        }
        int iS = s();
        Object[] objArr = this.f10729a;
        if (i3 >= iS) {
            return k(obj, objArr, i3 - iS);
        }
        d dVar = new d(null);
        return k(dVar.f10728a, j(objArr, this.f10731d, i3, obj, dVar), 0);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final b b(Object obj) {
        int size = size() - s();
        Object[] objArr = this.f10729a;
        Object[] objArr2 = this.f10730b;
        if (size >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return o(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[size] = obj;
        return new e(objArr, objArrCopyOf, size() + 1, this.f10731d);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final f e() {
        return new f(this, this.f10729a, this.f10730b, this.f10731d);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final b g(Function1 function1) {
        f fVar = new f(this, this.f10729a, this.f10730b, this.f10731d);
        fVar.z(function1);
        return fVar.a();
    }

    @Override // java.util.List
    public final Object get(int i3) {
        Object[] objArr;
        ve.a.q(i3, size());
        if (s() <= i3) {
            objArr = this.f10730b;
        } else {
            objArr = this.f10729a;
            for (int i10 = this.f10731d; i10 > 0; i10 -= 5) {
                Object obj = objArr[p095h3.d.F(i3, i10)];
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i3 & 31];
    }

    @Override // kotlin.collections.AbstractC1931a
    public final int getSize() {
        return this.c;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final b h(int i3) {
        ve.a.q(i3, size());
        int iS = s();
        Object[] objArr = this.f10729a;
        int i10 = this.f10731d;
        return i3 >= iS ? r(objArr, iS, i10, i3 - iS) : r(q(objArr, i10, i3, new d(this.f10730b[0])), iS, i10, 0);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final b i(int i3, Object obj) {
        ve.a.q(i3, size());
        int iS = s();
        Object[] objArr = this.f10729a;
        Object[] objArr2 = this.f10730b;
        int i10 = this.f10731d;
        if (iS > i3) {
            return new e(t(i10, i3, obj, objArr), objArr2, size(), i10);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i3 & 31] = obj;
        return new e(objArr, objArrCopyOf, size(), i10);
    }

    public final e k(Object obj, Object[] objArr, int i3) {
        int size = size() - s();
        Object[] objArr2 = this.f10730b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
        if (size < 32) {
            p.i0(objArr2, i3 + 1, objArrCopyOf, i3, size);
            objArrCopyOf[i3] = obj;
            return new e(objArr, objArrCopyOf, size() + 1, this.f10731d);
        }
        Object obj2 = objArr2[31];
        p.i0(objArr2, i3 + 1, objArrCopyOf, i3, size - 1);
        objArrCopyOf[i3] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return o(objArr, objArrCopyOf, objArr3);
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.List
    public final ListIterator listIterator(int i3) {
        ve.a.r(i3, size());
        return new g(this.f10729a, i3, this.f10730b, size(), (this.f10731d / 5) + 1);
    }

    public final e o(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i3 = this.f10731d;
        if (size <= (1 << i3)) {
            return new e(p(objArr, objArr2, i3), objArr3, size() + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i10 = i3 + 5;
        return new e(p(objArr4, objArr2, i10), objArr3, size() + 1, i10);
    }

    public final Object[] p(Object[] objArr, Object[] objArr2, int i3) {
        Object[] objArrCopyOf;
        int iF = p095h3.d.F(size() - 1, i3);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i3 == 5) {
            objArrCopyOf[iF] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iF] = p((Object[]) objArrCopyOf[iF], objArr2, i3 - 5);
        return objArrCopyOf;
    }

    public final Object[] q(Object[] objArr, int i3, int i10, d dVar) {
        Object[] objArrCopyOf;
        int iF = p095h3.d.F(i10, i3);
        if (i3 == 0) {
            if (iF == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            }
            p.i0(objArr, iF, objArrCopyOf, iF + 1, 32);
            objArrCopyOf[31] = dVar.f10728a;
            dVar.f10728a = objArr[iF];
            return objArrCopyOf;
        }
        int iF2 = objArr[31] == null ? p095h3.d.F(s() - 1, i3) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        kotlin.jvm.internal.h.f(objArrCopyOf2, "copyOf(this, newSize)");
        int i11 = i3 - 5;
        int i12 = iF + 1;
        if (i12 <= iF2) {
            while (true) {
                Object obj = objArrCopyOf2[iF2];
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iF2] = q((Object[]) obj, i11, 0, dVar);
                if (iF2 == i12) {
                    break;
                }
                iF2--;
            }
        }
        Object obj2 = objArrCopyOf2[iF];
        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iF] = q((Object[]) obj2, i11, i10, dVar);
        return objArrCopyOf2;
    }

    public final b r(Object[] objArr, int i3, int i10, int i11) {
        int size = size() - i3;
        if (size != 1) {
            Object[] objArr2 = this.f10730b;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            int i12 = size - 1;
            if (i11 < i12) {
                p.i0(objArr2, i11, objArrCopyOf, i11 + 1, size);
            }
            objArrCopyOf[i12] = null;
            return new e(objArr, objArrCopyOf, (i3 + size) - 1, i10);
        }
        if (i10 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                kotlin.jvm.internal.h.f(objArr, "copyOf(this, newSize)");
            }
            return new i(objArr);
        }
        d dVar = new d(null);
        Object[] objArrN = n(objArr, i10, i3 - 1, dVar);
        kotlin.jvm.internal.h.d(objArrN);
        Object obj = dVar.f10728a;
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (objArrN[1] != null) {
            return new e(objArrN, objArr3, i3, i10);
        }
        Object obj2 = objArrN[0];
        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new e((Object[]) obj2, objArr3, i3, i10 - 5);
    }

    public final int s() {
        return (size() - 1) & (-32);
    }
}
