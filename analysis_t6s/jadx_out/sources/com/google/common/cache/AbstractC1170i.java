package com.google.common.cache;

import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.common.cache.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1170i {
    public static <K, V> AbstractC1170i asyncReloading(AbstractC1170i abstractC1170i, Executor executor) {
        abstractC1170i.getClass();
        executor.getClass();
        return new C1169h(abstractC1170i, executor);
    }

    public static <K, V> AbstractC1170i from(com.google.common.base.p pVar) {
        return new CacheLoader$FunctionToCacheLoader(pVar);
    }

    public abstract Object load(Object obj);

    public Map<Object, Object> loadAll(Iterable<Object> iterable) throws Exception {
        throw new UnsupportedOperationException() { // from class: com.google.common.cache.CacheLoader$UnsupportedLoadingOperationException
        };
    }

    public com.google.common.util.concurrent.N reload(Object obj, Object obj2) throws Exception {
        obj.getClass();
        obj2.getClass();
        Object objLoad = load(obj);
        return objLoad == null ? com.google.common.util.concurrent.K.f22075b : new com.google.common.util.concurrent.K(objLoad);
    }

    public static <V> AbstractC1170i from(com.google.common.base.C c) {
        return new CacheLoader$SupplierToCacheLoader(c);
    }
}
