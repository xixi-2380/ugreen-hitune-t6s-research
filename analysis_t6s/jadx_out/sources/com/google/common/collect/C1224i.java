package com.google.common.collect;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1224i implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f21877b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f21878d;

    public C1224i(StandardTable standardTable) {
        this.f21876a = 3;
        this.f21877b = standardTable.backingMap.entrySet().iterator();
        this.f21878d = Iterators$EmptyModifiableIterator.INSTANCE;
    }

    public void a() {
        C1264q c1264q = (C1264q) this.f21878d;
        c1264q.b();
        if (c1264q.f21942b != ((Collection) this.c)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f21876a) {
            case 0:
                return this.f21877b.hasNext();
            case 1:
                return this.f21877b.hasNext();
            case 2:
                a();
                return this.f21877b.hasNext();
            default:
                return this.f21877b.hasNext() || ((Iterator) this.f21878d).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f21876a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f21877b.next();
                this.c = (Collection) entry.getValue();
                return ((C1229j) this.f21878d).d(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f21877b.next();
                this.c = entry2;
                return entry2.getKey();
            case 2:
                a();
                return this.f21877b.next();
            default:
                if (!((Iterator) this.f21878d).hasNext()) {
                    Map.Entry entry3 = (Map.Entry) this.f21877b.next();
                    this.c = entry3;
                    this.f21878d = ((Map) entry3.getValue()).entrySet().iterator();
                }
                Objects.requireNonNull((Map.Entry) this.c);
                Map.Entry entry4 = (Map.Entry) ((Iterator) this.f21878d).next();
                return new Tables$ImmutableCell(((Map.Entry) this.c).getKey(), entry4.getKey(), entry4.getValue());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f21876a) {
            case 0:
                com.google.common.base.y.q("no calls to next() since the last call to remove()", ((Collection) this.c) != null);
                this.f21877b.remove();
                AbstractMapBasedMultimap.access$220(((C1229j) this.f21878d).f21885e, ((Collection) this.c).size());
                ((Collection) this.c).clear();
                this.c = null;
                break;
            case 1:
                com.google.common.base.y.q("no calls to next() since the last call to remove()", ((Map.Entry) this.c) != null);
                Collection collection = (Collection) ((Map.Entry) this.c).getValue();
                this.f21877b.remove();
                AbstractMapBasedMultimap.access$220((AbstractMapBasedMultimap) ((C1234k) this.f21878d).f21900d, collection.size());
                collection.clear();
                this.c = null;
                break;
            case 2:
                this.f21877b.remove();
                C1264q c1264q = (C1264q) this.f21878d;
                AbstractMapBasedMultimap.access$210(c1264q.f21944e);
                c1264q.d();
                break;
            default:
                ((Iterator) this.f21878d).remove();
                Map.Entry entry = (Map.Entry) this.c;
                Objects.requireNonNull(entry);
                if (((Map) entry.getValue()).isEmpty()) {
                    this.f21877b.remove();
                    this.c = null;
                }
                break;
        }
    }

    public C1224i(C1264q c1264q) {
        this.f21876a = 2;
        this.f21878d = c1264q;
        Collection collection = c1264q.f21942b;
        this.c = collection;
        this.f21877b = AbstractMapBasedMultimap.iteratorOrListIterator(collection);
    }

    public C1224i(C1264q c1264q, Iterator it) {
        this.f21876a = 2;
        this.f21878d = c1264q;
        this.c = c1264q.f21942b;
        this.f21877b = it;
    }

    public C1224i(C1234k c1234k, Iterator it) {
        this.f21876a = 1;
        this.f21877b = it;
        this.f21878d = c1234k;
    }

    public C1224i(C1229j c1229j) {
        this.f21876a = 0;
        this.f21878d = c1229j;
        this.f21877b = c1229j.f21884d.entrySet().iterator();
    }
}
