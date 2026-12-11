package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class LocalCache$LocalLoadingCache<K, V> extends LocalCache$LocalManualCache<K, V> implements InterfaceC1173l {
    private static final long serialVersionUID = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalCache$LocalLoadingCache(C1168g c1168g, AbstractC1170i abstractC1170i) {
        super(new M(c1168g, abstractC1170i), null);
        abstractC1170i.getClass();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use LoadingSerializationProxy");
    }

    @Override // com.google.common.cache.InterfaceC1173l, com.google.common.base.p
    public final V apply(K k) {
        return getUnchecked(k);
    }

    @Override // com.google.common.cache.InterfaceC1173l
    public V get(K k) throws ExecutionException {
        M m2 = this.localCache;
        AbstractC1170i abstractC1170i = m2.f21570r;
        k.getClass();
        int iD = m2.d(k);
        return (V) m2.g(iD).get(k, iD, abstractC1170i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.cache.InterfaceC1173l
    public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
        M m2 = this.localCache;
        AbstractC1170i abstractC1170i = m2.f21570r;
        InterfaceC1163b interfaceC1163b = m2.f21569q;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i3 = 0;
        int i10 = 0;
        for (K k : iterable) {
            Object obj = m2.get(k);
            if (!linkedHashMap.containsKey(k)) {
                linkedHashMap.put(k, obj);
                if (obj == null) {
                    i10++;
                    linkedHashSet.add(k);
                } else {
                    i3++;
                }
            }
        }
        try {
            if (!linkedHashSet.isEmpty()) {
                try {
                    Map mapF = m2.f(Collections.unmodifiableSet(linkedHashSet), abstractC1170i);
                    for (Object obj2 : linkedHashSet) {
                        Object obj3 = mapF.get(obj2);
                        if (obj3 == null) {
                            throw new CacheLoader$InvalidCacheLoadException("loadAll failed to return a value for " + obj2);
                        }
                        linkedHashMap.put(obj2, obj3);
                    }
                } catch (CacheLoader$UnsupportedLoadingOperationException unused) {
                    for (Object obj4 : linkedHashSet) {
                        i10--;
                        obj4.getClass();
                        int iD = m2.d(obj4);
                        linkedHashMap.put(obj4, m2.g(iD).get(obj4, iD, abstractC1170i));
                    }
                }
            }
            ImmutableMap<K, V> immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMap);
            interfaceC1163b.a(i3);
            interfaceC1163b.b(i10);
            return immutableMapCopyOf;
        } catch (Throwable th) {
            interfaceC1163b.a(i3);
            interfaceC1163b.b(i10);
            throw th;
        }
    }

    @Override // com.google.common.cache.InterfaceC1173l
    public V getUnchecked(K k) {
        try {
            return get(k);
        } catch (ExecutionException e10) {
            throw new UncheckedExecutionException(e10.getCause());
        }
    }

    @Override // com.google.common.cache.InterfaceC1173l
    public void refresh(K k) {
        M m2 = this.localCache;
        m2.getClass();
        k.getClass();
        int iD = m2.d(k);
        m2.g(iD).refresh(k, iD, m2.f21570r, false);
    }

    @Override // com.google.common.cache.LocalCache$LocalManualCache
    public Object writeReplace() {
        return new LocalCache$LoadingSerializationProxy(this.localCache);
    }
}
