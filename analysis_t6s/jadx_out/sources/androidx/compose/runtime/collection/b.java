package androidx.compose.runtime.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements List, p065ec.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10716b;
    public int c;

    public b(List list, int i3, int i10) {
        this.f10715a = list;
        this.f10716b = i3;
        this.c = i10;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i3 = this.c;
        this.c = i3 + 1;
        this.f10715a.add(i3, obj);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        this.f10715a.addAll(i3 + this.f10716b, collection);
        this.c = collection.size() + this.c;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i3 = this.c - 1;
        int i10 = this.f10716b;
        if (i10 <= i3) {
            while (true) {
                this.f10715a.remove(i3);
                if (i3 == i10) {
                    break;
                } else {
                    i3--;
                }
            }
        }
        this.c = i10;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i3 = this.c;
        for (int i10 = this.f10716b; i10 < i3; i10++) {
            if (h.b(this.f10715a.get(i10), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object get(int i3) {
        p078fc.b.k(i3, this);
        return this.f10715a.get(i3 + this.f10716b);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i3 = this.c;
        int i10 = this.f10716b;
        for (int i11 = i10; i11 < i3; i11++) {
            if (h.b(this.f10715a.get(i11), obj)) {
                return i11 - i10;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.c == this.f10716b;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(this, 0);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i3 = this.c - 1;
        int i10 = this.f10716b;
        if (i10 > i3) {
            return -1;
        }
        while (!h.b(this.f10715a.get(i3), obj)) {
            if (i3 == i10) {
                return -1;
            }
            i3--;
        }
        return i3 - i10;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new c(this, 0);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i3 = this.c;
        for (int i10 = this.f10716b; i10 < i3; i10++) {
            ?? r3 = this.f10715a;
            if (h.b(r3.get(i10), obj)) {
                r3.remove(i10);
                this.c--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i3 = this.c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i3 != this.c;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i3 = this.c;
        int i10 = i3 - 1;
        int i11 = this.f10716b;
        if (i11 <= i10) {
            while (true) {
                ?? r3 = this.f10715a;
                if (!collection.contains(r3.get(i10))) {
                    r3.remove(i10);
                    this.c--;
                }
                if (i10 == i11) {
                    break;
                }
                i10--;
            }
        }
        return i3 != this.c;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        p078fc.b.k(i3, this);
        return this.f10715a.set(i3 + this.f10716b, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.c - this.f10716b;
    }

    @Override // java.util.List
    public final List subList(int i3, int i10) {
        p078fc.b.l(this, i3, i10);
        return new b(this, i3, i10);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return g.a(this);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final void add(int i3, Object obj) {
        this.f10715a.add(i3 + this.f10716b, obj);
        this.c++;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        return new c(this, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return g.b(this, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.f10715a.addAll(this.c, collection);
        this.c = collection.size() + this.c;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object remove(int i3) {
        p078fc.b.k(i3, this);
        Object objRemove = this.f10715a.remove(i3 + this.f10716b);
        this.c--;
        return objRemove;
    }
}
