package com.google.common.collect;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Synchronized$SynchronizedListMultimap<K, V> extends Synchronized$SynchronizedMultimap<K, V> implements Y1 {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedListMultimap(Y1 y6, Object obj) {
        super(y6, obj);
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.T2
    public List<V> get(K k) {
        List<V> listL;
        synchronized (this.mutex) {
            listL = AbstractC1187a2.L(delegate().get((Object) k), this.mutex);
        }
        return listL;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.T2
    public List<V> removeAll(Object obj) {
        List<V> listRemoveAll;
        synchronized (this.mutex) {
            listRemoveAll = delegate().removeAll(obj);
        }
        return listRemoveAll;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.T2
    public List<V> replaceValues(K k, Iterable<? extends V> iterable) {
        List<V> listReplaceValues;
        synchronized (this.mutex) {
            listReplaceValues = delegate().replaceValues((Object) k, (Iterable) iterable);
        }
        return listReplaceValues;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.Synchronized$SynchronizedObject
    public Y1 delegate() {
        return (Y1) super.delegate();
    }
}
