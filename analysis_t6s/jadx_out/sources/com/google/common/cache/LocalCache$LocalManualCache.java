package com.google.common.cache;

import com.google.common.collect.C1216g1;
import com.google.common.collect.ImmutableMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class LocalCache$LocalManualCache<K, V> implements InterfaceC1164c, Serializable {
    private static final long serialVersionUID = 1;
    final M localCache;

    public /* synthetic */ LocalCache$LocalManualCache(M m2, C1174m c1174m) {
        this(m2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use ManualSerializationProxy");
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public ConcurrentMap<K, V> asMap() {
        return this.localCache;
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public void cleanUp() {
        for (LocalCache$Segment localCache$Segment : this.localCache.c) {
            localCache$Segment.cleanUp();
        }
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public V get(K k, Callable<? extends V> callable) throws ExecutionException {
        callable.getClass();
        M m2 = this.localCache;
        C1182v c1182v = new C1182v(callable);
        m2.getClass();
        k.getClass();
        int iD = m2.d(k);
        return (V) m2.g(iD).get(k, iD, c1182v);
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public ImmutableMap<K, V> getAllPresent(Iterable<?> iterable) {
        M m2 = this.localCache;
        InterfaceC1163b interfaceC1163b = m2.f21569q;
        C1216g1 c1216g1Builder = ImmutableMap.builder();
        int i3 = 0;
        int i10 = 0;
        for (Object obj : iterable) {
            Object obj2 = m2.get(obj);
            if (obj2 == null) {
                i10++;
            } else {
                c1216g1Builder.g(obj, obj2);
                i3++;
            }
        }
        interfaceC1163b.a(i3);
        interfaceC1163b.b(i10);
        return c1216g1Builder.c();
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public V getIfPresent(Object obj) {
        M m2 = this.localCache;
        InterfaceC1163b interfaceC1163b = m2.f21569q;
        obj.getClass();
        int iD = m2.d(obj);
        V v3 = (V) m2.g(iD).get(obj, iD);
        if (v3 == null) {
            interfaceC1163b.b(1);
            return v3;
        }
        interfaceC1163b.a(1);
        return v3;
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public void invalidate(Object obj) {
        obj.getClass();
        this.localCache.remove(obj);
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public void invalidateAll(Iterable<?> iterable) {
        M m2 = this.localCache;
        m2.getClass();
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            m2.remove(it.next());
        }
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public void put(K k, V v3) {
        this.localCache.put(k, v3);
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public void putAll(Map<? extends K, ? extends V> map) {
        this.localCache.putAll(map);
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public long size() {
        long jMax = 0;
        for (LocalCache$Segment localCache$Segment : this.localCache.c) {
            jMax += (long) Math.max(0, localCache$Segment.count);
        }
        return jMax;
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public C1171j stats() {
        C1162a c1162a = new C1162a();
        c1162a.g(this.localCache.f21569q);
        for (LocalCache$Segment localCache$Segment : this.localCache.c) {
            c1162a.g(localCache$Segment.statsCounter);
        }
        return c1162a.f();
    }

    public Object writeReplace() {
        return new LocalCache$ManualSerializationProxy(this.localCache);
    }

    public LocalCache$LocalManualCache(C1168g c1168g) {
        this(new M(c1168g, null));
    }

    private LocalCache$LocalManualCache(M m2) {
        this.localCache = m2;
    }

    @Override // com.google.common.cache.InterfaceC1164c
    public void invalidateAll() {
        this.localCache.clear();
    }
}
