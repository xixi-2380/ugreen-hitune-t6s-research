package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface T2 {
    Map asMap();

    void clear();

    boolean containsEntry(Object obj, Object obj2);

    boolean containsKey(Object obj);

    boolean containsValue(Object obj);

    Collection entries();

    boolean equals(Object obj);

    Collection get(Object obj);

    int hashCode();

    boolean isEmpty();

    Set keySet();

    InterfaceC1208e3 keys();

    boolean put(Object obj, Object obj2);

    boolean putAll(T2 t3);

    boolean putAll(Object obj, Iterable iterable);

    boolean remove(Object obj, Object obj2);

    Collection removeAll(Object obj);

    Collection replaceValues(Object obj, Iterable iterable);

    int size();

    Collection values();
}
