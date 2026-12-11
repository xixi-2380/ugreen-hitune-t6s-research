package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class P0 extends K0 implements T3 {
    @Override // com.google.common.collect.T3
    public boolean contains(Object obj, Object obj2) {
        return delegate().contains(obj, obj2);
    }

    @Override // com.google.common.collect.T3
    public boolean containsColumn(Object obj) {
        return delegate().containsColumn(obj);
    }

    @Override // com.google.common.collect.T3
    public boolean containsRow(Object obj) {
        return delegate().containsRow(obj);
    }

    @Override // com.google.common.collect.T3
    public boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    @Override // com.google.common.collect.K0
    public abstract T3 delegate();

    @Override // com.google.common.collect.T3
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // com.google.common.collect.T3
    public Object get(Object obj, Object obj2) {
        return delegate().get(obj, obj2);
    }

    @Override // com.google.common.collect.T3
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // com.google.common.collect.T3
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    @Override // com.google.common.collect.T3
    public int size() {
        return delegate().size();
    }
}
