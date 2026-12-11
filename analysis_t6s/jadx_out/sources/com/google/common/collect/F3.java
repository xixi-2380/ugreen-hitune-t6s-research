package com.google.common.collect;

import java.util.Comparator;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class F3 extends O3 implements SortedMap {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StandardRowSortedTable f21666f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F3(StandardRowSortedTable standardRowSortedTable) {
        super(standardRowSortedTable);
        this.f21666f = standardRowSortedTable;
    }

    @Override // com.google.common.collect.S2
    public final Set b() {
        return new N2(this);
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.f21666f.sortedBackingMap().comparator();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.f21666f.sortedBackingMap().firstKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        obj.getClass();
        StandardRowSortedTable standardRowSortedTable = this.f21666f;
        return new StandardRowSortedTable(standardRowSortedTable.sortedBackingMap().headMap(obj), standardRowSortedTable.factory).rowMap();
    }

    @Override // com.google.common.collect.O3, com.google.common.collect.S2, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final Set keySet() {
        return (SortedSet) super.keySet();
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.f21666f.sortedBackingMap().lastKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        StandardRowSortedTable standardRowSortedTable = this.f21666f;
        return new StandardRowSortedTable(standardRowSortedTable.sortedBackingMap().subMap(obj, obj2), standardRowSortedTable.factory).rowMap();
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        obj.getClass();
        StandardRowSortedTable standardRowSortedTable = this.f21666f;
        return new StandardRowSortedTable(standardRowSortedTable.sortedBackingMap().tailMap(obj), standardRowSortedTable.factory).rowMap();
    }
}
