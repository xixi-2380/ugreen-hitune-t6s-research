package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Multisets$UnmodifiableMultiset<E> extends J0 implements Serializable {
    private static final long serialVersionUID = 0;
    final InterfaceC1208e3 delegate;
    transient Set<E> elementSet;
    transient Set<InterfaceC1203d3> entrySet;

    public Multisets$UnmodifiableMultiset(InterfaceC1208e3 interfaceC1208e3) {
        this.delegate = interfaceC1208e3;
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException();
    }

    public Set<E> createElementSet() {
        return Collections.unmodifiableSet(this.delegate.elementSet());
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public Set<E> elementSet() {
        Set<E> set = this.elementSet;
        if (set != null) {
            return set;
        }
        Set<E> setCreateElementSet = createElementSet();
        this.elementSet = setCreateElementSet;
        return setCreateElementSet;
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public Set<InterfaceC1203d3> entrySet() {
        Set<InterfaceC1203d3> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<InterfaceC1203d3> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.entrySet());
        this.entrySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // com.google.common.collect.E0, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return AbstractC1187a2.l0(this.delegate.iterator());
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.J0, com.google.common.collect.InterfaceC1208e3
    public int setCount(E e10, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.J0, com.google.common.collect.InterfaceC1208e3
    public int add(E e10, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.J0, com.google.common.collect.InterfaceC1208e3
    public int remove(Object obj, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.J0, com.google.common.collect.InterfaceC1208e3
    public boolean setCount(E e10, int i3, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.E0, com.google.common.collect.K0
    public InterfaceC1208e3 delegate() {
        return this.delegate;
    }
}
