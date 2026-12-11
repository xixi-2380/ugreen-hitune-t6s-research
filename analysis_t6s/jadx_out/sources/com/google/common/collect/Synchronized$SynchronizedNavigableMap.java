package com.google.common.collect;

import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Synchronized$SynchronizedNavigableMap<K, V> extends Synchronized$SynchronizedSortedMap<K, V> implements NavigableMap<K, V> {
    private static final long serialVersionUID = 0;
    transient NavigableSet<K> descendingKeySet;
    transient NavigableMap<K, V> descendingMap;
    transient NavigableSet<K> navigableKeySet;

    public Synchronized$SynchronizedNavigableMap(NavigableMap<K, V> navigableMap, Object obj) {
        super(navigableMap, obj);
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> ceilingEntry(K k) {
        Map.Entry<K, V> entryE;
        synchronized (this.mutex) {
            entryE = AbstractC1187a2.e(delegate().ceilingEntry(k), this.mutex);
        }
        return entryE;
    }

    @Override // java.util.NavigableMap
    public K ceilingKey(K k) {
        K kCeilingKey;
        synchronized (this.mutex) {
            kCeilingKey = delegate().ceilingKey(k);
        }
        return kCeilingKey;
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> descendingKeySet() {
        synchronized (this.mutex) {
            try {
                NavigableSet<K> navigableSet = this.descendingKeySet;
                if (navigableSet != null) {
                    return navigableSet;
                }
                Synchronized$SynchronizedNavigableSet synchronized$SynchronizedNavigableSet = new Synchronized$SynchronizedNavigableSet(delegate().descendingKeySet(), this.mutex);
                this.descendingKeySet = synchronized$SynchronizedNavigableSet;
                return synchronized$SynchronizedNavigableSet;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> descendingMap() {
        synchronized (this.mutex) {
            try {
                NavigableMap<K, V> navigableMap = this.descendingMap;
                if (navigableMap != null) {
                    return navigableMap;
                }
                Synchronized$SynchronizedNavigableMap synchronized$SynchronizedNavigableMap = new Synchronized$SynchronizedNavigableMap(delegate().descendingMap(), this.mutex);
                this.descendingMap = synchronized$SynchronizedNavigableMap;
                return synchronized$SynchronizedNavigableMap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> firstEntry() {
        Map.Entry<K, V> entryE;
        synchronized (this.mutex) {
            entryE = AbstractC1187a2.e(delegate().firstEntry(), this.mutex);
        }
        return entryE;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> floorEntry(K k) {
        Map.Entry<K, V> entryE;
        synchronized (this.mutex) {
            entryE = AbstractC1187a2.e(delegate().floorEntry(k), this.mutex);
        }
        return entryE;
    }

    @Override // java.util.NavigableMap
    public K floorKey(K k) {
        K kFloorKey;
        synchronized (this.mutex) {
            kFloorKey = delegate().floorKey(k);
        }
        return kFloorKey;
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> headMap(K k, boolean z10) {
        Synchronized$SynchronizedNavigableMap synchronized$SynchronizedNavigableMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedNavigableMap = new Synchronized$SynchronizedNavigableMap(delegate().headMap(k, z10), this.mutex);
        }
        return synchronized$SynchronizedNavigableMap;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> higherEntry(K k) {
        Map.Entry<K, V> entryE;
        synchronized (this.mutex) {
            entryE = AbstractC1187a2.e(delegate().higherEntry(k), this.mutex);
        }
        return entryE;
    }

    @Override // java.util.NavigableMap
    public K higherKey(K k) {
        K kHigherKey;
        synchronized (this.mutex) {
            kHigherKey = delegate().higherKey(k);
        }
        return kHigherKey;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMap, java.util.Map
    public Set<K> keySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lastEntry() {
        Map.Entry<K, V> entryE;
        synchronized (this.mutex) {
            entryE = AbstractC1187a2.e(delegate().lastEntry(), this.mutex);
        }
        return entryE;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lowerEntry(K k) {
        Map.Entry<K, V> entryE;
        synchronized (this.mutex) {
            entryE = AbstractC1187a2.e(delegate().lowerEntry(k), this.mutex);
        }
        return entryE;
    }

    @Override // java.util.NavigableMap
    public K lowerKey(K k) {
        K kLowerKey;
        synchronized (this.mutex) {
            kLowerKey = delegate().lowerKey(k);
        }
        return kLowerKey;
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> navigableKeySet() {
        synchronized (this.mutex) {
            try {
                NavigableSet<K> navigableSet = this.navigableKeySet;
                if (navigableSet != null) {
                    return navigableSet;
                }
                Synchronized$SynchronizedNavigableSet synchronized$SynchronizedNavigableSet = new Synchronized$SynchronizedNavigableSet(delegate().navigableKeySet(), this.mutex);
                this.navigableKeySet = synchronized$SynchronizedNavigableSet;
                return synchronized$SynchronizedNavigableSet;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> pollFirstEntry() {
        Map.Entry<K, V> entryE;
        synchronized (this.mutex) {
            entryE = AbstractC1187a2.e(delegate().pollFirstEntry(), this.mutex);
        }
        return entryE;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> pollLastEntry() {
        Map.Entry<K, V> entryE;
        synchronized (this.mutex) {
            entryE = AbstractC1187a2.e(delegate().pollLastEntry(), this.mutex);
        }
        return entryE;
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> subMap(K k, boolean z10, K k2, boolean z11) {
        Synchronized$SynchronizedNavigableMap synchronized$SynchronizedNavigableMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedNavigableMap = new Synchronized$SynchronizedNavigableMap(delegate().subMap(k, z10, k2, z11), this.mutex);
        }
        return synchronized$SynchronizedNavigableMap;
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> tailMap(K k, boolean z10) {
        Synchronized$SynchronizedNavigableMap synchronized$SynchronizedNavigableMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedNavigableMap = new Synchronized$SynchronizedNavigableMap(delegate().tailMap(k, z10), this.mutex);
        }
        return synchronized$SynchronizedNavigableMap;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSortedMap, com.google.common.collect.Synchronized$SynchronizedMap, com.google.common.collect.Synchronized$SynchronizedObject
    public NavigableMap<K, V> delegate() {
        return (NavigableMap) super.delegate();
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
    public SortedMap<K, V> headMap(K k) {
        return headMap(k, false);
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
    public SortedMap<K, V> subMap(K k, K k2) {
        return subMap(k, true, k2, false);
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
    public SortedMap<K, V> tailMap(K k) {
        return tailMap(k, true);
    }
}
