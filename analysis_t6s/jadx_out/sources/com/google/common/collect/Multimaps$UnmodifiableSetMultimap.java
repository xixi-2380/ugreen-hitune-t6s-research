package com.google.common.collect;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Multimaps$UnmodifiableSetMultimap<K, V> extends Multimaps$UnmodifiableMultimap<K, V> implements InterfaceC1302x3 {
    private static final long serialVersionUID = 0;

    public Multimaps$UnmodifiableSetMultimap(InterfaceC1302x3 interfaceC1302x3) {
        super(interfaceC1302x3);
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.T2
    public Set<Map.Entry<K, V>> entries() {
        return new R2(Collections.unmodifiableSet(delegate().entries()));
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.T2
    public Set<V> get(K k) {
        return Collections.unmodifiableSet(delegate().get((Object) k));
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.T2
    public Set<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.T2
    public Set<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.K0
    public InterfaceC1302x3 delegate() {
        return (InterfaceC1302x3) super.delegate();
    }
}
