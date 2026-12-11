package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {
    static final Map.Entry<?, ?>[] EMPTY_ENTRY_ARRAY = new Map.Entry[0];
    private static final long serialVersionUID = 912559;

    @RetainedWith
    private transient ImmutableSet<Map.Entry<K, V>> entrySet;

    @RetainedWith
    private transient ImmutableSet<K> keySet;
    private transient ImmutableSetMultimap<K, V> multimapView;

    @RetainedWith
    private transient ImmutableCollection<V> values;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class IteratorBasedImmutableMap<K, V> extends ImmutableMap<K, V> {
        @Override // com.google.common.collect.ImmutableMap
        public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
            return new ImmutableMapEntrySet<K, V>() { // from class: com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap.1EntrySetImpl
                @Override // com.google.common.collect.ImmutableMapEntrySet
                public ImmutableMap<K, V> map() {
                    return IteratorBasedImmutableMap.this;
                }

                @Override // com.google.common.collect.ImmutableMapEntrySet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
                public Object writeReplace() {
                    return super.writeReplace();
                }

                @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
                public n4 iterator() {
                    return IteratorBasedImmutableMap.this.entryIterator();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableMap
        public ImmutableSet<K> createKeySet() {
            return new ImmutableMapKeySet(this);
        }

        @Override // com.google.common.collect.ImmutableMap
        public ImmutableCollection<V> createValues() {
            return new ImmutableMapValues(this);
        }

        public abstract n4 entryIterator();

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.entrySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }

        @Override // com.google.common.collect.ImmutableMap
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class MapViewOfValuesAsSingletonSets extends IteratorBasedImmutableMap<K, ImmutableSet<V>> {
        private MapViewOfValuesAsSingletonSets() {
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public boolean containsKey(Object obj) {
            return ImmutableMap.this.containsKey(obj);
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        public ImmutableSet<K> createKeySet() {
            return ImmutableMap.this.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
        public n4 entryIterator() {
            return new C1226i1(ImmutableMap.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public int hashCode() {
            return ImmutableMap.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableMap
        public boolean isHashCodeFast() {
            return ImmutableMap.this.isHashCodeFast();
        }

        @Override // com.google.common.collect.ImmutableMap
        public boolean isPartialView() {
            return ImmutableMap.this.isPartialView();
        }

        @Override // java.util.Map
        public int size() {
            return ImmutableMap.this.size();
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        public Object writeReplace() {
            return super.writeReplace();
        }

        public /* synthetic */ MapViewOfValuesAsSingletonSets(ImmutableMap immutableMap, C1206e1 c1206e1) {
            this();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public ImmutableSet<V> get(Object obj) {
            Object obj2 = ImmutableMap.this.get(obj);
            if (obj2 == null) {
                return null;
            }
            return ImmutableSet.of(obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SerializedForm<K, V> implements Serializable {
        private static final boolean USE_LEGACY_SERIALIZATION = true;
        private static final long serialVersionUID = 0;
        private final Object keys;
        private final Object values;

        public SerializedForm(ImmutableMap<K, V> immutableMap) {
            Object[] objArr = new Object[immutableMap.size()];
            Object[] objArr2 = new Object[immutableMap.size()];
            n4 it = immutableMap.entrySet().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                objArr[i3] = entry.getKey();
                objArr2[i3] = entry.getValue();
                i3++;
            }
            this.keys = objArr;
            this.values = objArr2;
        }

        public final Object legacyReadResolve() {
            Object[] objArr = (Object[]) this.keys;
            Object[] objArr2 = (Object[]) this.values;
            C1216g1 c1216g1MakeBuilder = makeBuilder(objArr.length);
            for (int i3 = 0; i3 < objArr.length; i3++) {
                c1216g1MakeBuilder.g(objArr[i3], objArr2[i3]);
            }
            return c1216g1MakeBuilder.d();
        }

        public C1216g1 makeBuilder(int i3) {
            return new C1216g1(i3);
        }

        public final Object readResolve() {
            Object obj = this.keys;
            if (!(obj instanceof ImmutableSet)) {
                return legacyReadResolve();
            }
            ImmutableSet immutableSet = (ImmutableSet) obj;
            ImmutableCollection immutableCollection = (ImmutableCollection) this.values;
            C1216g1 c1216g1MakeBuilder = makeBuilder(immutableSet.size());
            n4 it = immutableSet.iterator();
            n4 it2 = immutableCollection.iterator();
            while (it.hasNext()) {
                c1216g1MakeBuilder.g(it.next(), it2.next());
            }
            return c1216g1MakeBuilder.d();
        }
    }

    public static <K, V> C1216g1 builder() {
        return new C1216g1(4);
    }

    public static <K, V> C1216g1 builderWithExpectedSize(int i3) {
        AbstractC1187a2.o(i3, "expectedSize");
        return new C1216g1(i3);
    }

    public static void checkNoConflict(boolean z10, String str, Object obj, Object obj2) {
        if (!z10) {
            throw conflictException(str, obj, obj2);
        }
    }

    public static IllegalArgumentException conflictException(String str, Object obj, Object obj2) {
        return new IllegalArgumentException("Multiple entries with same " + str + ": " + obj + " and " + obj2);
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if ((map instanceof ImmutableMap) && !(map instanceof SortedMap)) {
            ImmutableMap<K, V> immutableMap = (ImmutableMap) map;
            if (!immutableMap.isPartialView()) {
                return immutableMap;
            }
        }
        return copyOf(map.entrySet());
    }

    public static <K, V> Map.Entry<K, V> entryOf(K k, V v3) {
        AbstractC1187a2.n(k, v3);
        return new AbstractMap.SimpleImmutableEntry(k, v3);
    }

    public static <K, V> ImmutableMap<K, V> of() {
        return (ImmutableMap<K, V>) RegularImmutableMap.EMPTY;
    }

    @SafeVarargs
    public static <K, V> ImmutableMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf(Arrays.asList(entryArr));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Collector collector = AbstractC1230j0.f21886a;
        function.getClass();
        function2.getClass();
        int i3 = 6;
        return Collector.of(new C1210f0(i3), new C1195c0(function, function2, 1), new Z(i3), new C1185a0(9), new Collector.Characteristics[0]);
    }

    public ImmutableSetMultimap<K, V> asMultimap() {
        if (isEmpty()) {
            return ImmutableSetMultimap.of();
        }
        ImmutableSetMultimap<K, V> immutableSetMultimap = this.multimapView;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        ImmutableSetMultimap<K, V> immutableSetMultimap2 = new ImmutableSetMultimap<>(new MapViewOfValuesAsSingletonSets(this, null), size(), null);
        this.multimapView = immutableSetMultimap2;
        return immutableSetMultimap2;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract ImmutableSet<Map.Entry<K, V>> createEntrySet();

    public abstract ImmutableSet<K> createKeySet();

    public abstract ImmutableCollection<V> createValues();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v3) {
        V v8 = get(obj);
        return v8 != null ? v8 : v3;
    }

    @Override // java.util.Map
    public int hashCode() {
        return AbstractC1187a2.G(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isHashCodeFast() {
        return false;
    }

    public abstract boolean isPartialView();

    public n4 keyIterator() {
        return new C1206e1(entrySet().iterator());
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k, V v3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return AbstractC1187a2.k0(this);
    }

    public Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v3) {
        AbstractC1187a2.n(k, v3);
        return RegularImmutableMap.create(1, new Object[]{k, v3});
    }

    @Override // java.util.Map
    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<Map.Entry<K, V>> immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // java.util.Map
    public ImmutableSet<K> keySet() {
        ImmutableSet<K> immutableSet = this.keySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<K> immutableSetCreateKeySet = createKeySet();
        this.keySet = immutableSetCreateKeySet;
        return immutableSetCreateKeySet;
    }

    @Override // java.util.Map
    public ImmutableCollection<V> values() {
        ImmutableCollection<V> immutableCollection = this.values;
        if (immutableCollection != null) {
            return immutableCollection;
        }
        ImmutableCollection<V> immutableCollectionCreateValues = createValues();
        this.values = immutableCollectionCreateValues;
        return immutableCollectionCreateValues;
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v3, K k2, V v8) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        return RegularImmutableMap.create(2, new Object[]{k, v3, k2, v8});
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        C1216g1 c1216g1 = new C1216g1(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        c1216g1.h(iterable);
        return c1216g1.b(true);
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        Collector collector = AbstractC1230j0.f21886a;
        function.getClass();
        function2.getClass();
        binaryOperator.getClass();
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new C1210f0(9)), new C1185a0(13));
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        return RegularImmutableMap.create(3, new Object[]{k, v3, k2, v8, k10, v10});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        return RegularImmutableMap.create(4, new Object[]{k, v3, k2, v8, k10, v10, k11, v11});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        AbstractC1187a2.n(k12, v12);
        return RegularImmutableMap.create(5, new Object[]{k, v3, k2, v8, k10, v10, k11, v11, k12, v12});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        AbstractC1187a2.n(k12, v12);
        AbstractC1187a2.n(k13, v13);
        return RegularImmutableMap.create(6, new Object[]{k, v3, k2, v8, k10, v10, k11, v11, k12, v12, k13, v13});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        AbstractC1187a2.n(k12, v12);
        AbstractC1187a2.n(k13, v13);
        AbstractC1187a2.n(k14, v14);
        return RegularImmutableMap.create(7, new Object[]{k, v3, k2, v8, k10, v10, k11, v11, k12, v12, k13, v13, k14, v14});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        AbstractC1187a2.n(k12, v12);
        AbstractC1187a2.n(k13, v13);
        AbstractC1187a2.n(k14, v14);
        AbstractC1187a2.n(k15, v15);
        return RegularImmutableMap.create(8, new Object[]{k, v3, k2, v8, k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16) {
        AbstractC1187a2.n(k, v3);
        AbstractC1187a2.n(k2, v8);
        AbstractC1187a2.n(k10, v10);
        AbstractC1187a2.n(k11, v11);
        AbstractC1187a2.n(k12, v12);
        AbstractC1187a2.n(k13, v13);
        AbstractC1187a2.n(k14, v14);
        AbstractC1187a2.n(k15, v15);
        AbstractC1187a2.n(k16, v16);
        return RegularImmutableMap.create(9, new Object[]{k, v3, k2, v8, k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v3, K k2, V v8, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17) {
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
        return RegularImmutableMap.create(10, new Object[]{k, v3, k2, v8, k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17});
    }
}
