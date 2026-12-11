package com.google.common.collect;

import java.util.Collections;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Tables$UnmodifiableRowSortedMap<R, C, V> extends Tables$UnmodifiableTable<R, C, V> implements InterfaceC1297w3 {
    private static final long serialVersionUID = 0;

    public Tables$UnmodifiableRowSortedMap(InterfaceC1297w3 interfaceC1297w3) {
        super(interfaceC1297w3);
    }

    @Override // com.google.common.collect.Tables$UnmodifiableTable, com.google.common.collect.T3
    public SortedSet<R> rowKeySet() {
        return Collections.unmodifiableSortedSet(delegate().rowKeySet());
    }

    @Override // com.google.common.collect.Tables$UnmodifiableTable, com.google.common.collect.T3
    public SortedMap<R, Map<C, V>> rowMap() {
        return Collections.unmodifiableSortedMap(new P2(delegate().rowMap(), new L3(AbstractC1187a2.f21793a, 3)));
    }

    @Override // com.google.common.collect.Tables$UnmodifiableTable, com.google.common.collect.K0
    public InterfaceC1297w3 delegate() {
        return (InterfaceC1297w3) super.delegate();
    }
}
