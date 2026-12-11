package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class B implements T2 {
    private transient Map<Object, Collection<Object>> asMap;
    private transient Collection<Map.Entry<Object, Object>> entries;
    private transient Set<Object> keySet;
    private transient InterfaceC1208e3 keys;
    private transient Collection<Object> values;

    @Override // com.google.common.collect.T2
    public Map<Object, Collection<Object>> asMap() {
        Map<Object, Collection<Object>> map = this.asMap;
        if (map != null) {
            return map;
        }
        Map<Object, Collection<Object>> mapCreateAsMap = createAsMap();
        this.asMap = mapCreateAsMap;
        return mapCreateAsMap;
    }

    @Override // com.google.common.collect.T2
    public boolean containsEntry(Object obj, Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    @Override // com.google.common.collect.T2
    public boolean containsValue(Object obj) {
        Iterator<Collection<Object>> it = asMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map createAsMap();

    public abstract Collection createEntries();

    public abstract Set createKeySet();

    public abstract InterfaceC1208e3 createKeys();

    public abstract Collection createValues();

    @Override // com.google.common.collect.T2
    public Collection entries() {
        Collection<Map.Entry<Object, Object>> collection = this.entries;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<Object, Object>> collectionCreateEntries = createEntries();
        this.entries = collectionCreateEntries;
        return collectionCreateEntries;
    }

    public abstract Iterator entryIterator();

    @Override // com.google.common.collect.T2
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof T2) {
            return asMap().equals(((T2) obj).asMap());
        }
        return false;
    }

    @Override // com.google.common.collect.T2
    public int hashCode() {
        return asMap().hashCode();
    }

    @Override // com.google.common.collect.T2
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.T2
    public Set<Object> keySet() {
        Set<Object> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateKeySet = createKeySet();
        this.keySet = setCreateKeySet;
        return setCreateKeySet;
    }

    @Override // com.google.common.collect.T2
    public InterfaceC1208e3 keys() {
        InterfaceC1208e3 interfaceC1208e3 = this.keys;
        if (interfaceC1208e3 != null) {
            return interfaceC1208e3;
        }
        InterfaceC1208e3 interfaceC1208e3CreateKeys = createKeys();
        this.keys = interfaceC1208e3CreateKeys;
        return interfaceC1208e3CreateKeys;
    }

    @Override // com.google.common.collect.T2
    public boolean putAll(T2 t3) {
        boolean zPut = false;
        for (Map.Entry entry : t3.entries()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }

    @Override // com.google.common.collect.T2
    public boolean remove(Object obj, Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return asMap().toString();
    }

    public Iterator<Object> valueIterator() {
        return new L(entries().iterator(), 1);
    }

    @Override // com.google.common.collect.T2
    public Collection<Object> values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    @Override // com.google.common.collect.T2
    public boolean putAll(Object obj, Iterable<Object> iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return !collection.isEmpty() && get(obj).addAll(collection);
        }
        Iterator<Object> it = iterable.iterator();
        return it.hasNext() && AbstractC1187a2.h(get(obj), it);
    }
}
