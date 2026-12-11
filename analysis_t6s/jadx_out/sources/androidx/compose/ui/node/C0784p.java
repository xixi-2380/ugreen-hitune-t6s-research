package androidx.compose.ui.node;

import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: renamed from: androidx.compose.ui.node.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0784p implements List, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f11741a = new Object[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f11742b = new long[16];
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11743d;

    public final long a() {
        long jA = E.a(Float.POSITIVE_INFINITY, false);
        int i3 = this.c + 1;
        int iA0 = kotlin.collections.t.a0(this);
        if (i3 <= iA0) {
            while (true) {
                long j = this.f11742b[i3];
                if (E.n(j, jA) < 0) {
                    jA = j;
                }
                if (Float.intBitsToFloat((int) (jA >> 32)) < CropImageView.DEFAULT_ASPECT_RATIO && ((int) (4294967295L & jA)) != 0) {
                    return jA;
                }
                if (i3 != iA0) {
                    i3++;
                }
            }
        }
        return jA;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i3, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void b(androidx.compose.ui.o oVar, float f10, boolean z10, p051dc.a aVar) {
        int i3 = this.c;
        int i10 = i3 + 1;
        this.c = i10;
        Object[] objArr = this.f11741a;
        if (i10 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f11741a = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.f11742b, length);
            kotlin.jvm.internal.h.f(jArrCopyOf, "copyOf(this, newSize)");
            this.f11742b = jArrCopyOf;
        }
        Object[] objArr2 = this.f11741a;
        int i11 = this.c;
        objArr2[i11] = oVar;
        this.f11742b[i11] = E.a(f10, z10);
        d();
        aVar.invoke();
        this.c = i3;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.c = -1;
        d();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof androidx.compose.ui.o) && indexOf((androidx.compose.ui.o) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((androidx.compose.ui.o) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void d() {
        int i3 = this.c + 1;
        int iA0 = kotlin.collections.t.a0(this);
        if (i3 <= iA0) {
            while (true) {
                this.f11741a[i3] = null;
                if (i3 == iA0) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        this.f11743d = this.c + 1;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        Object obj = this.f11741a[i3];
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (androidx.compose.ui.o) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof androidx.compose.ui.o)) {
            return -1;
        }
        androidx.compose.ui.o oVar = (androidx.compose.ui.o) obj;
        int iA0 = kotlin.collections.t.a0(this);
        if (iA0 >= 0) {
            int i3 = 0;
            while (!kotlin.jvm.internal.h.b(this.f11741a[i3], oVar)) {
                if (i3 != iA0) {
                    i3++;
                }
            }
            return i3;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f11743d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new androidx.compose.runtime.snapshots.v(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof androidx.compose.ui.o)) {
            return -1;
        }
        androidx.compose.ui.o oVar = (androidx.compose.ui.o) obj;
        for (int iA0 = kotlin.collections.t.a0(this); -1 < iA0; iA0--) {
            if (kotlin.jvm.internal.h.b(this.f11741a[iA0], oVar)) {
                return iA0;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new androidx.compose.runtime.snapshots.v(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i3, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f11743d;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i3, int i10) {
        return new C0783o(this, i3, i10);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        return new androidx.compose.runtime.snapshots.v(this, i3, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.g.b(this, objArr);
    }
}
