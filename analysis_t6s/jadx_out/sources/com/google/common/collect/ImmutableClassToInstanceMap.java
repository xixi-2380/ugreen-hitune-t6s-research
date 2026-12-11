package com.google.common.collect;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class ImmutableClassToInstanceMap<B> extends G0 implements Map, Serializable {
    private static final ImmutableClassToInstanceMap<Object> EMPTY = new ImmutableClassToInstanceMap<>(ImmutableMap.of());
    private final ImmutableMap<Class<? extends B>, B> delegate;

    public static <B> X0 builder() {
        X0 x1 = new X0();
        ImmutableMap.builder();
        return x1;
    }

    public static <B, S extends B> ImmutableClassToInstanceMap<B> copyOf(Map<? extends Class<? extends S>, ? extends S> map) {
        if (map instanceof ImmutableClassToInstanceMap) {
            return (ImmutableClassToInstanceMap) map;
        }
        C1216g1 c1216g1Builder = ImmutableMap.builder();
        for (Map.Entry<? extends Class<? extends S>, ? extends S> entry : map.entrySet()) {
            Class<? extends S> key = entry.getKey();
            S value = entry.getValue();
            Map map2 = com.google.common.primitives.i.f22042a;
            key.getClass();
            Class<? extends S> cls = (Class) com.google.common.primitives.i.f22042a.get(key);
            if (cls == null) {
                cls = key;
            }
            c1216g1Builder.g(key, cls.cast(value));
        }
        ImmutableMap immutableMapD = c1216g1Builder.d();
        return immutableMapD.isEmpty() ? of() : new ImmutableClassToInstanceMap<>(immutableMapD);
    }

    public static <B> ImmutableClassToInstanceMap<B> of() {
        return (ImmutableClassToInstanceMap<B>) EMPTY;
    }

    public <T extends B> T getInstance(Class<T> cls) {
        ImmutableMap<Class<? extends B>, B> immutableMap = this.delegate;
        cls.getClass();
        return immutableMap.get(cls);
    }

    @Deprecated
    public <T extends B> T putInstance(Class<T> cls, T t3) {
        throw new UnsupportedOperationException();
    }

    public Object readResolve() {
        return isEmpty() ? of() : this;
    }

    private ImmutableClassToInstanceMap(ImmutableMap<Class<? extends B>, B> immutableMap) {
        this.delegate = immutableMap;
    }

    public static <B, T extends B> ImmutableClassToInstanceMap<B> of(Class<T> cls, T t3) {
        return new ImmutableClassToInstanceMap<>(ImmutableMap.of(cls, t3));
    }

    @Override // com.google.common.collect.K0
    public Map<Class<? extends B>, B> delegate() {
        return this.delegate;
    }
}
