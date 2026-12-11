package androidx.compose.runtime.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements List, p065ec.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f10714a;

    public a(d dVar) {
        this.f10714a = dVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f10714a.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        d dVar = this.f10714a;
        return dVar.d(dVar.c, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f10714a.f();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f10714a.g(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        d dVar = this.f10714a;
        dVar.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!dVar.g(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        p078fc.b.k(i3, this);
        return this.f10714a.f10719a[i3];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f10714a.i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f10714a.j();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(this, 0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        d dVar = this.f10714a;
        int i3 = dVar.c;
        if (i3 <= 0) {
            return -1;
        }
        int i10 = i3 - 1;
        Object[] objArr = dVar.f10719a;
        while (!h.b(obj, objArr[i10])) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
        }
        return i10;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new c(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f10714a.l(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        d dVar = this.f10714a;
        dVar.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i3 = dVar.c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            dVar.l(it.next());
        }
        return i3 != dVar.c;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        d dVar = this.f10714a;
        int i3 = dVar.c;
        for (int i10 = i3 - 1; -1 < i10; i10--) {
            if (!collection.contains(dVar.f10719a[i10])) {
                dVar.m(i10);
            }
        }
        return i3 != dVar.c;
    }

    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        p078fc.b.k(i3, this);
        return this.f10714a.o(i3, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f10714a.c;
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

    @Override // java.util.List
    public final void add(int i3, Object obj) {
        this.f10714a.a(i3, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        return new c(this, i3);
    }

    @Override // java.util.List
    public final Object remove(int i3) {
        p078fc.b.k(i3, this);
        return this.f10714a.m(i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return g.b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        return this.f10714a.d(i3, collection);
    }
}
