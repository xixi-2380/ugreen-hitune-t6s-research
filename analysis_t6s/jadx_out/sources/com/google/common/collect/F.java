package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class F extends G0 implements NavigableMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient AbstractC1253n3 f21659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient C1219h f21660b;
    public transient M2 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ G f21661d;

    public F(G g3) {
        this.f21661d = g3;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return this.f21661d.floorEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return this.f21661d.floorKey(obj);
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        AbstractC1253n3 abstractC1253n3 = this.f21659a;
        if (abstractC1253n3 != null) {
            return abstractC1253n3;
        }
        Comparator comparator = this.f21661d.comparator();
        if (comparator == null) {
            comparator = AbstractC1253n3.natural();
        }
        AbstractC1253n3 abstractC1253n3Reverse = AbstractC1253n3.from(comparator).reverse();
        this.f21659a = abstractC1253n3Reverse;
        return abstractC1253n3Reverse;
    }

    @Override // com.google.common.collect.K0
    public final Object delegate() {
        return this.f21661d;
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        G g3 = this.f21661d;
        g3.getClass();
        return new M2(g3);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        return this.f21661d;
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public final Set entrySet() {
        C1219h c1219h = this.f21660b;
        if (c1219h != null) {
            return c1219h;
        }
        C1219h c1219h2 = new C1219h(this, 1);
        this.f21660b = c1219h2;
        return c1219h2;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        return this.f21661d.lastEntry();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.f21661d.lastKey();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return this.f21661d.ceilingEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return this.f21661d.ceilingKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z10) {
        return this.f21661d.tailMap(obj, z10).descendingMap();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return this.f21661d.lowerEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return this.f21661d.lowerKey(obj);
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public final Set keySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        return this.f21661d.firstEntry();
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.f21661d.firstKey();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return this.f21661d.higherEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return this.f21661d.higherKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        M2 m2 = this.c;
        if (m2 != null) {
            return m2;
        }
        M2 m3 = new M2(this);
        this.c = m3;
        return m3;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        return this.f21661d.pollLastEntry();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        return this.f21661d.pollFirstEntry();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z10, Object obj2, boolean z11) {
        return this.f21661d.subMap(obj2, z11, obj, z10).descendingMap();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z10) {
        return this.f21661d.headMap(obj, z10).descendingMap();
    }

    @Override // com.google.common.collect.K0
    public final String toString() {
        return standardToString();
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public final Collection values() {
        return new C1245m0(this);
    }

    @Override // com.google.common.collect.G0, com.google.common.collect.K0
    public final Map delegate() {
        return this.f21661d;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }
}
