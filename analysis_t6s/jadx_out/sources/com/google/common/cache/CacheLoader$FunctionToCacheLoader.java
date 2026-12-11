package com.google.common.cache;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class CacheLoader$FunctionToCacheLoader<K, V> extends AbstractC1170i implements Serializable {
    private static final long serialVersionUID = 0;
    private final com.google.common.base.p computingFunction;

    public CacheLoader$FunctionToCacheLoader(com.google.common.base.p pVar) {
        pVar.getClass();
        this.computingFunction = pVar;
    }

    @Override // com.google.common.cache.AbstractC1170i
    public V load(K k) {
        com.google.common.base.p pVar = this.computingFunction;
        k.getClass();
        return (V) pVar.apply(k);
    }
}
