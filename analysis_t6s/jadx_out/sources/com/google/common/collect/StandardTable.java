package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class StandardTable<R, C, V> extends M implements Serializable {
    private static final long serialVersionUID = 0;
    final Map<R, Map<C, V>> backingMap;
    private transient Set<C> columnKeySet;
    private transient M3 columnMap;
    final com.google.common.base.C factory;
    private transient Map<R, Map<C, V>> rowMap;

    public StandardTable(Map<R, Map<C, V>> map, com.google.common.base.C c) {
        this.backingMap = map;
        this.factory = c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean containsMapping(Object obj, Object obj2, Object obj3) {
        return obj3 != null && obj3.equals(get(obj, obj2));
    }

    private Map<C, V> getOrCreate(R r3) {
        Map<C, V> map = this.backingMap.get(r3);
        if (map != null) {
            return map;
        }
        Map<C, V> map2 = (Map) this.factory.get();
        this.backingMap.put(r3, map2);
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<R, V> removeColumn(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<R, Map<C, V>>> it = this.backingMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<R, Map<C, V>> next = it.next();
            V vRemove = next.getValue().remove(obj);
            if (vRemove != null) {
                linkedHashMap.put(next.getKey(), vRemove);
                if (next.getValue().isEmpty()) {
                    it.remove();
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean removeMapping(Object obj, Object obj2, Object obj3) {
        if (!containsMapping(obj, obj2, obj3)) {
            return false;
        }
        remove(obj, obj2);
        return true;
    }

    @Override // com.google.common.collect.M
    public Iterator<S3> cellIterator() {
        return new C1224i(this);
    }

    @Override // com.google.common.collect.M, com.google.common.collect.T3
    public Set<S3> cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.T3
    public void clear() {
        this.backingMap.clear();
    }

    @Override // com.google.common.collect.T3
    public Map<R, V> column(C c) {
        return new I3(this, c);
    }

    @Override // com.google.common.collect.T3
    public Set<C> columnKeySet() {
        Set<C> set = this.columnKeySet;
        if (set != null) {
            return set;
        }
        K3 k10 = new K3(this);
        this.columnKeySet = k10;
        return k10;
    }

    @Override // com.google.common.collect.T3
    public Map<C, Map<R, V>> columnMap() {
        M3 m3 = this.columnMap;
        if (m3 != null) {
            return m3;
        }
        M3 m10 = new M3(this);
        this.columnMap = m10;
        return m10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    @Override // com.google.common.collect.T3
    public boolean contains(Object obj, Object obj2) {
        boolean zContainsKey;
        boolean z10;
        if (obj == null || obj2 == null) {
            return false;
        }
        Map map = (Map) AbstractC1187a2.a0(obj, rowMap());
        if (map != null) {
            try {
                zContainsKey = map.containsKey(obj2);
            } catch (ClassCastException | NullPointerException unused) {
                zContainsKey = false;
            }
            if (zContainsKey) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return z10;
    }

    @Override // com.google.common.collect.T3
    public boolean containsColumn(Object obj) {
        if (obj == null) {
            return false;
        }
        Iterator<Map<C, V>> it = this.backingMap.values().iterator();
        while (it.hasNext()) {
            if (AbstractC1187a2.Z(obj, it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.T3
    public boolean containsRow(Object obj) {
        return obj != null && AbstractC1187a2.Z(obj, this.backingMap);
    }

    @Override // com.google.common.collect.T3
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        Iterator<V> it = rowMap().values().iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsValue(obj)) {
                return true;
            }
        }
        return false;
    }

    public Iterator<C> createColumnKeyIterator() {
        return new J3(this);
    }

    public Map<R, Map<C, V>> createRowMap() {
        return new O3(this);
    }

    @Override // com.google.common.collect.T3
    public V get(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) AbstractC1187a2.a0(obj, rowMap())) == null) {
            return null;
        }
        try {
            return (V) map.get(obj2);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    @Override // com.google.common.collect.T3
    public boolean isEmpty() {
        return this.backingMap.isEmpty();
    }

    @Override // com.google.common.collect.T3
    public V put(R r3, C c, V v3) {
        r3.getClass();
        c.getClass();
        v3.getClass();
        return getOrCreate(r3).put(c, v3);
    }

    @Override // com.google.common.collect.T3
    public V remove(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) AbstractC1187a2.a0(obj, this.backingMap)) == null) {
            return null;
        }
        V v3 = (V) map.remove(obj2);
        if (map.isEmpty()) {
            this.backingMap.remove(obj);
        }
        return v3;
    }

    @Override // com.google.common.collect.T3
    public Map<C, V> row(R r3) {
        return new N3(this, r3);
    }

    @Override // com.google.common.collect.T3
    public Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.T3
    public Map<R, Map<C, V>> rowMap() {
        Map<R, Map<C, V>> map = this.rowMap;
        if (map != null) {
            return map;
        }
        Map<R, Map<C, V>> mapCreateRowMap = createRowMap();
        this.rowMap = mapCreateRowMap;
        return mapCreateRowMap;
    }

    @Override // com.google.common.collect.T3
    public int size() {
        Iterator<Map<C, V>> it = this.backingMap.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    @Override // com.google.common.collect.M, com.google.common.collect.T3
    public Collection<V> values() {
        return super.values();
    }
}
