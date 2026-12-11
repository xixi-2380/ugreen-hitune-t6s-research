package com.google.common.collect;

import java.util.Comparator;
import java.util.NavigableSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class UnmodifiableSortedMultiset<E> extends Multisets$UnmodifiableMultiset<E> implements C3 {
    private static final long serialVersionUID = 0;
    private transient UnmodifiableSortedMultiset<E> descendingMultiset;

    public UnmodifiableSortedMultiset(C3 c10) {
        super(c10);
    }

    @Override // com.google.common.collect.C3, com.google.common.collect.A3
    public Comparator<? super E> comparator() {
        return delegate().comparator();
    }

    @Override // com.google.common.collect.C3
    public C3 descendingMultiset() {
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset = this.descendingMultiset;
        if (unmodifiableSortedMultiset != null) {
            return unmodifiableSortedMultiset;
        }
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset2 = new UnmodifiableSortedMultiset<>(delegate().descendingMultiset());
        unmodifiableSortedMultiset2.descendingMultiset = this;
        this.descendingMultiset = unmodifiableSortedMultiset2;
        return unmodifiableSortedMultiset2;
    }

    @Override // com.google.common.collect.C3
    public InterfaceC1203d3 firstEntry() {
        return delegate().firstEntry();
    }

    @Override // com.google.common.collect.C3
    public C3 headMultiset(E e10, BoundType boundType) {
        C3 c3HeadMultiset = delegate().headMultiset(e10, boundType);
        c3HeadMultiset.getClass();
        return new UnmodifiableSortedMultiset(c3HeadMultiset);
    }

    @Override // com.google.common.collect.C3
    public InterfaceC1203d3 lastEntry() {
        return delegate().lastEntry();
    }

    @Override // com.google.common.collect.C3
    public InterfaceC1203d3 pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.C3
    public InterfaceC1203d3 pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.C3
    public C3 subMultiset(E e10, BoundType boundType, E e11, BoundType boundType2) {
        C3 c3SubMultiset = delegate().subMultiset(e10, boundType, e11, boundType2);
        c3SubMultiset.getClass();
        return new UnmodifiableSortedMultiset(c3SubMultiset);
    }

    @Override // com.google.common.collect.C3
    public C3 tailMultiset(E e10, BoundType boundType) {
        C3 c3TailMultiset = delegate().tailMultiset(e10, boundType);
        c3TailMultiset.getClass();
        return new UnmodifiableSortedMultiset(c3TailMultiset);
    }

    @Override // com.google.common.collect.Multisets$UnmodifiableMultiset
    public NavigableSet<E> createElementSet() {
        return AbstractC1187a2.m0(delegate().elementSet());
    }

    @Override // com.google.common.collect.Multisets$UnmodifiableMultiset, com.google.common.collect.InterfaceC1208e3
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }

    @Override // com.google.common.collect.Multisets$UnmodifiableMultiset, com.google.common.collect.E0, com.google.common.collect.K0
    public C3 delegate() {
        return (C3) super.delegate();
    }
}
