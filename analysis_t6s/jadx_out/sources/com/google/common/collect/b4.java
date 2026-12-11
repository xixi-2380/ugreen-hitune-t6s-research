package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b4 extends N3 implements SortedMap {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f21807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f21808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient SortedMap f21809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TreeBasedTable f21810g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(TreeBasedTable treeBasedTable, Object obj, Object obj2, Object obj3) {
        super(treeBasedTable, obj);
        this.f21810g = treeBasedTable;
        this.f21807d = obj2;
        this.f21808e = obj3;
        com.google.common.base.y.f(obj2 == null || obj3 == null || treeBasedTable.columnComparator().compare(obj2, obj3) <= 0);
    }

    @Override // com.google.common.collect.N3
    public final Map b() {
        f();
        SortedMap sortedMapTailMap = this.f21809f;
        if (sortedMapTailMap == null) {
            return null;
        }
        Object obj = this.f21807d;
        if (obj != null) {
            sortedMapTailMap = sortedMapTailMap.tailMap(obj);
        }
        Object obj2 = this.f21808e;
        return obj2 != null ? sortedMapTailMap.headMap(obj2) : sortedMapTailMap;
    }

    @Override // com.google.common.collect.N3
    public final void c() {
        f();
        SortedMap sortedMap = this.f21809f;
        if (sortedMap == null || !sortedMap.isEmpty()) {
            return;
        }
        this.f21810g.backingMap.remove(this.f21706a);
        this.f21809f = null;
        this.f21707b = null;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.f21810g.columnComparator();
    }

    @Override // com.google.common.collect.N3, java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return e(obj) && super.containsKey(obj);
    }

    public final boolean e(Object obj) {
        if (obj == null) {
            return false;
        }
        TreeBasedTable treeBasedTable = this.f21810g;
        Object obj2 = this.f21807d;
        if (obj2 != null && treeBasedTable.columnComparator().compare(obj2, obj) > 0) {
            return false;
        }
        Object obj3 = this.f21808e;
        return obj3 == null || treeBasedTable.columnComparator().compare(obj3, obj) > 0;
    }

    public final void f() {
        SortedMap sortedMap = this.f21809f;
        Object obj = this.f21706a;
        TreeBasedTable treeBasedTable = this.f21810g;
        if (sortedMap == null || (sortedMap.isEmpty() && treeBasedTable.backingMap.containsKey(obj))) {
            this.f21809f = (SortedMap) treeBasedTable.backingMap.get(obj);
        }
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        d();
        Map map = this.f21707b;
        if (map != null) {
            return ((SortedMap) map).firstKey();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        obj.getClass();
        com.google.common.base.y.f(e(obj));
        return new b4(this.f21810g, this.f21706a, this.f21807d, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final Set keySet() {
        return new N2(this);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        d();
        Map map = this.f21707b;
        if (map != null) {
            return ((SortedMap) map).lastKey();
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.N3, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        com.google.common.base.y.f(e(obj));
        return super.put(obj, obj2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        boolean z10;
        obj.getClass();
        if (e(obj)) {
            obj2.getClass();
            if (e(obj2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        com.google.common.base.y.f(z10);
        return new b4(this.f21810g, this.f21706a, obj, obj2);
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        obj.getClass();
        com.google.common.base.y.f(e(obj));
        return new b4(this.f21810g, this.f21706a, obj, this.f21808e);
    }
}
