package io.netty.util.collection;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface IntObjectMap<V> extends Map<Integer, V> {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface PrimitiveEntry<V> {
        int key();

        void setValue(V v3);

        V value();
    }

    boolean containsKey(int i3);

    Iterable<PrimitiveEntry<V>> entries();

    V get(int i3);

    V put(int i3, V v3);

    V remove(int i3);
}
