package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Synchronized$SynchronizedSortedSetMultimap<K, V> extends Synchronized$SynchronizedSetMultimap<K, V> implements E3 {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedSortedSetMultimap(E3 e10, Object obj) {
        super(e10, obj);
    }

    @Override // com.google.common.collect.E3
    public Comparator<? super V> valueComparator() {
        Comparator<? super V> comparatorValueComparator;
        synchronized (this.mutex) {
            comparatorValueComparator = delegate().valueComparator();
        }
        return comparatorValueComparator;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.T2
    public SortedSet<V> get(K k) {
        Synchronized$SynchronizedSortedSet synchronized$SynchronizedSortedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedSet = new Synchronized$SynchronizedSortedSet(delegate().get((Object) k), this.mutex);
        }
        return synchronized$SynchronizedSortedSet;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.T2
    public SortedSet<V> removeAll(Object obj) {
        SortedSet<V> sortedSetRemoveAll;
        synchronized (this.mutex) {
            sortedSetRemoveAll = delegate().removeAll(obj);
        }
        return sortedSetRemoveAll;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.T2
    public SortedSet<V> replaceValues(K k, Iterable<? extends V> iterable) {
        SortedSet<V> sortedSetReplaceValues;
        synchronized (this.mutex) {
            sortedSetReplaceValues = delegate().replaceValues((Object) k, (Iterable) iterable);
        }
        return sortedSetReplaceValues;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.Synchronized$SynchronizedObject
    public E3 delegate() {
        return (E3) super.delegate();
    }
}
