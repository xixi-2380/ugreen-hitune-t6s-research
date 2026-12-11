package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Synchronized$SynchronizedSortedSet<E> extends Synchronized$SynchronizedSet<E> implements SortedSet<E> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedSortedSet(SortedSet<E> sortedSet, Object obj) {
        super(sortedSet, obj);
    }

    @Override // java.util.SortedSet
    public Comparator<? super E> comparator() {
        Comparator<? super E> comparator;
        synchronized (this.mutex) {
            comparator = delegate().comparator();
        }
        return comparator;
    }

    @Override // java.util.SortedSet
    public E first() {
        E eFirst;
        synchronized (this.mutex) {
            eFirst = delegate().first();
        }
        return eFirst;
    }

    public SortedSet<E> headSet(E e10) {
        Synchronized$SynchronizedSortedSet synchronized$SynchronizedSortedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedSet = new Synchronized$SynchronizedSortedSet(delegate().headSet(e10), this.mutex);
        }
        return synchronized$SynchronizedSortedSet;
    }

    @Override // java.util.SortedSet
    public E last() {
        E eLast;
        synchronized (this.mutex) {
            eLast = delegate().last();
        }
        return eLast;
    }

    public SortedSet<E> subSet(E e10, E e11) {
        Synchronized$SynchronizedSortedSet synchronized$SynchronizedSortedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedSet = new Synchronized$SynchronizedSortedSet(delegate().subSet(e10, e11), this.mutex);
        }
        return synchronized$SynchronizedSortedSet;
    }

    public SortedSet<E> tailSet(E e10) {
        Synchronized$SynchronizedSortedSet synchronized$SynchronizedSortedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedSet = new Synchronized$SynchronizedSortedSet(delegate().tailSet(e10), this.mutex);
        }
        return synchronized$SynchronizedSortedSet;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSet, com.google.common.collect.Synchronized$SynchronizedCollection, com.google.common.collect.Synchronized$SynchronizedObject
    public SortedSet<E> delegate() {
        return (SortedSet) super.delegate();
    }
}
