package io.netty.util.collection;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface ShortObjectMap<V> extends Map<Short, V> {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface PrimitiveEntry<V> {
        short key();

        void setValue(V v3);

        V value();
    }

    boolean containsKey(short s10);

    Iterable<PrimitiveEntry<V>> entries();

    V get(short s10);

    V put(short s10, V v3);

    V remove(short s10);
}
