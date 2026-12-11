package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1229j extends S2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Map f21884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f21885e;

    public C1229j(AbstractMapBasedMultimap abstractMapBasedMultimap, Map map) {
        this.f21885e = abstractMapBasedMultimap;
        this.f21884d = map;
    }

    @Override // com.google.common.collect.S2
    public final Set a() {
        return new C1219h(this, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.f21885e;
        if (this.f21884d == abstractMapBasedMultimap.map) {
            abstractMapBasedMultimap.clear();
        } else {
            AbstractC1187a2.s(new C1224i(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return AbstractC1187a2.Z(obj, this.f21884d);
    }

    public final Map.Entry d(Map.Entry entry) {
        Object key = entry.getKey();
        return new ImmutableEntry(key, this.f21885e.wrapCollection(key, (Collection) entry.getValue()));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f21884d.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Collection collection = (Collection) AbstractC1187a2.a0(obj, this.f21884d);
        if (collection == null) {
            return null;
        }
        return this.f21885e.wrapCollection(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f21884d.hashCode();
    }

    @Override // com.google.common.collect.S2, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public Set keySet() {
        return this.f21885e.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f21884d.remove(obj);
        if (collection == null) {
            return null;
        }
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.f21885e;
        Collection collectionCreateCollection = abstractMapBasedMultimap.createCollection();
        collectionCreateCollection.addAll(collection);
        AbstractMapBasedMultimap.access$220(abstractMapBasedMultimap, collection.size());
        collection.clear();
        return collectionCreateCollection;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f21884d.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f21884d.toString();
    }
}
