package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class D3 extends K2 implements NavigableSet, SortedSet {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3 f21655b;

    public D3(C3 c10) {
        super(1);
        this.f21655b = c10;
    }

    @Override // com.google.common.collect.K2
    public final InterfaceC1208e3 b() {
        return this.f21655b;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return AbstractC1187a2.a(this.f21655b.tailMultiset(obj, BoundType.CLOSED).firstEntry());
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f21655b.comparator();
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return ((D3) descendingSet()).iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return new D3(this.f21655b.descendingMultiset());
    }

    @Override // java.util.SortedSet
    public final Object first() {
        InterfaceC1203d3 interfaceC1203d3FirstEntry = this.f21655b.firstEntry();
        if (interfaceC1203d3FirstEntry != null) {
            return interfaceC1203d3FirstEntry.getElement();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return AbstractC1187a2.a(this.f21655b.headMultiset(obj, BoundType.CLOSED).lastEntry());
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return this.f21655b.headMultiset(obj, BoundType.OPEN).elementSet();
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return AbstractC1187a2.a(this.f21655b.tailMultiset(obj, BoundType.OPEN).firstEntry());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final Iterator iterator() {
        return new L(this.f21655b.entrySet().iterator(), 3);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        InterfaceC1203d3 interfaceC1203d3LastEntry = this.f21655b.lastEntry();
        if (interfaceC1203d3LastEntry != null) {
            return interfaceC1203d3LastEntry.getElement();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return AbstractC1187a2.a(this.f21655b.headMultiset(obj, BoundType.OPEN).lastEntry());
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        return AbstractC1187a2.a(this.f21655b.pollFirstEntry());
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        return AbstractC1187a2.a(this.f21655b.pollLastEntry());
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return this.f21655b.subMultiset(obj, BoundType.CLOSED, obj2, BoundType.OPEN).elementSet();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return this.f21655b.tailMultiset(obj, BoundType.CLOSED).elementSet();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z10, Object obj2, boolean z11) {
        return new D3(this.f21655b.subMultiset(obj, BoundType.forBoolean(z10), obj2, BoundType.forBoolean(z11)));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z10) {
        return new D3(this.f21655b.headMultiset(obj, BoundType.forBoolean(z10)));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z10) {
        return new D3(this.f21655b.tailMultiset(obj, BoundType.forBoolean(z10)));
    }
}
