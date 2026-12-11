package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.K0;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: com.google.common.cache.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1172k extends K0 implements InterfaceC1164c {
    @Override // com.google.common.cache.InterfaceC1164c
    public ConcurrentMap<Object, Object> asMap() {
        return delegate().asMap();
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public void cleanUp() {
        delegate().cleanUp();
    }

    @Override // com.google.common.collect.K0
    public abstract InterfaceC1164c delegate();

    @Override // com.google.common.cache.InterfaceC1164c
    public Object get(Object obj, Callable<Object> callable) throws ExecutionException {
        return delegate().get(obj, callable);
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public ImmutableMap<Object, Object> getAllPresent(Iterable<? extends Object> iterable) {
        return delegate().getAllPresent(iterable);
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public Object getIfPresent(Object obj) {
        return delegate().getIfPresent(obj);
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public void invalidate(Object obj) {
        delegate().invalidate(obj);
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public void invalidateAll(Iterable<? extends Object> iterable) {
        delegate().invalidateAll(iterable);
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public void put(Object obj, Object obj2) {
        delegate().put(obj, obj2);
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public void putAll(Map<Object, Object> map) {
        delegate().putAll(map);
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public long size() {
        return delegate().size();
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public C1171j stats() {
        return delegate().stats();
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public void invalidateAll() {
        delegate().invalidateAll();
    }
}
