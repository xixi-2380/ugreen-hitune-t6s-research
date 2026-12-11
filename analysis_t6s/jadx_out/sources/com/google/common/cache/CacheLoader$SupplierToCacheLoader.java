package com.google.common.cache;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class CacheLoader$SupplierToCacheLoader<V> extends AbstractC1170i implements Serializable {
    private static final long serialVersionUID = 0;
    private final com.google.common.base.C computingSupplier;

    public CacheLoader$SupplierToCacheLoader(com.google.common.base.C c) {
        c.getClass();
        this.computingSupplier = c;
    }

    @Override // com.google.common.cache.AbstractC1170i
    public V load(Object obj) {
        obj.getClass();
        return (V) this.computingSupplier.get();
    }
}
