package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Lists$TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final List<F> fromList;
    final com.google.common.base.p function;

    public Lists$TransformingRandomAccessList(List<F> list, com.google.common.base.p pVar) {
        list.getClass();
        this.fromList = list;
        pVar.getClass();
        this.function = pVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i3) {
        return (T) this.function.apply(this.fromList.get(i3));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.fromList.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<T> iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<T> listIterator(int i3) {
        return new Z1(this, this.fromList.listIterator(i3), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public T remove(int i3) {
        return (T) this.function.apply(this.fromList.remove(i3));
    }

    @Override // java.util.AbstractList
    public void removeRange(int i3, int i10) {
        this.fromList.subList(i3, i10).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.fromList.size();
    }
}
