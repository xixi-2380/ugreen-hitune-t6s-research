package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Tables$UnmodifiableTable<R, C, V> extends P0 implements Serializable {
    private static final long serialVersionUID = 0;
    final T3 delegate;

    public Tables$UnmodifiableTable(T3 t3) {
        t3.getClass();
        this.delegate = t3;
    }

    @Override // com.google.common.collect.T3
    public Set<S3> cellSet() {
        return Collections.unmodifiableSet(delegate().cellSet());
    }

    @Override // com.google.common.collect.T3
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T3
    public Map<R, V> column(C c) {
        return Collections.unmodifiableMap(delegate().column(c));
    }

    @Override // com.google.common.collect.T3
    public Set<C> columnKeySet() {
        return Collections.unmodifiableSet(delegate().columnKeySet());
    }

    @Override // com.google.common.collect.T3
    public Map<C, Map<R, V>> columnMap() {
        return Collections.unmodifiableMap(new O2(delegate().columnMap(), new L3(AbstractC1187a2.f21793a, 3)));
    }

    @Override // com.google.common.collect.T3
    public V put(R r3, C c, V v3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T3
    public void putAll(T3 t3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T3
    public V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T3
    public Map<C, V> row(R r3) {
        return Collections.unmodifiableMap(delegate().row(r3));
    }

    public Set<R> rowKeySet() {
        return Collections.unmodifiableSet(delegate().rowKeySet());
    }

    public Map<R, Map<C, V>> rowMap() {
        return Collections.unmodifiableMap(new O2(delegate().rowMap(), new L3(AbstractC1187a2.f21793a, 3)));
    }

    @Override // com.google.common.collect.T3
    public Collection<V> values() {
        return Collections.unmodifiableCollection(delegate().values());
    }

    @Override // com.google.common.collect.K0
    public T3 delegate() {
        return this.delegate;
    }
}
