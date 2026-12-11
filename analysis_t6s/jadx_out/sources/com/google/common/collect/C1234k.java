package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1234k extends G3 {
    public final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21900d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1234k(I3 i3) {
        super(i3);
        this.f21900d = i3;
    }

    @Override // com.google.common.collect.G3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.c) {
            case 0:
                AbstractC1187a2.s(iterator());
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // com.google.common.collect.G3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.c) {
            case 1:
                I3 i3 = (I3) this.f21900d;
                return i3.f21680e.contains(obj, i3.f21679d);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.c) {
            case 0:
                return ((Map) this.f21671b).keySet().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        switch (this.c) {
            case 0:
                return this == obj || ((Map) this.f21671b).keySet().equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.c) {
            case 0:
                return ((Map) this.f21671b).keySet().hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // com.google.common.collect.G3, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.c) {
            case 0:
                return new C1224i(this, ((Map) this.f21671b).entrySet().iterator());
            default:
                return super.iterator();
        }
    }

    @Override // com.google.common.collect.G3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int size;
        switch (this.c) {
            case 0:
                Collection collection = (Collection) ((Map) this.f21671b).remove(obj);
                if (collection != null) {
                    size = collection.size();
                    collection.clear();
                    AbstractMapBasedMultimap.access$220((AbstractMapBasedMultimap) this.f21900d, size);
                } else {
                    size = 0;
                }
                return size > 0;
            default:
                I3 i3 = (I3) this.f21900d;
                return i3.f21680e.remove(obj, i3.f21679d) != null;
        }
    }

    @Override // com.google.common.collect.G3, com.google.common.collect.AbstractC1312z3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.c) {
            case 1:
                return ((I3) this.f21900d).d(com.google.common.base.y.t(com.google.common.base.y.z(com.google.common.base.y.x(collection)), Maps$EntryFunction.KEY));
            default:
                return super.retainAll(collection);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1234k(AbstractMapBasedMultimap abstractMapBasedMultimap, Map map) {
        super(map);
        this.f21900d = abstractMapBasedMultimap;
    }
}
