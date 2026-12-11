package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements Y1 {
    private static final long serialVersionUID = 0;

    @RetainedWith
    private transient ImmutableListMultimap<V, K> inverse;

    public ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> immutableMap, int i3) {
        super(immutableMap, i3);
    }

    public static <K, V> C1201d1 builder() {
        return new C1201d1();
    }

    public static <K, V> C1201d1 builderWithExpectedKeys(int i3) {
        AbstractC1187a2.o(i3, "expectedKeys");
        return new C1201d1(i3);
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(T2 t3) {
        if (t3.isEmpty()) {
            return of();
        }
        if (t3 instanceof ImmutableListMultimap) {
            ImmutableListMultimap<K, V> immutableListMultimap = (ImmutableListMultimap) t3;
            if (!immutableListMultimap.isPartialView()) {
                return immutableListMultimap;
            }
        }
        return fromMapEntries(t3.asMap().entrySet(), null);
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> flatteningToImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        Collector collector = AbstractC1230j0.f21886a;
        function.getClass();
        function2.getClass();
        C1200d0 c1200d0 = new C1200d0(function, 0);
        C1200d0 c1200d1 = new C1200d0(function2, 1);
        AbstractC1187a2.o(8, "expectedKeys");
        U2 u3 = new U2();
        AbstractC1187a2.o(2, "expectedValuesPerKey");
        int i3 = 4;
        return Collectors.collectingAndThen(Collector.of(new D9.c(new W2(u3), 1), new C1195c0(c1200d0, c1200d1, i3), new Z(10), new Collector.Characteristics[0]), new C1185a0(i3));
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapBuilderEntries(Collection<? extends Map.Entry<K, Z0>> collection, Comparator<? super V> comparator) {
        ImmutableList immutableListAsImmutableList;
        if (collection.isEmpty()) {
            return of();
        }
        C1216g1 c1216g1 = new C1216g1(collection.size());
        int size = 0;
        for (Map.Entry<K, Z0> entry : collection) {
            K key = entry.getKey();
            C1196c1 c1196c1 = (C1196c1) entry.getValue();
            if (comparator == null) {
                immutableListAsImmutableList = c1196c1.b();
            } else {
                c1196c1.c = true;
                Arrays.sort(c1196c1.f21782a, 0, c1196c1.f21783b, comparator);
                immutableListAsImmutableList = ImmutableList.asImmutableList(c1196c1.f21782a, c1196c1.f21783b);
            }
            c1216g1.g(key, immutableListAsImmutableList);
            size += immutableListAsImmutableList.size();
        }
        return new ImmutableListMultimap<>(c1216g1.b(true), size);
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        C1216g1 c1216g1 = new C1216g1(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            ImmutableList immutableListCopyOf = comparator == null ? ImmutableList.copyOf((Collection) value) : ImmutableList.sortedCopyOf(comparator, value);
            if (!immutableListCopyOf.isEmpty()) {
                c1216g1.g(key, immutableListCopyOf);
                size = immutableListCopyOf.size() + size;
            }
        }
        return new ImmutableListMultimap<>(c1216g1.b(true), size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImmutableListMultimap<V, K> invert() {
        C1201d1 c1201d1Builder = builder();
        n4 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c1201d1Builder.h(entry.getValue(), entry.getKey());
        }
        ImmutableListMultimap<V, K> immutableListMultimapG = c1201d1Builder.g();
        immutableListMultimapG.inverse = this;
        return immutableListMultimapG;
    }

    public static <K, V> ImmutableListMultimap<K, V> of() {
        return EmptyImmutableListMultimap.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i3 = objectInputStream.readInt();
        if (i3 < 0) {
            throw new InvalidObjectException(p167n.B.b(i3, "Invalid key count "));
        }
        C1216g1 c1216g1Builder = ImmutableMap.builder();
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i12 = objectInputStream.readInt();
            if (i12 <= 0) {
                throw new InvalidObjectException(p167n.B.b(i12, "Invalid value count "));
            }
            C1196c1 c1196c1Builder = ImmutableList.builder();
            for (int i13 = 0; i13 < i12; i13++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                c1196c1Builder.d(object2);
            }
            c1216g1Builder.g(object, c1196c1Builder.b());
            i10 += i12;
        }
        try {
            AbstractC1251n1.f21929a.a(this, c1216g1Builder.d());
            L3 l3 = AbstractC1251n1.f21930b;
            l3.getClass();
            try {
                ((Field) l3.f21699b).set(this, Integer.valueOf(i10));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        } catch (IllegalArgumentException e11) {
            throw ((InvalidObjectException) new InvalidObjectException(e11.getMessage()).initCause(e11));
        }
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> toImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Collector collector = AbstractC1230j0.f21886a;
        com.google.common.base.y.l(function, "keyFunction");
        com.google.common.base.y.l(function2, "valueFunction");
        return Collector.of(new C1210f0(7), new C1195c0(function, function2, 2), new Z(8), new C1185a0(11), new Collector.Characteristics[0]);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        AbstractC1187a2.o0(this, objectOutputStream);
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v3) {
        C1201d1 c1201d1Builder = builder();
        c1201d1Builder.h(k, v3);
        return c1201d1Builder.g();
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableListMultimap<V, K> inverse() {
        ImmutableListMultimap<V, K> immutableListMultimap = this.inverse;
        if (immutableListMultimap != null) {
            return immutableListMultimap;
        }
        ImmutableListMultimap<V, K> immutableListMultimapInvert = invert();
        this.inverse = immutableListMultimapInvert;
        return immutableListMultimapInvert;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.T2
    public ImmutableList<V> get(K k) {
        ImmutableList<V> immutableList = (ImmutableList) this.map.get(k);
        return immutableList == null ? ImmutableList.of() : immutableList;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.T2
    @Deprecated
    public final ImmutableList<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.T2
    @Deprecated
    public final ImmutableList<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v3, K k2, V v8) {
        C1201d1 c1201d1Builder = builder();
        c1201d1Builder.h(k, v3);
        c1201d1Builder.h(k2, v8);
        return c1201d1Builder.g();
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        C1201d1 c1201d1 = new C1201d1();
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            c1201d1.e(it.next());
        }
        return c1201d1.g();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10) {
        C1201d1 c1201d1Builder = builder();
        c1201d1Builder.h(k, v3);
        c1201d1Builder.h(k2, v8);
        c1201d1Builder.h(k10, v10);
        return c1201d1Builder.g();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11) {
        C1201d1 c1201d1Builder = builder();
        c1201d1Builder.h(k, v3);
        c1201d1Builder.h(k2, v8);
        c1201d1Builder.h(k10, v10);
        c1201d1Builder.h(k11, v11);
        return c1201d1Builder.g();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12) {
        C1201d1 c1201d1Builder = builder();
        c1201d1Builder.h(k, v3);
        c1201d1Builder.h(k2, v8);
        c1201d1Builder.h(k10, v10);
        c1201d1Builder.h(k11, v11);
        c1201d1Builder.h(k12, v12);
        return c1201d1Builder.g();
    }
}
