package kotlin.collections;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends AbstractC1940j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f33856d = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f33858b = f33856d;
    public int c;

    public final void a(int i3, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f33858b.length;
        while (i3 < length && it.hasNext()) {
            this.f33858b[i3] = it.next();
            i3++;
        }
        int i10 = this.f33857a;
        for (int i11 = 0; i11 < i10 && it.hasNext(); i11++) {
            this.f33858b[i11] = it.next();
        }
        this.c = collection.size() + size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        registerModification();
        b(elements.size() + size());
        a(g(size() + this.f33857a), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        registerModification();
        b(size() + 1);
        int length = this.f33857a;
        if (length == 0) {
            Object[] objArr = this.f33858b;
            kotlin.jvm.internal.h.g(objArr, "<this>");
            length = objArr.length;
        }
        int i3 = length - 1;
        this.f33857a = i3;
        this.f33858b[i3] = obj;
        this.c = size() + 1;
    }

    public final void addLast(Object obj) {
        registerModification();
        b(size() + 1);
        this.f33858b[g(size() + this.f33857a)] = obj;
        this.c = size() + 1;
    }

    public final void b(int i3) {
        if (i3 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f33858b;
        if (i3 <= objArr.length) {
            return;
        }
        if (objArr == f33856d) {
            if (i3 < 10) {
                i3 = 10;
            }
            this.f33858b = new Object[i3];
            return;
        }
        C1933c c1933c = AbstractC1936f.Companion;
        int length = objArr.length;
        c1933c.getClass();
        Object[] objArr2 = new Object[C1933c.e(length, i3)];
        Object[] objArr3 = this.f33858b;
        p.i0(objArr3, 0, objArr2, this.f33857a, objArr3.length);
        Object[] objArr4 = this.f33858b;
        int length2 = objArr4.length;
        int i10 = this.f33857a;
        p.i0(objArr4, length2 - i10, objArr2, 0, i10);
        this.f33857a = 0;
        this.f33858b = objArr2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            registerModification();
            f(this.f33857a, g(size() + this.f33857a));
        }
        this.f33857a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i3) {
        Object[] objArr = this.f33858b;
        kotlin.jvm.internal.h.g(objArr, "<this>");
        if (i3 == objArr.length - 1) {
            return 0;
        }
        return i3 + 1;
    }

    public final int e(int i3) {
        return i3 < 0 ? i3 + this.f33858b.length : i3;
    }

    public final void f(int i3, int i10) {
        if (i3 < i10) {
            p.p0(i3, i10, null, this.f33858b);
            return;
        }
        Object[] objArr = this.f33858b;
        p.p0(i3, objArr.length, null, objArr);
        p.p0(0, i10, null, this.f33858b);
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f33858b[this.f33857a];
    }

    public final int g(int i3) {
        Object[] objArr = this.f33858b;
        return i3 >= objArr.length ? i3 - objArr.length : i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        C1933c c1933c = AbstractC1936f.Companion;
        int size = size();
        c1933c.getClass();
        C1933c.b(i3, size);
        return this.f33858b[g(this.f33857a + i3)];
    }

    @Override // kotlin.collections.AbstractC1940j
    /* JADX INFO: renamed from: getSize */
    public final int getLength() {
        return this.c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i3;
        int iG = g(size() + this.f33857a);
        int length = this.f33857a;
        if (length < iG) {
            while (length < iG) {
                if (kotlin.jvm.internal.h.b(obj, this.f33858b[length])) {
                    i3 = this.f33857a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iG) {
            return -1;
        }
        int length2 = this.f33858b.length;
        while (length < length2) {
            if (kotlin.jvm.internal.h.b(obj, this.f33858b[length])) {
                i3 = this.f33857a;
            } else {
                length++;
            }
        }
        for (int i10 = 0; i10 < iG; i10++) {
            if (kotlin.jvm.internal.h.b(obj, this.f33858b[i10])) {
                length = i10 + this.f33858b.length;
                i3 = this.f33857a;
            }
        }
        return -1;
        return length - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f33858b[g(t.a0(this) + this.f33857a)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i3;
        int iG = g(size() + this.f33857a);
        int i10 = this.f33857a;
        if (i10 < iG) {
            length = iG - 1;
            if (i10 <= length) {
                while (!kotlin.jvm.internal.h.b(obj, this.f33858b[length])) {
                    if (length != i10) {
                        length--;
                    }
                }
                i3 = this.f33857a;
                return length - i3;
            }
            return -1;
        }
        if (i10 > iG) {
            for (int i11 = iG - 1; -1 < i11; i11--) {
                if (kotlin.jvm.internal.h.b(obj, this.f33858b[i11])) {
                    length = i11 + this.f33858b.length;
                    i3 = this.f33857a;
                    return length - i3;
                }
            }
            Object[] objArr = this.f33858b;
            kotlin.jvm.internal.h.g(objArr, "<this>");
            length = objArr.length - 1;
            int i12 = this.f33857a;
            if (i12 <= length) {
                while (!kotlin.jvm.internal.h.b(obj, this.f33858b[length])) {
                    if (length != i12) {
                        length--;
                    }
                }
                i3 = this.f33857a;
                return length - i3;
            }
        }
        return -1;
    }

    public final void registerModification() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        int iG;
        kotlin.jvm.internal.h.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f33858b.length != 0) {
            int iG2 = g(size() + this.f33857a);
            int i3 = this.f33857a;
            if (i3 < iG2) {
                iG = i3;
                while (i3 < iG2) {
                    Object obj = this.f33858b[i3];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f33858b[iG] = obj;
                        iG++;
                    }
                    i3++;
                }
                p.p0(iG, iG2, null, this.f33858b);
            } else {
                int length = this.f33858b.length;
                boolean z11 = false;
                int i10 = i3;
                while (i3 < length) {
                    Object[] objArr = this.f33858b;
                    Object obj2 = objArr[i3];
                    objArr[i3] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f33858b[i10] = obj2;
                        i10++;
                    }
                    i3++;
                }
                iG = g(i10);
                for (int i11 = 0; i11 < iG2; i11++) {
                    Object[] objArr2 = this.f33858b;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f33858b[iG] = obj3;
                        iG = d(iG);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                registerModification();
                this.c = e(iG - this.f33857a);
            }
        }
        return z10;
    }

    @Override // kotlin.collections.AbstractC1940j
    public final Object removeAt(int i3) {
        C1933c c1933c = AbstractC1936f.Companion;
        int size = size();
        c1933c.getClass();
        C1933c.b(i3, size);
        if (i3 == t.a0(this)) {
            return removeLast();
        }
        if (i3 == 0) {
            return removeFirst();
        }
        registerModification();
        int iG = g(this.f33857a + i3);
        Object obj = this.f33858b[iG];
        if (i3 < (size() >> 1)) {
            int i10 = this.f33857a;
            if (iG >= i10) {
                Object[] objArr = this.f33858b;
                p.i0(objArr, i10 + 1, objArr, i10, iG);
            } else {
                Object[] objArr2 = this.f33858b;
                p.i0(objArr2, 1, objArr2, 0, iG);
                Object[] objArr3 = this.f33858b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i11 = this.f33857a;
                p.i0(objArr3, i11 + 1, objArr3, i11, objArr3.length - 1);
            }
            Object[] objArr4 = this.f33858b;
            int i12 = this.f33857a;
            objArr4[i12] = null;
            this.f33857a = d(i12);
        } else {
            int iG2 = g(t.a0(this) + this.f33857a);
            if (iG <= iG2) {
                Object[] objArr5 = this.f33858b;
                p.i0(objArr5, iG, objArr5, iG + 1, iG2 + 1);
            } else {
                Object[] objArr6 = this.f33858b;
                p.i0(objArr6, iG, objArr6, iG + 1, objArr6.length);
                Object[] objArr7 = this.f33858b;
                objArr7[objArr7.length - 1] = objArr7[0];
                p.i0(objArr7, 0, objArr7, 1, iG2 + 1);
            }
            this.f33858b[iG2] = null;
        }
        this.c = size() - 1;
        return obj;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        Object[] objArr = this.f33858b;
        int i3 = this.f33857a;
        Object obj = objArr[i3];
        objArr[i3] = null;
        this.f33857a = d(i3);
        this.c = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        int iG = g(t.a0(this) + this.f33857a);
        Object[] objArr = this.f33858b;
        Object obj = objArr[iG];
        objArr[iG] = null;
        this.c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i3, int i10) {
        C1933c c1933c = AbstractC1936f.Companion;
        int size = size();
        c1933c.getClass();
        C1933c.d(i3, i10, size);
        int i11 = i10 - i3;
        if (i11 == 0) {
            return;
        }
        if (i11 == size()) {
            clear();
            return;
        }
        if (i11 == 1) {
            remove(i3);
            return;
        }
        registerModification();
        if (i3 < size() - i10) {
            int iG = g((i3 - 1) + this.f33857a);
            int iG2 = g((i10 - 1) + this.f33857a);
            while (i3 > 0) {
                int i12 = iG + 1;
                int iMin = Math.min(i3, Math.min(i12, iG2 + 1));
                Object[] objArr = this.f33858b;
                int i13 = iG2 - iMin;
                int i14 = iG - iMin;
                p.i0(objArr, i13 + 1, objArr, i14 + 1, i12);
                iG = e(i14);
                iG2 = e(i13);
                i3 -= iMin;
            }
            int iG3 = g(this.f33857a + i11);
            f(this.f33857a, iG3);
            this.f33857a = iG3;
        } else {
            int iG4 = g(this.f33857a + i10);
            int iG5 = g(this.f33857a + i3);
            int size2 = size();
            while (true) {
                size2 -= i10;
                if (size2 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f33858b;
                i10 = Math.min(size2, Math.min(objArr2.length - iG4, objArr2.length - iG5));
                Object[] objArr3 = this.f33858b;
                int i15 = iG4 + i10;
                p.i0(objArr3, iG5, objArr3, iG4, i15);
                iG4 = g(i15);
                iG5 = g(iG5 + i10);
            }
            int iG6 = g(size() + this.f33857a);
            f(e(iG6 - i11), iG6);
        }
        this.c = size() - i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int iG;
        kotlin.jvm.internal.h.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f33858b.length != 0) {
            int iG2 = g(size() + this.f33857a);
            int i3 = this.f33857a;
            if (i3 < iG2) {
                iG = i3;
                while (i3 < iG2) {
                    Object obj = this.f33858b[i3];
                    if (elements.contains(obj)) {
                        this.f33858b[iG] = obj;
                        iG++;
                    } else {
                        z10 = true;
                    }
                    i3++;
                }
                p.p0(iG, iG2, null, this.f33858b);
            } else {
                int length = this.f33858b.length;
                boolean z11 = false;
                int i10 = i3;
                while (i3 < length) {
                    Object[] objArr = this.f33858b;
                    Object obj2 = objArr[i3];
                    objArr[i3] = null;
                    if (elements.contains(obj2)) {
                        this.f33858b[i10] = obj2;
                        i10++;
                    } else {
                        z11 = true;
                    }
                    i3++;
                }
                iG = g(i10);
                for (int i11 = 0; i11 < iG2; i11++) {
                    Object[] objArr2 = this.f33858b;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (elements.contains(obj3)) {
                        this.f33858b[iG] = obj3;
                        iG = d(iG);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                registerModification();
                this.c = e(iG - this.f33857a);
            }
        }
        return z10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        C1933c c1933c = AbstractC1936f.Companion;
        int size = size();
        c1933c.getClass();
        C1933c.b(i3, size);
        int iG = g(this.f33857a + i3);
        Object[] objArr = this.f33858b;
        Object obj2 = objArr[iG];
        objArr[iG] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.h.g(array, "array");
        if (array.length < size()) {
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), size());
            kotlin.jvm.internal.h.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) objNewInstance;
        }
        int iG = g(size() + this.f33857a);
        int i3 = this.f33857a;
        if (i3 < iG) {
            p.l0(this.f33858b, i3, array, iG, 2);
        } else if (!isEmpty()) {
            Object[] objArr = this.f33858b;
            p.i0(objArr, 0, array, this.f33857a, objArr.length);
            Object[] objArr2 = this.f33858b;
            p.i0(objArr2, objArr2.length - this.f33857a, array, 0, iG);
        }
        int size = size();
        if (size < array.length) {
            array[size] = null;
        }
        return array;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int length;
        C1933c c1933c = AbstractC1936f.Companion;
        int size = size();
        c1933c.getClass();
        C1933c.c(i3, size);
        if (i3 == size()) {
            addLast(obj);
            return;
        }
        if (i3 == 0) {
            addFirst(obj);
            return;
        }
        registerModification();
        b(size() + 1);
        int iG = g(this.f33857a + i3);
        if (i3 < ((size() + 1) >> 1)) {
            if (iG == 0) {
                Object[] objArr = this.f33858b;
                kotlin.jvm.internal.h.g(objArr, "<this>");
                iG = objArr.length;
            }
            int i10 = iG - 1;
            int i11 = this.f33857a;
            if (i11 == 0) {
                Object[] objArr2 = this.f33858b;
                kotlin.jvm.internal.h.g(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i11 - 1;
            }
            int i12 = this.f33857a;
            if (i10 >= i12) {
                Object[] objArr3 = this.f33858b;
                objArr3[length] = objArr3[i12];
                p.i0(objArr3, i12, objArr3, i12 + 1, i10 + 1);
            } else {
                Object[] objArr4 = this.f33858b;
                p.i0(objArr4, i12 - 1, objArr4, i12, objArr4.length);
                Object[] objArr5 = this.f33858b;
                objArr5[objArr5.length - 1] = objArr5[0];
                p.i0(objArr5, 0, objArr5, 1, i10 + 1);
            }
            this.f33858b[i10] = obj;
            this.f33857a = length;
        } else {
            int iG2 = g(size() + this.f33857a);
            if (iG < iG2) {
                Object[] objArr6 = this.f33858b;
                p.i0(objArr6, iG + 1, objArr6, iG, iG2);
            } else {
                Object[] objArr7 = this.f33858b;
                p.i0(objArr7, 1, objArr7, 0, iG2);
                Object[] objArr8 = this.f33858b;
                objArr8[0] = objArr8[objArr8.length - 1];
                p.i0(objArr8, iG + 1, objArr8, iG, objArr8.length - 1);
            }
            this.f33858b[iG] = obj;
        }
        this.c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        C1933c c1933c = AbstractC1936f.Companion;
        int size = size();
        c1933c.getClass();
        C1933c.c(i3, size);
        if (elements.isEmpty()) {
            return false;
        }
        if (i3 == size()) {
            return addAll(elements);
        }
        registerModification();
        b(elements.size() + size());
        int iG = g(size() + this.f33857a);
        int iG2 = g(this.f33857a + i3);
        int size2 = elements.size();
        if (i3 < ((size() + 1) >> 1)) {
            int i10 = this.f33857a;
            int length = i10 - size2;
            if (iG2 < i10) {
                Object[] objArr = this.f33858b;
                p.i0(objArr, length, objArr, i10, objArr.length);
                if (size2 >= iG2) {
                    Object[] objArr2 = this.f33858b;
                    p.i0(objArr2, objArr2.length - size2, objArr2, 0, iG2);
                } else {
                    Object[] objArr3 = this.f33858b;
                    p.i0(objArr3, objArr3.length - size2, objArr3, 0, size2);
                    Object[] objArr4 = this.f33858b;
                    p.i0(objArr4, 0, objArr4, size2, iG2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f33858b;
                p.i0(objArr5, length, objArr5, i10, iG2);
            } else {
                Object[] objArr6 = this.f33858b;
                length += objArr6.length;
                int i11 = iG2 - i10;
                int length2 = objArr6.length - length;
                if (length2 >= i11) {
                    p.i0(objArr6, length, objArr6, i10, iG2);
                } else {
                    p.i0(objArr6, length, objArr6, i10, i10 + length2);
                    Object[] objArr7 = this.f33858b;
                    p.i0(objArr7, 0, objArr7, this.f33857a + length2, iG2);
                }
            }
            this.f33857a = length;
            a(e(iG2 - size2), elements);
            return true;
        }
        int i12 = iG2 + size2;
        if (iG2 < iG) {
            int i13 = size2 + iG;
            Object[] objArr8 = this.f33858b;
            if (i13 <= objArr8.length) {
                p.i0(objArr8, i12, objArr8, iG2, iG);
            } else if (i12 >= objArr8.length) {
                p.i0(objArr8, i12 - objArr8.length, objArr8, iG2, iG);
            } else {
                int length3 = iG - (i13 - objArr8.length);
                p.i0(objArr8, 0, objArr8, length3, iG);
                Object[] objArr9 = this.f33858b;
                p.i0(objArr9, i12, objArr9, iG2, length3);
            }
        } else {
            Object[] objArr10 = this.f33858b;
            p.i0(objArr10, size2, objArr10, 0, iG);
            Object[] objArr11 = this.f33858b;
            if (i12 >= objArr11.length) {
                p.i0(objArr11, i12 - objArr11.length, objArr11, iG2, objArr11.length);
            } else {
                p.i0(objArr11, 0, objArr11, objArr11.length - size2, objArr11.length);
                Object[] objArr12 = this.f33858b;
                p.i0(objArr12, i12, objArr12, iG2, objArr12.length - size2);
            }
        }
        a(iG2, elements);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
