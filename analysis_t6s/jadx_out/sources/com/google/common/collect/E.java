package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class E extends AbstractCollection implements InterfaceC1208e3 {
    private transient Set<Object> elementSet;
    private transient Set<InterfaceC1203d3> entrySet;

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        add(obj, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<Object> collection) {
        return AbstractC1187a2.i(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    public Set<Object> createElementSet() {
        return new C(this);
    }

    public Set<InterfaceC1203d3> createEntrySet() {
        return new D(this, 0);
    }

    public abstract int distinctElements();

    public abstract Iterator elementIterator();

    public Set<Object> elementSet() {
        Set<Object> set = this.elementSet;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateElementSet = createElementSet();
        this.elementSet = setCreateElementSet;
        return setCreateElementSet;
    }

    public abstract Iterator entryIterator();

    public Set<InterfaceC1203d3> entrySet() {
        Set<InterfaceC1203d3> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<InterfaceC1203d3> setCreateEntrySet = createEntrySet();
        this.entrySet = setCreateEntrySet;
        return setCreateEntrySet;
    }

    @Override // java.util.Collection, com.google.common.collect.InterfaceC1208e3
    public final boolean equals(Object obj) {
        return AbstractC1187a2.y(this, obj);
    }

    @Override // java.util.Collection, com.google.common.collect.InterfaceC1208e3
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        if (collection instanceof InterfaceC1208e3) {
            collection = ((InterfaceC1208e3) collection).elementSet();
        }
        return elementSet().removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        collection.getClass();
        if (collection instanceof InterfaceC1208e3) {
            collection = ((InterfaceC1208e3) collection).elementSet();
        }
        return elementSet().retainAll(collection);
    }

    public boolean setCount(Object obj, int i3, int i10) {
        return AbstractC1187a2.b0(this, obj, i3, i10);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    public int add(Object obj, int i3) {
        throw new UnsupportedOperationException();
    }

    public int setCount(Object obj, int i3) {
        AbstractC1187a2.o(i3, "count");
        int iCount = count(obj);
        int i10 = i3 - iCount;
        if (i10 > 0) {
            add(obj, i10);
            return iCount;
        }
        if (i10 < 0) {
            remove(obj, -i10);
        }
        return iCount;
    }
}
