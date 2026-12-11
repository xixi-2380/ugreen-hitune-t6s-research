package io.netty.util.collection;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface ByteObjectMap<V> extends Map<Byte, V> {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface PrimitiveEntry<V> {
        byte key();

        void setValue(V v3);

        V value();
    }

    boolean containsKey(byte b10);

    Iterable<PrimitiveEntry<V>> entries();

    V get(byte b10);

    V put(byte b10, V v3);

    V remove(byte b10);
}
