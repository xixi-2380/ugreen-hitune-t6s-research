package androidx.collection;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Collection, Set, p065ec.b, p065ec.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f8049a = p239t.a.f37711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f8050b = p239t.a.c;
    public int c;

    public g(int i3) {
        if (i3 > 0) {
            l.a(this, i3);
        }
    }

    public final Object a(int i3) {
        int i10 = this.c;
        Object[] objArr = this.f8050b;
        Object obj = objArr[i3];
        if (i10 <= 1) {
            clear();
            return obj;
        }
        int i11 = i10 - 1;
        int[] iArr = this.f8049a;
        if (iArr.length <= 8 || i10 >= iArr.length / 3) {
            if (i3 < i11) {
                int i12 = i3 + 1;
                kotlin.collections.p.f0(i3, i12, iArr, iArr, i10);
                Object[] objArr2 = this.f8050b;
                kotlin.collections.p.i0(objArr2, i3, objArr2, i12, i10);
            }
            this.f8050b[i11] = null;
        } else {
            int i13 = i10 > 8 ? i10 + (i10 >> 1) : 8;
            int[] iArr2 = new int[i13];
            this.f8049a = iArr2;
            this.f8050b = new Object[i13];
            if (i3 > 0) {
                kotlin.collections.p.j0(0, i3, iArr, iArr2, 6);
                kotlin.collections.p.l0(objArr, 0, this.f8050b, i3, 6);
            }
            if (i3 < i11) {
                int i14 = i3 + 1;
                kotlin.collections.p.f0(i3, i14, iArr, this.f8049a, i10);
                kotlin.collections.p.i0(objArr, i3, this.f8050b, i14, i10);
            }
        }
        if (i10 != this.c) {
            throw new ConcurrentModificationException();
        }
        this.c = i11;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i3;
        int iB;
        int i10 = this.c;
        if (obj == null) {
            iB = l.b(this, null, 0);
            i3 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i3 = iHashCode;
            iB = l.b(this, obj, iHashCode);
        }
        if (iB >= 0) {
            return false;
        }
        int i11 = ~iB;
        int[] iArr = this.f8049a;
        if (i10 >= iArr.length) {
            int i12 = 8;
            if (i10 >= 8) {
                i12 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i12 = 4;
            }
            Object[] objArr = this.f8050b;
            int[] iArr2 = new int[i12];
            this.f8049a = iArr2;
            this.f8050b = new Object[i12];
            if (i10 != this.c) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                kotlin.collections.p.j0(0, iArr.length, iArr, iArr2, 6);
                kotlin.collections.p.l0(objArr, 0, this.f8050b, objArr.length, 6);
            }
        }
        if (i11 < i10) {
            int[] iArr3 = this.f8049a;
            int i13 = i11 + 1;
            kotlin.collections.p.f0(i13, i11, iArr3, iArr3, i10);
            Object[] objArr2 = this.f8050b;
            kotlin.collections.p.i0(objArr2, i13, objArr2, i11, i10);
        }
        int i14 = this.c;
        if (i10 == i14) {
            int[] iArr4 = this.f8049a;
            if (i11 < iArr4.length) {
                iArr4[i11] = i3;
                this.f8050b[i11] = obj;
                this.c = i14 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        int size = elements.size() + this.c;
        int i3 = this.c;
        int[] iArr = this.f8049a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f8050b;
            int[] iArr2 = new int[size];
            this.f8049a = iArr2;
            this.f8050b = new Object[size];
            if (i3 > 0) {
                kotlin.collections.p.j0(0, i3, iArr, iArr2, 6);
                kotlin.collections.p.l0(objArr, 0, this.f8050b, this.c, 6);
            }
        }
        if (this.c != i3) {
            throw new ConcurrentModificationException();
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.c != 0) {
            this.f8049a = p239t.a.f37711a;
            this.f8050b = p239t.a.c;
            this.c = 0;
        }
        if (this.c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? l.b(this, null, 0) : l.b(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i3 = this.c;
            for (int i10 = 0; i10 < i3; i10++) {
                if (!((Set) obj).contains(this.f8050b[i10])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f8049a;
        int i3 = this.c;
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            i10 += iArr[i11];
        }
        return i10;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0366b(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iB = obj == null ? l.b(this, null, 0) : l.b(this, obj, obj.hashCode());
        if (iB < 0) {
            return false;
        }
        a(iB);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        Iterator it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        boolean z10 = false;
        for (int i3 = this.c - 1; -1 < i3; i3--) {
            if (!kotlin.collections.s.x0(this.f8050b[i3], elements)) {
                a(i3);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return kotlin.collections.p.n0(this.f8050b, 0, this.c);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.c * 14);
        sb2.append('{');
        int i3 = this.c;
        for (int i10 = 0; i10 < i3; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f8050b[i10];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.h.g(array, "array");
        int i3 = this.c;
        if (array.length < i3) {
            array = (Object[]) Array.newInstance(array.getClass().getComponentType(), i3);
        } else if (array.length > i3) {
            array[i3] = null;
        }
        kotlin.collections.p.i0(this.f8050b, 0, array, 0, this.c);
        return array;
    }
}
