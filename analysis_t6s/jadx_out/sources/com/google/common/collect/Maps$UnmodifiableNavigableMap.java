package com.google.common.collect;

import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Maps$UnmodifiableNavigableMap<K, V> extends N0 implements NavigableMap<K, V>, Serializable {
    private final NavigableMap<K, ? extends V> delegate;
    private transient Maps$UnmodifiableNavigableMap<K, V> descendingMap;

    public Maps$UnmodifiableNavigableMap(NavigableMap<K, ? extends V> navigableMap) {
        this.delegate = navigableMap;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> ceilingEntry(K k) {
        return AbstractC1187a2.f(this.delegate.ceilingEntry(k));
    }

    @Override // java.util.NavigableMap
    public K ceilingKey(K k) {
        return this.delegate.ceilingKey(k);
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> descendingKeySet() {
        return AbstractC1187a2.m0(this.delegate.descendingKeySet());
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> descendingMap() {
        Maps$UnmodifiableNavigableMap<K, V> maps$UnmodifiableNavigableMap = this.descendingMap;
        if (maps$UnmodifiableNavigableMap != null) {
            return maps$UnmodifiableNavigableMap;
        }
        Maps$UnmodifiableNavigableMap<K, V> maps$UnmodifiableNavigableMap2 = new Maps$UnmodifiableNavigableMap<>(this.delegate.descendingMap(), this);
        this.descendingMap = maps$UnmodifiableNavigableMap2;
        return maps$UnmodifiableNavigableMap2;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> firstEntry() {
        return AbstractC1187a2.f(this.delegate.firstEntry());
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> floorEntry(K k) {
        return AbstractC1187a2.f(this.delegate.floorEntry(k));
    }

    @Override // java.util.NavigableMap
    public K floorKey(K k) {
        return this.delegate.floorKey(k);
    }

    @Override // java.util.SortedMap, java.util.NavigableMap
    public SortedMap<K, V> headMap(K k) {
        return headMap(k, false);
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> higherEntry(K k) {
        return AbstractC1187a2.f(this.delegate.higherEntry(k));
    }

    @Override // java.util.NavigableMap
    public K higherKey(K k) {
        return this.delegate.higherKey(k);
    }

    @Override // com.google.common.collect.G0, java.util.Map
    public Set<K> keySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lastEntry() {
        return AbstractC1187a2.f(this.delegate.lastEntry());
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lowerEntry(K k) {
        return AbstractC1187a2.f(this.delegate.lowerEntry(k));
    }

    @Override // java.util.NavigableMap
    public K lowerKey(K k) {
        return this.delegate.lowerKey(k);
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> navigableKeySet() {
        return AbstractC1187a2.m0(this.delegate.navigableKeySet());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry<K, V> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry<K, V> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedMap, java.util.NavigableMap
    public SortedMap<K, V> subMap(K k, K k2) {
        return subMap(k, true, k2, false);
    }

    @Override // java.util.SortedMap, java.util.NavigableMap
    public SortedMap<K, V> tailMap(K k) {
        return tailMap(k, true);
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> headMap(K k, boolean z10) {
        NavigableMap<K, ? extends V> navigableMapHeadMap = this.delegate.headMap(k, z10);
        navigableMapHeadMap.getClass();
        return navigableMapHeadMap instanceof Maps$UnmodifiableNavigableMap ? navigableMapHeadMap : new Maps$UnmodifiableNavigableMap(navigableMapHeadMap);
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> subMap(K k, boolean z10, K k2, boolean z11) {
        NavigableMap<K, ? extends V> navigableMapSubMap = this.delegate.subMap(k, z10, k2, z11);
        navigableMapSubMap.getClass();
        return navigableMapSubMap instanceof Maps$UnmodifiableNavigableMap ? navigableMapSubMap : new Maps$UnmodifiableNavigableMap(navigableMapSubMap);
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> tailMap(K k, boolean z10) {
        NavigableMap<K, ? extends V> navigableMapTailMap = this.delegate.tailMap(k, z10);
        navigableMapTailMap.getClass();
        return navigableMapTailMap instanceof Maps$UnmodifiableNavigableMap ? navigableMapTailMap : new Maps$UnmodifiableNavigableMap(navigableMapTailMap);
    }

    public Maps$UnmodifiableNavigableMap(NavigableMap<K, ? extends V> navigableMap, Maps$UnmodifiableNavigableMap<K, V> maps$UnmodifiableNavigableMap) {
        this.delegate = navigableMap;
        this.descendingMap = maps$UnmodifiableNavigableMap;
    }

    @Override // com.google.common.collect.G0, com.google.common.collect.K0
    public SortedMap<K, V> delegate() {
        return Collections.unmodifiableSortedMap(this.delegate);
    }
}
