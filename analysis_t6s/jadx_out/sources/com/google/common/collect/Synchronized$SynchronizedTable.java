package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Synchronized$SynchronizedTable<R, C, V> extends Synchronized$SynchronizedObject implements T3 {
    public Synchronized$SynchronizedTable(T3 t3, Object obj) {
        super(t3, obj);
    }

    @Override // com.google.common.collect.T3
    public Set<S3> cellSet() {
        Synchronized$SynchronizedSet synchronized$SynchronizedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSet = new Synchronized$SynchronizedSet(delegate().cellSet(), this.mutex);
        }
        return synchronized$SynchronizedSet;
    }

    @Override // com.google.common.collect.T3
    public void clear() {
        synchronized (this.mutex) {
            delegate().clear();
        }
    }

    @Override // com.google.common.collect.T3
    public Map<R, V> column(C c) {
        Synchronized$SynchronizedMap synchronized$SynchronizedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedMap = new Synchronized$SynchronizedMap(delegate().column(c), this.mutex);
        }
        return synchronized$SynchronizedMap;
    }

    @Override // com.google.common.collect.T3
    public Set<C> columnKeySet() {
        Synchronized$SynchronizedSet synchronized$SynchronizedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSet = new Synchronized$SynchronizedSet(delegate().columnKeySet(), this.mutex);
        }
        return synchronized$SynchronizedSet;
    }

    @Override // com.google.common.collect.T3
    public Map<C, Map<R, V>> columnMap() {
        Synchronized$SynchronizedMap synchronized$SynchronizedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedMap = new Synchronized$SynchronizedMap(new O2(delegate().columnMap(), new L3(new R3(this, 1), 3)), this.mutex);
        }
        return synchronized$SynchronizedMap;
    }

    @Override // com.google.common.collect.T3
    public boolean contains(Object obj, Object obj2) {
        boolean zContains;
        synchronized (this.mutex) {
            zContains = delegate().contains(obj, obj2);
        }
        return zContains;
    }

    @Override // com.google.common.collect.T3
    public boolean containsColumn(Object obj) {
        boolean zContainsColumn;
        synchronized (this.mutex) {
            zContainsColumn = delegate().containsColumn(obj);
        }
        return zContainsColumn;
    }

    @Override // com.google.common.collect.T3
    public boolean containsRow(Object obj) {
        boolean zContainsRow;
        synchronized (this.mutex) {
            zContainsRow = delegate().containsRow(obj);
        }
        return zContainsRow;
    }

    @Override // com.google.common.collect.T3
    public boolean containsValue(Object obj) {
        boolean zContainsValue;
        synchronized (this.mutex) {
            zContainsValue = delegate().containsValue(obj);
        }
        return zContainsValue;
    }

    @Override // com.google.common.collect.T3
    public boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        synchronized (this.mutex) {
            zEquals = delegate().equals(obj);
        }
        return zEquals;
    }

    @Override // com.google.common.collect.T3
    public V get(Object obj, Object obj2) {
        V v3;
        synchronized (this.mutex) {
            v3 = (V) delegate().get(obj, obj2);
        }
        return v3;
    }

    @Override // com.google.common.collect.T3
    public int hashCode() {
        int iHashCode;
        synchronized (this.mutex) {
            iHashCode = delegate().hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.common.collect.T3
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.mutex) {
            zIsEmpty = delegate().isEmpty();
        }
        return zIsEmpty;
    }

    @Override // com.google.common.collect.T3
    public V put(R r3, C c, V v3) {
        V v8;
        synchronized (this.mutex) {
            v8 = (V) delegate().put(r3, c, v3);
        }
        return v8;
    }

    @Override // com.google.common.collect.T3
    public void putAll(T3 t3) {
        synchronized (this.mutex) {
            delegate().putAll(t3);
        }
    }

    @Override // com.google.common.collect.T3
    public V remove(Object obj, Object obj2) {
        V v3;
        synchronized (this.mutex) {
            v3 = (V) delegate().remove(obj, obj2);
        }
        return v3;
    }

    @Override // com.google.common.collect.T3
    public Map<C, V> row(R r3) {
        Synchronized$SynchronizedMap synchronized$SynchronizedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedMap = new Synchronized$SynchronizedMap(delegate().row(r3), this.mutex);
        }
        return synchronized$SynchronizedMap;
    }

    @Override // com.google.common.collect.T3
    public Set<R> rowKeySet() {
        Synchronized$SynchronizedSet synchronized$SynchronizedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSet = new Synchronized$SynchronizedSet(delegate().rowKeySet(), this.mutex);
        }
        return synchronized$SynchronizedSet;
    }

    @Override // com.google.common.collect.T3
    public Map<R, Map<C, V>> rowMap() {
        Synchronized$SynchronizedMap synchronized$SynchronizedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedMap = new Synchronized$SynchronizedMap(new O2(delegate().rowMap(), new L3(new R3(this, 0), 3)), this.mutex);
        }
        return synchronized$SynchronizedMap;
    }

    @Override // com.google.common.collect.T3
    public int size() {
        int size;
        synchronized (this.mutex) {
            size = delegate().size();
        }
        return size;
    }

    @Override // com.google.common.collect.T3
    public Collection<V> values() {
        Synchronized$SynchronizedCollection synchronized$SynchronizedCollection;
        synchronized (this.mutex) {
            synchronized$SynchronizedCollection = new Synchronized$SynchronizedCollection(delegate().values(), this.mutex);
        }
        return synchronized$SynchronizedCollection;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedObject
    public T3 delegate() {
        return (T3) super.delegate();
    }
}
