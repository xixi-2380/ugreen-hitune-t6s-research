package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f10743b = new i(new Object[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f10744a;

    public i(Object[] objArr) {
        this.f10744a = objArr;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final b a(int i3, Object obj) {
        ve.a.r(i3, size());
        if (i3 == size()) {
            return b(obj);
        }
        int size = size();
        Object[] objArr = this.f10744a;
        if (size < 32) {
            Object[] objArr2 = new Object[size() + 1];
            p.l0(objArr, 0, objArr2, i3, 6);
            p.i0(objArr, i3 + 1, objArr2, i3, size());
            objArr2[i3] = obj;
            return new i(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, size)");
        p.i0(objArr, i3 + 1, objArrCopyOf, i3, size() - 1);
        objArrCopyOf[i3] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new e(objArrCopyOf, objArr3, size() + 1, 0);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final b b(Object obj) {
        int size = size();
        Object[] objArr = this.f10744a;
        if (size >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new e(objArr, objArr2, size() + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[size()] = obj;
        return new i(objArrCopyOf);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final b d(Collection collection) {
        if (collection.size() + size() > 32) {
            f fVarE = e();
            fVarE.addAll(collection);
            return fVarE.a();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f10744a, collection.size() + size());
        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[size] = it.next();
            size++;
        }
        return new i(objArrCopyOf);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final f e() {
        return new f(this, null, this.f10744a, 0);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final b g(Function1 function1) {
        int size = size();
        int size2 = size();
        Object[] objArr = this.f10744a;
        Object[] objArrCopyOf = objArr;
        boolean z10 = false;
        for (int i3 = 0; i3 < size2; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z10) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, size)");
                    z10 = true;
                    size = i3;
                }
            } else if (z10) {
                objArrCopyOf[size] = obj;
                size++;
            }
        }
        if (size == size()) {
            return this;
        }
        return size == 0 ? f10743b : new i(p.n0(objArrCopyOf, 0, size));
    }

    @Override // java.util.List
    public final Object get(int i3) {
        ve.a.q(i3, size());
        return this.f10744a[i3];
    }

    @Override // kotlin.collections.AbstractC1931a
    public final int getSize() {
        return this.f10744a.length;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final b h(int i3) {
        ve.a.q(i3, size());
        if (size() == 1) {
            return f10743b;
        }
        int size = size() - 1;
        Object[] objArr = this.f10744a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, size);
        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
        p.i0(objArr, i3, objArrCopyOf, i3 + 1, size());
        return new i(objArrCopyOf);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b
    public final b i(int i3, Object obj) {
        ve.a.q(i3, size());
        Object[] objArr = this.f10744a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i3] = obj;
        return new i(objArrCopyOf);
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.List
    public final int indexOf(Object obj) {
        return p.A0(this.f10744a, obj);
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f10744a;
        kotlin.jvm.internal.h.g(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i3 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i3 >= 0) {
                        length = i3;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i10 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i10 < 0) {
                        break;
                    }
                    length2 = i10;
                }
            }
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.List
    public final ListIterator listIterator(int i3) {
        ve.a.r(i3, size());
        return new c(this.f10744a, i3, size());
    }
}
