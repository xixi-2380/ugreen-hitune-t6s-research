package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class LocalCache$LoadingSerializationProxy<K, V> extends LocalCache$ManualSerializationProxy<K, V> implements InterfaceC1173l, Serializable {
    private static final long serialVersionUID = 1;
    transient InterfaceC1173l autoDelegate;

    public LocalCache$LoadingSerializationProxy(M m2) {
        super(m2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        C1168g c1168gRecreateCacheBuilder = recreateCacheBuilder();
        AbstractC1170i abstractC1170i = this.loader;
        c1168gRecreateCacheBuilder.a();
        this.autoDelegate = new LocalCache$LocalLoadingCache(c1168gRecreateCacheBuilder, abstractC1170i);
    }

    private Object readResolve() {
        return this.autoDelegate;
    }

    @Override // com.google.common.cache.InterfaceC1173l, com.google.common.base.p
    public V apply(K k) {
        return (V) this.autoDelegate.apply(k);
    }

    @Override // com.google.common.cache.InterfaceC1173l
    public V get(K k) throws ExecutionException {
        return (V) this.autoDelegate.get(k);
    }

    @Override // com.google.common.cache.InterfaceC1173l
    public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
        return this.autoDelegate.getAll(iterable);
    }

    @Override // com.google.common.cache.InterfaceC1173l
    public V getUnchecked(K k) {
        return (V) this.autoDelegate.getUnchecked(k);
    }

    @Override // com.google.common.cache.InterfaceC1173l
    public void refresh(K k) {
        this.autoDelegate.refresh(k);
    }
}
