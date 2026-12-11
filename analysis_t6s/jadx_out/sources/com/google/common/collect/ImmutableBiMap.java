package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ImmutableBiMap<K, V> extends ImmutableMap<K, V> implements X {
    private static final long serialVersionUID = 912559;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
        private static final long serialVersionUID = 0;

        public SerializedForm(ImmutableBiMap<K, V> immutableBiMap) {
            super(immutableBiMap);
        }

        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        public V0 makeBuilder(int i3) {
            return new V0(i3);
        }
    }

    public static <K, V> V0 builder() {
        return new V0(4);
    }

    public static <K, V> V0 builderWithExpectedSize(int i3) {
        AbstractC1187a2.o(i3, "expectedSize");
        return new V0(i3);
    }

    public static <K, V> ImmutableBiMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if (map instanceof ImmutableBiMap) {
            ImmutableBiMap<K, V> immutableBiMap = (ImmutableBiMap) map;
            if (!immutableBiMap.isPartialView()) {
                return immutableBiMap;
            }
        }
        return copyOf((Iterable) map.entrySet());
    }

    public static <K, V> ImmutableBiMap<K, V> of() {
        return RegularImmutableBiMap.EMPTY;
    }

    @SafeVarargs
    public static <K, V> ImmutableBiMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf((Iterable) Arrays.asList(entryArr));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K, V> Collector<T, ?, ImmutableBiMap<K, V>> toImmutableBiMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Collector collector = AbstractC1230j0.f21886a;
        function.getClass();
        function2.getClass();
        C1210f0 c1210f0 = new C1210f0(10);
        C1195c0 c1195c0 = new C1195c0(function, function2, 6);
        int i3 = 0;
        return Collector.of(c1210f0, c1195c0, new Z(i3), new C1185a0(i3), new Collector.Characteristics[0]);
    }

    @Deprecated
    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.X
    @Deprecated
    public final V forcePut(K k, V v3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.X
    public abstract ImmutableBiMap<V, K> inverse();

    @Override // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v3) {
        AbstractC1187a2.n(k, v3);
        return new RegularImmutableBiMap(new Object[]{k, v3}, 1);
    }

    @Deprecated
    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet<V> createValues() {
        throw new AssertionError("should never be called");
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v3, K k2, V v8) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        return new RegularImmutableBiMap(new Object[]{k, v3, k2, v8}, 2);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public ImmutableSet<V> values() {
        return inverse().keySet();
    }

    public static <K, V> ImmutableBiMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        V0 v1 = new V0(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        v1.m(iterable);
        return v1.d();
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        return new RegularImmutableBiMap(new Object[]{k, v3, k2, v8, k10, v10}, 3);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        return new RegularImmutableBiMap(new Object[]{k, v3, k2, v8, k10, v10, k11, v11}, 4);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        AbstractC1187a2.n(k12, v12);
        return new RegularImmutableBiMap(new Object[]{k, v3, k2, v8, k10, v10, k11, v11, k12, v12}, 5);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        AbstractC1187a2.n(k12, v12);
        AbstractC1187a2.n(k13, v13);
        return new RegularImmutableBiMap(new Object[]{k, v3, k2, v8, k10, v10, k11, v11, k12, v12, k13, v13}, 6);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        AbstractC1187a2.n(k12, v12);
        AbstractC1187a2.n(k13, v13);
        AbstractC1187a2.n(k14, v14);
        return new RegularImmutableBiMap(new Object[]{k, v3, k2, v8, k10, v10, k11, v11, k12, v12, k13, v13, k14, v14}, 7);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        AbstractC1187a2.n(k12, v12);
        AbstractC1187a2.n(k13, v13);
        AbstractC1187a2.n(k14, v14);
        AbstractC1187a2.n(k15, v15);
        return new RegularImmutableBiMap(new Object[]{k, v3, k2, v8, k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15}, 8);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        AbstractC1187a2.n(k12, v12);
        AbstractC1187a2.n(k13, v13);
        AbstractC1187a2.n(k14, v14);
        AbstractC1187a2.n(k15, v15);
        AbstractC1187a2.n(k16, v16);
        return new RegularImmutableBiMap(new Object[]{k, v3, k2, v8, k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16}, 9);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        AbstractC1187a2.n(k12, v12);
        AbstractC1187a2.n(k13, v13);
        AbstractC1187a2.n(k14, v14);
        AbstractC1187a2.n(k15, v15);
        AbstractC1187a2.n(k16, v16);
        AbstractC1187a2.n(k17, v17);
        return new RegularImmutableBiMap(new Object[]{k, v3, k2, v8, k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17}, 10);
    }
}
