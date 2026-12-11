package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.common.collect.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1264q extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Collection f21942b;
    public final C1264q c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Collection f21943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f21944e;

    public C1264q(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, Collection collection, C1264q c1264q) {
        this.f21944e = abstractMapBasedMultimap;
        this.f21941a = obj;
        this.f21942b = collection;
        this.c = c1264q;
        this.f21943d = c1264q == null ? null : c1264q.f21942b;
    }

    public final void a() {
        C1264q c1264q = this.c;
        if (c1264q != null) {
            c1264q.a();
        } else {
            this.f21944e.map.put(this.f21941a, this.f21942b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        b();
        boolean zIsEmpty = this.f21942b.isEmpty();
        boolean zAdd = this.f21942b.add(obj);
        if (zAdd) {
            AbstractMapBasedMultimap.access$208(this.f21944e);
            if (zIsEmpty) {
                a();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f21942b.addAll(collection);
        if (zAddAll) {
            AbstractMapBasedMultimap.access$212(this.f21944e, this.f21942b.size() - size);
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    public final void b() {
        Collection collection;
        C1264q c1264q = this.c;
        if (c1264q != null) {
            c1264q.b();
            if (c1264q.f21942b != this.f21943d) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f21942b.isEmpty() || (collection = (Collection) this.f21944e.map.get(this.f21941a)) == null) {
                return;
            }
            this.f21942b = collection;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f21942b.clear();
        AbstractMapBasedMultimap.access$220(this.f21944e, size);
        d();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        b();
        return this.f21942b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        b();
        return this.f21942b.containsAll(collection);
    }

    public final void d() {
        C1264q c1264q = this.c;
        if (c1264q != null) {
            c1264q.d();
        } else if (this.f21942b.isEmpty()) {
            this.f21944e.map.remove(this.f21941a);
        }
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.f21942b.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        b();
        return this.f21942b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        b();
        return new C1224i(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        b();
        boolean zRemove = this.f21942b.remove(obj);
        if (zRemove) {
            AbstractMapBasedMultimap.access$210(this.f21944e);
            d();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f21942b.removeAll(collection);
        if (zRemoveAll) {
            AbstractMapBasedMultimap.access$212(this.f21944e, this.f21942b.size() - size);
            d();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f21942b.retainAll(collection);
        if (zRetainAll) {
            AbstractMapBasedMultimap.access$212(this.f21944e, this.f21942b.size() - size);
            d();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        b();
        return this.f21942b.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.f21942b.toString();
    }
}
