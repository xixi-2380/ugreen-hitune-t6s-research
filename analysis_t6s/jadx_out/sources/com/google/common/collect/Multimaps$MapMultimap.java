package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Multimaps$MapMultimap<K, V> extends B implements InterfaceC1302x3, Serializable {
    private static final long serialVersionUID = 7845222491160860175L;
    final Map<K, V> map;

    public Multimaps$MapMultimap(Map<K, V> map) {
        map.getClass();
        this.map = map;
    }

    @Override // com.google.common.collect.T2
    public void clear() {
        this.map.clear();
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public boolean containsEntry(Object obj, Object obj2) {
        return this.map.entrySet().contains(new ImmutableEntry(obj, obj2));
    }

    @Override // com.google.common.collect.T2
    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    @Override // com.google.common.collect.B
    public Map<K, Collection<V>> createAsMap() {
        return new O3(this);
    }

    @Override // com.google.common.collect.B
    public Collection<Map.Entry<K, V>> createEntries() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.B
    public Set<K> createKeySet() {
        return this.map.keySet();
    }

    @Override // com.google.common.collect.B
    public InterfaceC1208e3 createKeys() {
        return new Z2(this);
    }

    @Override // com.google.common.collect.B
    public Collection<V> createValues() {
        return this.map.values();
    }

    @Override // com.google.common.collect.B
    public Iterator<Map.Entry<K, V>> entryIterator() {
        return this.map.entrySet().iterator();
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public int hashCode() {
        return this.map.hashCode();
    }

    @Override // com.google.common.collect.T2
    public boolean put(K k, V v3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public boolean putAll(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public boolean remove(Object obj, Object obj2) {
        return this.map.entrySet().remove(new ImmutableEntry(obj, obj2));
    }

    @Override // com.google.common.collect.T2
    public int size() {
        return this.map.size();
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public Set<Map.Entry<K, V>> entries() {
        return this.map.entrySet();
    }

    @Override // com.google.common.collect.T2
    public Set<V> get(K k) {
        return new C1193b3(this, k);
    }

    @Override // com.google.common.collect.B, com.google.common.collect.T2
    public boolean putAll(T2 t3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T2
    public Set<V> removeAll(Object obj) {
        HashSet hashSet = new HashSet(2);
        if (!this.map.containsKey(obj)) {
            return hashSet;
        }
        hashSet.add(this.map.remove(obj));
        return hashSet;
    }

    @Override // com.google.common.collect.T2
    public Set<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }
}
