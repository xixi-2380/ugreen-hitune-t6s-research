package com.google.common.collect;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Synchronized$SynchronizedSetMultimap<K, V> extends Synchronized$SynchronizedMultimap<K, V> implements InterfaceC1302x3 {
    private static final long serialVersionUID = 0;
    transient Set<Map.Entry<K, V>> entrySet;

    public Synchronized$SynchronizedSetMultimap(InterfaceC1302x3 interfaceC1302x3, Object obj) {
        super(interfaceC1302x3, obj);
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.T2
    public Set<Map.Entry<K, V>> entries() {
        Set<Map.Entry<K, V>> set;
        synchronized (this.mutex) {
            try {
                if (this.entrySet == null) {
                    this.entrySet = new Synchronized$SynchronizedSet(delegate().entries(), this.mutex);
                }
                set = this.entrySet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.T2
    public Set<V> get(K k) {
        Synchronized$SynchronizedSet synchronized$SynchronizedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSet = new Synchronized$SynchronizedSet(delegate().get((Object) k), this.mutex);
        }
        return synchronized$SynchronizedSet;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.T2
    public Set<V> removeAll(Object obj) {
        Set<V> setRemoveAll;
        synchronized (this.mutex) {
            setRemoveAll = delegate().removeAll(obj);
        }
        return setRemoveAll;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.T2
    public Set<V> replaceValues(K k, Iterable<? extends V> iterable) {
        Set<V> setReplaceValues;
        synchronized (this.mutex) {
            setReplaceValues = delegate().replaceValues((Object) k, (Iterable) iterable);
        }
        return setReplaceValues;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.Synchronized$SynchronizedObject
    public InterfaceC1302x3 delegate() {
        return (InterfaceC1302x3) super.delegate();
    }
}
