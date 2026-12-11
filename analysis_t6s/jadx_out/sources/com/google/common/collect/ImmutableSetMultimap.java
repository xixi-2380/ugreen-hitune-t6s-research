package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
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
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements InterfaceC1302x3 {
    private static final long serialVersionUID = 0;
    private final transient ImmutableSet<V> emptySet;

    @RetainedWith
    private transient ImmutableSet<Map.Entry<K, V>> entries;

    @RetainedWith
    private transient ImmutableSetMultimap<V, K> inverse;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        @Weak
        private final transient ImmutableSetMultimap<K, V> multimap;

        public EntrySet(ImmutableSetMultimap<K, V> immutableSetMultimap) {
            this.multimap = immutableSetMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.multimap.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.multimap.size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public n4 iterator() {
            return this.multimap.entryIterator();
        }
    }

    public ImmutableSetMultimap(ImmutableMap<K, ImmutableSet<V>> immutableMap, int i3, Comparator<? super V> comparator) {
        super(immutableMap, i3);
        this.emptySet = emptySet(comparator);
    }

    public static <K, V> C1295w1 builder() {
        return new C1295w1();
    }

    public static <K, V> C1295w1 builderWithExpectedKeys(int i3) {
        AbstractC1187a2.o(i3, "expectedKeys");
        return new C1295w1(i3);
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(T2 t3) {
        return copyOf(t3, null);
    }

    private static <V> ImmutableSet<V> emptySet(Comparator<? super V> comparator) {
        return comparator == null ? ImmutableSet.of() : ImmutableSortedSet.emptySet(comparator);
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> flatteningToImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        Collector collector = AbstractC1230j0.f21886a;
        function.getClass();
        function2.getClass();
        C1200d0 c1200d0 = new C1200d0(function, 2);
        C1200d0 c1200d1 = new C1200d0(function2, 3);
        AbstractC1187a2.o(8, "expectedKeys");
        AbstractC1187a2.o(2, "expectedValuesPerKey");
        return Collectors.collectingAndThen(Collector.of(new C1210f0(new X2()), new C1195c0(c1200d0, c1200d1, 4), new Z(10), new Collector.Characteristics[0]), new C1185a0(6));
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapBuilderEntries(Collection<? extends Map.Entry<K, Z0>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        C1216g1 c1216g1 = new C1216g1(collection.size());
        int size = 0;
        for (Map.Entry<K, Z0> entry : collection) {
            K key = entry.getKey();
            ImmutableSet immutableSetValueSet = valueSet(comparator, ((C1290v1) entry.getValue()).b());
            if (!immutableSetValueSet.isEmpty()) {
                c1216g1.g(key, immutableSetValueSet);
                size = immutableSetValueSet.size() + size;
            }
        }
        return new ImmutableSetMultimap<>(c1216g1.b(true), size, comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        C1216g1 c1216g1 = new C1216g1(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            ImmutableSet immutableSetValueSet = valueSet(comparator, entry.getValue());
            if (!immutableSetValueSet.isEmpty()) {
                c1216g1.g(key, immutableSetValueSet);
                size = immutableSetValueSet.size() + size;
            }
        }
        return new ImmutableSetMultimap<>(c1216g1.b(true), size, comparator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImmutableSetMultimap<V, K> invert() {
        C1295w1 c1295w1Builder = builder();
        n4 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c1295w1Builder.h(entry.getValue(), entry.getKey());
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapG = c1295w1Builder.g();
        immutableSetMultimapG.inverse = this;
        return immutableSetMultimapG;
    }

    public static <K, V> ImmutableSetMultimap<K, V> of() {
        return EmptyImmutableSetMultimap.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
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
            C1290v1 c1290v1ValuesBuilder = valuesBuilder(comparator);
            for (int i13 = 0; i13 < i12; i13++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                c1290v1ValuesBuilder.a(object2);
            }
            ImmutableSet immutableSetB = c1290v1ValuesBuilder.b();
            if (immutableSetB.size() != i12) {
                throw new InvalidObjectException(androidx.media3.common.d.f(object, "Duplicate key-value pairs exist for key "));
            }
            c1216g1Builder.g(object, immutableSetB);
            i10 += i12;
        }
        try {
            AbstractC1251n1.f21929a.a(this, c1216g1Builder.d());
            L3 l3 = AbstractC1251n1.f21930b;
            l3.getClass();
            try {
                ((Field) l3.f21699b).set(this, Integer.valueOf(i10));
                AbstractC1300x1.f21984a.a(this, emptySet(comparator));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        } catch (IllegalArgumentException e11) {
            throw ((InvalidObjectException) new InvalidObjectException(e11.getMessage()).initCause(e11));
        }
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> toImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Collector collector = AbstractC1230j0.f21886a;
        com.google.common.base.y.l(function, "keyFunction");
        com.google.common.base.y.l(function2, "valueFunction");
        return Collector.of(new C1210f0(8), new C1195c0(function, function2, 3), new Z(9), new C1185a0(12), new Collector.Characteristics[0]);
    }

    private static <V> ImmutableSet<V> valueSet(Comparator<? super V> comparator, Collection<? extends V> collection) {
        return comparator == null ? ImmutableSet.copyOf((Collection) collection) : ImmutableSortedSet.copyOf((Comparator) comparator, (Collection) collection);
    }

    private static <V> C1290v1 valuesBuilder(Comparator<? super V> comparator) {
        return comparator == null ? new C1290v1(4) : new C1(comparator);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        AbstractC1187a2.o0(this, objectOutputStream);
    }

    public Comparator<? super V> valueComparator() {
        ImmutableSet<V> immutableSet = this.emptySet;
        if (immutableSet instanceof ImmutableSortedSet) {
            return ((ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        C1295w1 c1295w1 = new C1295w1();
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            c1295w1.e(it.next());
        }
        return c1295w1.g();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v3) {
        C1295w1 c1295w1Builder = builder();
        c1295w1Builder.h(k, v3);
        return c1295w1Builder.g();
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableSetMultimap<V, K> inverse() {
        ImmutableSetMultimap<V, K> immutableSetMultimap = this.inverse;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapInvert = invert();
        this.inverse = immutableSetMultimapInvert;
        return immutableSetMultimapInvert;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.B, com.google.common.collect.T2
    public ImmutableSet<Map.Entry<K, V>> entries() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.entries;
        if (immutableSet != null) {
            return immutableSet;
        }
        EntrySet entrySet = new EntrySet(this);
        this.entries = entrySet;
        return entrySet;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.T2
    public ImmutableSet<V> get(K k) {
        return (ImmutableSet) com.google.common.base.y.w((ImmutableSet) this.map.get(k), this.emptySet);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.T2
    @Deprecated
    public final ImmutableSet<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.T2
    @Deprecated
    public final ImmutableSet<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v3, K k2, V v8) {
        C1295w1 c1295w1Builder = builder();
        c1295w1Builder.h(k, v3);
        c1295w1Builder.h(k2, v8);
        return c1295w1Builder.g();
    }

    private static <K, V> ImmutableSetMultimap<K, V> copyOf(T2 t3, Comparator<? super V> comparator) {
        t3.getClass();
        if (t3.isEmpty() && comparator == null) {
            return of();
        }
        if (t3 instanceof ImmutableSetMultimap) {
            ImmutableSetMultimap<K, V> immutableSetMultimap = (ImmutableSetMultimap) t3;
            if (!immutableSetMultimap.isPartialView()) {
                return immutableSetMultimap;
            }
        }
        return fromMapEntries(t3.asMap().entrySet(), comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10) {
        C1295w1 c1295w1Builder = builder();
        c1295w1Builder.h(k, v3);
        c1295w1Builder.h(k2, v8);
        c1295w1Builder.h(k10, v10);
        return c1295w1Builder.g();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11) {
        C1295w1 c1295w1Builder = builder();
        c1295w1Builder.h(k, v3);
        c1295w1Builder.h(k2, v8);
        c1295w1Builder.h(k10, v10);
        c1295w1Builder.h(k11, v11);
        return c1295w1Builder.g();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12) {
        C1295w1 c1295w1Builder = builder();
        c1295w1Builder.h(k, v3);
        c1295w1Builder.h(k2, v8);
        c1295w1Builder.h(k10, v10);
        c1295w1Builder.h(k11, v11);
        c1295w1Builder.h(k12, v12);
        return c1295w1Builder.g();
    }
}
