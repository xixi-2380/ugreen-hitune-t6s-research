package com.facebook.common.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ImmutableMap<K, V> extends HashMap<K, V> {
    private ImmutableMap(Map<? extends K, ? extends V> map) {
        super(map);
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        return new ImmutableMap<>(map);
    }

    public static <K, V> Map<K, V> of() {
        return Collections.unmodifiableMap(new HashMap());
    }

    public static <K, V> Map<K, V> of(K k, V v3) {
        HashMap map = new HashMap(1);
        map.put(k, v3);
        return Collections.unmodifiableMap(map);
    }

    public static <K, V> Map<K, V> of(K k, V v3, K k2, V v8) {
        HashMap map = new HashMap(2);
        map.put(k, v3);
        map.put(k2, v8);
        return Collections.unmodifiableMap(map);
    }

    public static <K, V> Map<K, V> of(K k, V v3, K k2, V v8, K k10, V v10) {
        HashMap map = new HashMap(3);
        map.put(k, v3);
        map.put(k2, v8);
        map.put(k10, v10);
        return Collections.unmodifiableMap(map);
    }

    public static <K, V> Map<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11) {
        HashMap map = new HashMap(4);
        map.put(k, v3);
        map.put(k2, v8);
        map.put(k10, v10);
        map.put(k11, v11);
        return Collections.unmodifiableMap(map);
    }

    public static <K, V> Map<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12) {
        HashMap map = new HashMap(5);
        map.put(k, v3);
        map.put(k2, v8);
        map.put(k10, v10);
        map.put(k11, v11);
        map.put(k12, v12);
        return Collections.unmodifiableMap(map);
    }

    public static <K, V> Map<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        HashMap map = new HashMap(6);
        map.put(k, v3);
        map.put(k2, v8);
        map.put(k10, v10);
        map.put(k11, v11);
        map.put(k12, v12);
        map.put(k13, v13);
        return Collections.unmodifiableMap(map);
    }
}
