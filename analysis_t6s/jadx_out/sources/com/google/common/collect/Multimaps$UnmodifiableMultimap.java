package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Multimaps$UnmodifiableMultimap<K, V> extends I0 implements Serializable {
    private static final long serialVersionUID = 0;
    final T2 delegate;
    transient Collection<Map.Entry<K, V>> entries;
    transient Set<K> keySet;
    transient InterfaceC1208e3 keys;
    transient Map<K, Collection<V>> map;
    transient Collection<V> values;

    public Multimaps$UnmodifiableMultimap(T2 t3) {
        t3.getClass();
        this.delegate = t3;
    }

    @Override // com.google.common.collect.T2
    public Map<K, Collection<V>> asMap() {
        Map<K, Collection<V>> map = this.map;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapUnmodifiableMap = Collections.unmodifiableMap(new O2(this.delegate.asMap(), new L3(new C1198c3(0), 3)));
        this.map = mapUnmodifiableMap;
        return mapUnmodifiableMap;
    }

    @Override // com.google.common.collect.T2
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T2
    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> collection = this.entries;
        if (collection != null) {
            return collection;
        }
        Collection collectionEntries = this.delegate.entries();
        Collection<Map.Entry<K, V>> r3 = collectionEntries instanceof Set ? new R2(Collections.unmodifiableSet((Set) collectionEntries)) : new Q2(Collections.unmodifiableCollection(collectionEntries));
        this.entries = r3;
        return r3;
    }

    public Collection<V> get(K k) {
        return AbstractC1187a2.b(this.delegate.get(k));
    }

    @Override // com.google.common.collect.T2
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<K> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.keySet());
        this.keySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // com.google.common.collect.T2
    public InterfaceC1208e3 keys() {
        InterfaceC1208e3 interfaceC1208e3Keys = this.keys;
        if (interfaceC1208e3Keys == null) {
            interfaceC1208e3Keys = this.delegate.keys();
            if (!(interfaceC1208e3Keys instanceof Multisets$UnmodifiableMultiset) && !(interfaceC1208e3Keys instanceof ImmutableMultiset)) {
                interfaceC1208e3Keys.getClass();
                interfaceC1208e3Keys = new Multisets$UnmodifiableMultiset(interfaceC1208e3Keys);
            }
            this.keys = interfaceC1208e3Keys;
        }
        return interfaceC1208e3Keys;
    }

    @Override // com.google.common.collect.T2
    public boolean put(K k, V v3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T2
    public boolean putAll(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T2
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    public Collection<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    public Collection<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T2
    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.delegate.values());
        this.values = collectionUnmodifiableCollection;
        return collectionUnmodifiableCollection;
    }

    @Override // com.google.common.collect.K0
    public T2 delegate() {
        return this.delegate;
    }

    @Override // com.google.common.collect.T2
    public boolean putAll(T2 t3) {
        throw new UnsupportedOperationException();
    }
}
