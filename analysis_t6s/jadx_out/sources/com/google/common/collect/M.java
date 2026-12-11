package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class M implements T3 {
    private transient Set<S3> cellSet;
    private transient Collection<Object> values;

    public abstract Iterator cellIterator();

    @Override // com.google.common.collect.T3
    public Set cellSet() {
        Set<S3> set = this.cellSet;
        if (set != null) {
            return set;
        }
        Set<S3> setCreateCellSet = createCellSet();
        this.cellSet = setCreateCellSet;
        return setCreateCellSet;
    }

    public Set<S3> createCellSet() {
        return new C1240l0(this, 2);
    }

    public Collection<Object> createValues() {
        return new C1245m0(this, 2);
    }

    @Override // com.google.common.collect.T3
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof T3) {
            return cellSet().equals(((T3) obj).cellSet());
        }
        return false;
    }

    @Override // com.google.common.collect.T3
    public int hashCode() {
        return cellSet().hashCode();
    }

    @Override // com.google.common.collect.T3
    public void putAll(T3 t3) {
        for (S3 s10 : t3.cellSet()) {
            put(s10.getRowKey(), s10.getColumnKey(), s10.getValue());
        }
    }

    public String toString() {
        return rowMap().toString();
    }

    @Override // com.google.common.collect.T3
    public Collection values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<Object> valuesIterator() {
        return new L(cellSet().iterator(), 0);
    }
}
