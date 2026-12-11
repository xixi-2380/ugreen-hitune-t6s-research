package com.google.common.collect;

import com.google.common.collect.InterfaceC1227i2;
import com.google.common.collect.MapMakerInternalMap.Segment;
import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class MapMakerInternalMap<K, V, E extends InterfaceC1227i2, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 63;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final D2 UNSET_WEAK_VALUE_REFERENCE = new C1197c2();
    private static final long serialVersionUID = 5;
    final int concurrencyLevel;
    final transient InterfaceC1232j2 entryHelper;
    transient Set<Map.Entry<K, V>> entrySet;
    final com.google.common.base.o keyEquivalence;
    transient Set<K> keySet;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient Segment<K, V, E, S>[] segments;
    transient Collection<V> values;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 3;

        public SerializationProxy(Strength strength, Strength strength2, com.google.common.base.o oVar, com.google.common.base.o oVar2, int i3, ConcurrentMap<K, V> concurrentMap) {
            super(strength, strength2, oVar, oVar2, i3, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = readMapMaker(objectInputStream).c();
            readEntries(objectInputStream);
        }

        private Object readResolve() {
            return this.delegate;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            writeMapTo(objectOutputStream);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum Strength {
        STRONG { // from class: com.google.common.collect.MapMakerInternalMap.Strength.1
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public com.google.common.base.o defaultEquivalence() {
                return com.google.common.base.o.equals();
            }
        },
        WEAK { // from class: com.google.common.collect.MapMakerInternalMap.Strength.2
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public com.google.common.base.o defaultEquivalence() {
                return com.google.common.base.o.identity();
            }
        };

        public abstract com.google.common.base.o defaultEquivalence();

        /* synthetic */ Strength(C1197c2 c1197c2) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class StrongKeyDummyValueSegment<K> extends Segment<K, MapMaker$Dummy, C1247m2, StrongKeyDummyValueSegment<K>> {
        public StrongKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker$Dummy, C1247m2, StrongKeyDummyValueSegment<K>> mapMakerInternalMap, int i3) {
            super(mapMakerInternalMap, i3);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyDummyValueSegment<K> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1247m2 castForTesting(InterfaceC1227i2 interfaceC1227i2) {
            return (C1247m2) interfaceC1227i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class StrongKeyStrongValueSegment<K, V> extends Segment<K, V, C1262p2, StrongKeyStrongValueSegment<K, V>> {
        public StrongKeyStrongValueSegment(MapMakerInternalMap<K, V, C1262p2, StrongKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i3) {
            super(mapMakerInternalMap, i3);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyStrongValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1262p2 castForTesting(InterfaceC1227i2 interfaceC1227i2) {
            return (C1262p2) interfaceC1227i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class StrongKeyWeakValueSegment<K, V> extends Segment<K, V, C1276s2, StrongKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<V> queueForValues;

        public StrongKeyWeakValueSegment(MapMakerInternalMap<K, V, C1276s2, StrongKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i3) {
            super(mapMakerInternalMap, i3);
            this.queueForValues = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public D2 getWeakValueReferenceForTesting(InterfaceC1227i2 interfaceC1227i2) {
            return castForTesting(interfaceC1227i2).c;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public D2 newWeakValueReferenceForTesting(InterfaceC1227i2 interfaceC1227i2, V v3) {
            return new E2(this.queueForValues, v3, castForTesting(interfaceC1227i2));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyWeakValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(InterfaceC1227i2 interfaceC1227i2, D2 d10) {
            C1276s2 c1276s2CastForTesting = castForTesting(interfaceC1227i2);
            D2 d11 = c1276s2CastForTesting.c;
            c1276s2CastForTesting.c = d10;
            d11.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1276s2 castForTesting(InterfaceC1227i2 interfaceC1227i2) {
            return (C1276s2) interfaceC1227i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class WeakKeyDummyValueSegment<K> extends Segment<K, MapMaker$Dummy, C1291v2, WeakKeyDummyValueSegment<K>> {
        private final ReferenceQueue<K> queueForKeys;

        public WeakKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker$Dummy, C1291v2, WeakKeyDummyValueSegment<K>> mapMakerInternalMap, int i3) {
            super(mapMakerInternalMap, i3);
            this.queueForKeys = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyDummyValueSegment<K> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1291v2 castForTesting(InterfaceC1227i2 interfaceC1227i2) {
            return (C1291v2) interfaceC1227i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class WeakKeyStrongValueSegment<K, V> extends Segment<K, V, C1306y2, WeakKeyStrongValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;

        public WeakKeyStrongValueSegment(MapMakerInternalMap<K, V, C1306y2, WeakKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i3) {
            super(mapMakerInternalMap, i3);
            this.queueForKeys = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyStrongValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1306y2 castForTesting(InterfaceC1227i2 interfaceC1227i2) {
            return (C1306y2) interfaceC1227i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class WeakKeyWeakValueSegment<K, V> extends Segment<K, V, B2, WeakKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;
        private final ReferenceQueue<V> queueForValues;

        public WeakKeyWeakValueSegment(MapMakerInternalMap<K, V, B2, WeakKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i3) {
            super(mapMakerInternalMap, i3);
            this.queueForKeys = new ReferenceQueue<>();
            this.queueForValues = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public D2 getWeakValueReferenceForTesting(InterfaceC1227i2 interfaceC1227i2) {
            return castForTesting(interfaceC1227i2).f21648b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public D2 newWeakValueReferenceForTesting(InterfaceC1227i2 interfaceC1227i2, V v3) {
            return new E2(this.queueForValues, v3, castForTesting(interfaceC1227i2));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyWeakValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(InterfaceC1227i2 interfaceC1227i2, D2 d10) {
            B2 b2CastForTesting = castForTesting(interfaceC1227i2);
            D2 d11 = b2CastForTesting.f21648b;
            b2CastForTesting.f21648b = d10;
            d11.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public B2 castForTesting(InterfaceC1227i2 interfaceC1227i2) {
            return (B2) interfaceC1227i2;
        }
    }

    private MapMakerInternalMap(C1192b2 c1192b2, InterfaceC1232j2 interfaceC1232j2) {
        int i3 = c1192b2.c;
        this.concurrencyLevel = Math.min(i3 == -1 ? 4 : i3, 65536);
        this.keyEquivalence = (com.google.common.base.o) com.google.common.base.y.w(c1192b2.f21804f, c1192b2.a().defaultEquivalence());
        this.entryHelper = interfaceC1232j2;
        int i10 = c1192b2.f21801b;
        int iMin = Math.min(i10 == -1 ? 16 : i10, 1073741824);
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        int i14 = 1;
        while (i14 < this.concurrencyLevel) {
            i13++;
            i14 <<= 1;
        }
        this.segmentShift = 32 - i13;
        this.segmentMask = i14 - 1;
        this.segments = newSegmentArray(i14);
        int i15 = iMin / i14;
        while (i12 < (i14 * i15 < iMin ? i15 + 1 : i15)) {
            i12 <<= 1;
        }
        while (true) {
            Segment<K, V, E, S>[] segmentArr = this.segments;
            if (i11 >= segmentArr.length) {
                return;
            }
            segmentArr[i11] = createSegment(i12);
            i11++;
        }
    }

    public static <K, V> MapMakerInternalMap<K, V, ? extends InterfaceC1227i2, ?> create(C1192b2 c1192b2) {
        Strength strengthA = c1192b2.a();
        Strength strength = Strength.STRONG;
        if (strengthA == strength && c1192b2.b() == strength) {
            return new MapMakerInternalMap<>(c1192b2, C1252n2.f21931a);
        }
        if (c1192b2.a() == strength && c1192b2.b() == Strength.WEAK) {
            return new MapMakerInternalMap<>(c1192b2, C1267q2.f21949a);
        }
        Strength strengthA2 = c1192b2.a();
        Strength strength2 = Strength.WEAK;
        if (strengthA2 == strength2 && c1192b2.b() == strength) {
            return new MapMakerInternalMap<>(c1192b2, C1296w2.f21977a);
        }
        if (c1192b2.a() == strength2 && c1192b2.b() == strength2) {
            return new MapMakerInternalMap<>(c1192b2, C1311z2.f21995a);
        }
        throw new AssertionError();
    }

    public static <K> MapMakerInternalMap<K, MapMaker$Dummy, ? extends InterfaceC1227i2, ?> createWithDummyValues(C1192b2 c1192b2) {
        Strength strengthA = c1192b2.a();
        Strength strength = Strength.STRONG;
        if (strengthA == strength && c1192b2.b() == strength) {
            return new MapMakerInternalMap<>(c1192b2, C1237k2.f21905a);
        }
        Strength strengthA2 = c1192b2.a();
        Strength strength2 = Strength.WEAK;
        if (strengthA2 == strength2 && c1192b2.b() == strength) {
            return new MapMakerInternalMap<>(c1192b2, C1281t2.f21964a);
        }
        if (c1192b2.b() == strength2) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    public static int rehash(int i3) {
        int i10 = i3 + ((i3 << 15) ^ (-12931));
        int i11 = i10 ^ (i10 >>> 10);
        int i12 = i11 + (i11 << 3);
        int i13 = i12 ^ (i12 >>> 6);
        int i14 = (i13 << 2) + (i13 << 14) + i13;
        return (i14 >>> 16) ^ i14;
    }

    public static <K, V, E extends InterfaceC1227i2> D2 unsetWeakValueReference() {
        return UNSET_WEAK_VALUE_REFERENCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment<K, V, E, S> segment : this.segments) {
            segment.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).containsKey(obj, iHash);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj != null) {
            Segment<K, V, E, S>[] segmentArr = this.segments;
            long j = -1;
            int i3 = 0;
            while (i3 < 3) {
                long j2 = 0;
                for (Segment<K, V, E, S> segment : segmentArr) {
                    int i10 = segment.count;
                    AtomicReferenceArray<E> atomicReferenceArray = segment.table;
                    for (int i11 = 0; i11 < atomicReferenceArray.length(); i11++) {
                        for (E next = atomicReferenceArray.get(i11); next != null; next = next.getNext()) {
                            V liveValue = segment.getLiveValue(next);
                            if (liveValue != null && valueEquivalence().equivalent(obj, liveValue)) {
                                return true;
                            }
                        }
                    }
                    j2 += (long) segment.modCount;
                }
                if (j2 == j) {
                    return false;
                }
                i3++;
                j = j2;
            }
        }
        return false;
    }

    public E copyEntry(E e10, E e11) {
        return (E) segmentFor(e10.getHash()).copyEntry(e10, e11);
    }

    public Segment<K, V, E, S> createSegment(int i3) {
        return this.entryHelper.a(this, i3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        C1217g2 c1217g2 = new C1217g2(this, 0);
        this.entrySet = c1217g2;
        return c1217g2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).get(obj, iHash);
    }

    public E getEntry(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return (E) segmentFor(iHash).getEntry(obj, iHash);
    }

    public V getLiveValue(E e10) {
        if (e10.getKey() == null) {
            return null;
        }
        return (V) e10.getValue();
    }

    public int hash(Object obj) {
        return rehash(this.keyEquivalence.hash(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V, E, S>[] segmentArr = this.segments;
        long j = 0;
        for (int i3 = 0; i3 < segmentArr.length; i3++) {
            if (segmentArr[i3].count != 0) {
                return false;
            }
            j += (long) segmentArr[i3].modCount;
        }
        if (j == 0) {
            return true;
        }
        for (int i10 = 0; i10 < segmentArr.length; i10++) {
            if (segmentArr[i10].count != 0) {
                return false;
            }
            j -= (long) segmentArr[i10].modCount;
        }
        return j == 0;
    }

    public boolean isLiveForTesting(InterfaceC1227i2 interfaceC1227i2) {
        return segmentFor(interfaceC1227i2.getHash()).getLiveValueForTesting(interfaceC1227i2) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        C1217g2 c1217g2 = new C1217g2(this, 1);
        this.keySet = c1217g2;
        return c1217g2;
    }

    public Strength keyStrength() {
        return this.entryHelper.f();
    }

    public final Segment<K, V, E, S>[] newSegmentArray(int i3) {
        return new Segment[i3];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v3) {
        k.getClass();
        v3.getClass();
        int iHash = hash(k);
        return segmentFor(iHash).put(k, iHash, v3, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k, V v3) {
        k.getClass();
        v3.getClass();
        int iHash = hash(k);
        return segmentFor(iHash).put(k, iHash, v3, true);
    }

    public void reclaimKey(E e10) {
        int hash = e10.getHash();
        segmentFor(hash).reclaimKey(e10, hash);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void reclaimValue(D2 d10) {
        InterfaceC1227i2 interfaceC1227i2B = d10.b();
        int hash = interfaceC1227i2B.getHash();
        segmentFor(hash).reclaimValue(interfaceC1227i2B.getKey(), hash, d10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k, V v3) {
        k.getClass();
        v3.getClass();
        int iHash = hash(k);
        return segmentFor(iHash).replace(k, iHash, v3);
    }

    public Segment<K, V, E, S> segmentFor(int i3) {
        return this.segments[(i3 >>> this.segmentShift) & this.segmentMask];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j = 0;
        for (Segment<K, V, E, S> segment : this.segments) {
            j += (long) segment.count;
        }
        return com.google.common.primitives.h.h(j);
    }

    public com.google.common.base.o valueEquivalence() {
        return this.entryHelper.c().defaultEquivalence();
    }

    public Strength valueStrength() {
        return this.entryHelper.c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        C1245m0 c1245m0 = new C1245m0(this, 1);
        this.values = c1245m0;
        return c1245m0;
    }

    public Object writeReplace() {
        return new SerializationProxy(this.entryHelper.f(), this.entryHelper.c(), this.keyEquivalence, this.entryHelper.c().defaultEquivalence(), this.concurrencyLevel, this);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class AbstractSerializationProxy<K, V> extends F0 implements Serializable {
        private static final long serialVersionUID = 3;
        final int concurrencyLevel;
        transient ConcurrentMap<K, V> delegate;
        final com.google.common.base.o keyEquivalence;
        final Strength keyStrength;
        final com.google.common.base.o valueEquivalence;
        final Strength valueStrength;

        public AbstractSerializationProxy(Strength strength, Strength strength2, com.google.common.base.o oVar, com.google.common.base.o oVar2, int i3, ConcurrentMap<K, V> concurrentMap) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = oVar;
            this.valueEquivalence = oVar2;
            this.concurrencyLevel = i3;
            this.delegate = concurrentMap;
        }

        public void readEntries(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.delegate.put((K) object, (V) objectInputStream.readObject());
            }
        }

        public C1192b2 readMapMaker(ObjectInputStream objectInputStream) throws IOException {
            int i3 = objectInputStream.readInt();
            C1192b2 c1192b2 = new C1192b2();
            com.google.common.base.y.f(i3 >= 0);
            c1192b2.f21801b = i3;
            c1192b2.d(this.keyStrength);
            Strength strength = this.valueStrength;
            Strength strength2 = c1192b2.f21803e;
            com.google.common.base.y.p(strength2, "Value strength was already set to %s", strength2 == null);
            strength.getClass();
            c1192b2.f21803e = strength;
            if (strength != Strength.STRONG) {
                c1192b2.f21800a = true;
            }
            com.google.common.base.o oVar = this.keyEquivalence;
            com.google.common.base.o oVar2 = c1192b2.f21804f;
            com.google.common.base.y.p(oVar2, "key equivalence was already set to %s", oVar2 == null);
            oVar.getClass();
            c1192b2.f21804f = oVar;
            c1192b2.f21800a = true;
            int i10 = this.concurrencyLevel;
            int i11 = c1192b2.c;
            com.google.common.base.y.o(i11, "concurrency level was already set to %s", i11 == -1);
            com.google.common.base.y.f(i10 > 0);
            c1192b2.c = i10;
            return c1192b2;
        }

        public void writeMapTo(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.delegate.size());
            for (Map.Entry<K, V> entry : this.delegate.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }

        @Override // com.google.common.collect.G0, com.google.common.collect.K0
        public ConcurrentMap<K, V> delegate() {
            return this.delegate;
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k, V v3, V v8) {
        k.getClass();
        v8.getClass();
        if (v3 == null) {
            return false;
        }
        int iHash = hash(k);
        return segmentFor(iHash).replace(k, iHash, v3, v8);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class Segment<K, V, E extends InterfaceC1227i2, S extends Segment<K, V, E, S>> extends ReentrantLock {
        volatile int count;

        @Weak
        final MapMakerInternalMap<K, V, E, S> map;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        volatile AtomicReferenceArray<E> table;
        int threshold;

        public Segment(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i3) {
            this.map = mapMakerInternalMap;
            initTable(newEntryArray(i3));
        }

        public static <K, V, E extends InterfaceC1227i2> boolean isCollected(E e10) {
            return e10.getValue() == null;
        }

        public abstract E castForTesting(InterfaceC1227i2 interfaceC1227i2);

        public void clear() {
            if (this.count != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                        atomicReferenceArray.set(i3, null);
                    }
                    maybeClearReferenceQueues();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                } finally {
                    unlock();
                }
            }
        }

        public <T> void clearReferenceQueue(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        public boolean clearValueForTesting(K k, int i3, D2 d10) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i3;
                E e10 = atomicReferenceArray.get(length);
                for (InterfaceC1227i2 next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i3 && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        if (((C2) next).getValueReference() != d10) {
                            return false;
                        }
                        atomicReferenceArray.set(length, (E) removeFromChain(e10, next));
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean containsKey(Object obj, int i3) {
            try {
                boolean z10 = false;
                if (this.count == 0) {
                    return false;
                }
                InterfaceC1227i2 liveEntry = getLiveEntry(obj, i3);
                if (liveEntry != null && liveEntry.getValue() != null) {
                    z10 = true;
                }
                return z10;
            } finally {
                postReadCleanup();
            }
        }

        public boolean containsValue(Object obj) {
            try {
                if (this.count != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        for (E next = atomicReferenceArray.get(i3); next != null; next = next.getNext()) {
                            V liveValue = getLiveValue(next);
                            if (liveValue != null && this.map.valueEquivalence().equivalent(obj, liveValue)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                postReadCleanup();
            }
        }

        public E copyEntry(E e10, E e11) {
            return (E) this.map.entryHelper.b(self(), e10, e11);
        }

        public E copyForTesting(InterfaceC1227i2 interfaceC1227i2, InterfaceC1227i2 interfaceC1227i3) {
            return (E) this.map.entryHelper.b(self(), castForTesting(interfaceC1227i2), castForTesting(interfaceC1227i3));
        }

        public void drainKeyReferenceQueue(ReferenceQueue<K> referenceQueue) {
            int i3 = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.reclaimKey((InterfaceC1227i2) referencePoll);
                i3++;
            } while (i3 != 16);
        }

        public void drainValueReferenceQueue(ReferenceQueue<V> referenceQueue) {
            int i3 = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.reclaimValue((D2) referencePoll);
                i3++;
            } while (i3 != 16);
        }

        public void expand() {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i3 = this.count;
            AtomicReferenceArray<E> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i10 = 0; i10 < length; i10++) {
                E next = atomicReferenceArray.get(i10);
                if (next != null) {
                    InterfaceC1227i2 next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayNewEntryArray.set(hash, next);
                    } else {
                        InterfaceC1227i2 interfaceC1227i2 = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                interfaceC1227i2 = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayNewEntryArray.set(hash, interfaceC1227i2);
                        while (next != interfaceC1227i2) {
                            int hash3 = next.getHash() & length2;
                            InterfaceC1227i2 interfaceC1227i2CopyEntry = copyEntry(next, (InterfaceC1227i2) atomicReferenceArrayNewEntryArray.get(hash3));
                            if (interfaceC1227i2CopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(hash3, interfaceC1227i2CopyEntry);
                            } else {
                                i3--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.table = atomicReferenceArrayNewEntryArray;
            this.count = i3;
        }

        public V get(Object obj, int i3) {
            try {
                InterfaceC1227i2 liveEntry = getLiveEntry(obj, i3);
                if (liveEntry == null) {
                    return null;
                }
                V v3 = (V) liveEntry.getValue();
                if (v3 == null) {
                    tryDrainReferenceQueues();
                }
                return v3;
            } finally {
                postReadCleanup();
            }
        }

        public E getEntry(Object obj, int i3) {
            if (this.count == 0) {
                return null;
            }
            for (E e10 = (E) getFirst(i3); e10 != null; e10 = (E) e10.getNext()) {
                if (e10.getHash() == i3) {
                    Object key = e10.getKey();
                    if (key == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                        return e10;
                    }
                }
            }
            return null;
        }

        public E getFirst(int i3) {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            return atomicReferenceArray.get(i3 & (atomicReferenceArray.length() - 1));
        }

        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public E getLiveEntry(Object obj, int i3) {
            return (E) getEntry(obj, i3);
        }

        public V getLiveValue(E e10) {
            if (e10.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v3 = (V) e10.getValue();
            if (v3 != null) {
                return v3;
            }
            tryDrainReferenceQueues();
            return null;
        }

        public V getLiveValueForTesting(InterfaceC1227i2 interfaceC1227i2) {
            return getLiveValue(castForTesting(interfaceC1227i2));
        }

        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public D2 getWeakValueReferenceForTesting(InterfaceC1227i2 interfaceC1227i2) {
            throw new AssertionError();
        }

        public void initTable(AtomicReferenceArray<E> atomicReferenceArray) {
            this.threshold = (atomicReferenceArray.length() * 3) / 4;
            this.table = atomicReferenceArray;
        }

        public AtomicReferenceArray<E> newEntryArray(int i3) {
            return new AtomicReferenceArray<>(i3);
        }

        public E newEntryForTesting(K k, int i3, InterfaceC1227i2 interfaceC1227i2) {
            return (E) this.map.entryHelper.e(self(), k, i3, castForTesting(interfaceC1227i2));
        }

        public D2 newWeakValueReferenceForTesting(InterfaceC1227i2 interfaceC1227i2, V v3) {
            throw new AssertionError();
        }

        public void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                runCleanup();
            }
        }

        public void preWriteCleanup() {
            runLockedCleanup();
        }

        public V put(K k, int i3, V v3, boolean z10) {
            lock();
            try {
                preWriteCleanup();
                int i10 = this.count + 1;
                if (i10 > this.threshold) {
                    expand();
                    i10 = this.count + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i3;
                E e10 = atomicReferenceArray.get(length);
                for (InterfaceC1227i2 next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i3 && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        V v8 = (V) next.getValue();
                        if (v8 == null) {
                            this.modCount++;
                            setValue(next, v3);
                            this.count = this.count;
                            return null;
                        }
                        if (z10) {
                            return v8;
                        }
                        this.modCount++;
                        setValue(next, v3);
                        return v8;
                    }
                }
                this.modCount++;
                InterfaceC1227i2 interfaceC1227i2E = this.map.entryHelper.e(self(), k, i3, e10);
                setValue(interfaceC1227i2E, v3);
                atomicReferenceArray.set(length, (E) interfaceC1227i2E);
                this.count = i10;
                return null;
            } finally {
                unlock();
            }
        }

        public boolean reclaimKey(E e10, int i3) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = i3 & (atomicReferenceArray.length() - 1);
                E e11 = atomicReferenceArray.get(length);
                for (InterfaceC1227i2 next = e11; next != null; next = next.getNext()) {
                    if (next == e10) {
                        this.modCount++;
                        InterfaceC1227i2 interfaceC1227i2RemoveFromChain = removeFromChain(e11, next);
                        int i10 = this.count - 1;
                        atomicReferenceArray.set(length, (E) interfaceC1227i2RemoveFromChain);
                        this.count = i10;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean reclaimValue(K k, int i3, D2 d10) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i3;
                E e10 = atomicReferenceArray.get(length);
                for (InterfaceC1227i2 next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i3 && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        if (((C2) next).getValueReference() != d10) {
                            return false;
                        }
                        this.modCount++;
                        InterfaceC1227i2 interfaceC1227i2RemoveFromChain = removeFromChain(e10, next);
                        int i10 = this.count - 1;
                        atomicReferenceArray.set(length, (E) interfaceC1227i2RemoveFromChain);
                        this.count = i10;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public V remove(Object obj, int i3) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i3;
                E e10 = atomicReferenceArray.get(length);
                for (InterfaceC1227i2 next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i3 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        V v3 = (V) next.getValue();
                        if (v3 == null && !isCollected(next)) {
                            return null;
                        }
                        this.modCount++;
                        InterfaceC1227i2 interfaceC1227i2RemoveFromChain = removeFromChain(e10, next);
                        int i10 = this.count - 1;
                        atomicReferenceArray.set(length, (E) interfaceC1227i2RemoveFromChain);
                        this.count = i10;
                        return v3;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public boolean removeEntryForTesting(E e10) {
            int hash = e10.getHash();
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = hash & (atomicReferenceArray.length() - 1);
            E e11 = atomicReferenceArray.get(length);
            for (InterfaceC1227i2 next = e11; next != null; next = next.getNext()) {
                if (next == e10) {
                    this.modCount++;
                    InterfaceC1227i2 interfaceC1227i2RemoveFromChain = removeFromChain(e11, next);
                    int i3 = this.count - 1;
                    atomicReferenceArray.set(length, (E) interfaceC1227i2RemoveFromChain);
                    this.count = i3;
                    return true;
                }
            }
            return false;
        }

        public E removeFromChain(E e10, E e11) {
            int i3 = this.count;
            E e12 = (E) e11.getNext();
            while (e10 != e11) {
                InterfaceC1227i2 interfaceC1227i2CopyEntry = copyEntry(e10, e12);
                if (interfaceC1227i2CopyEntry != null) {
                    e12 = (E) interfaceC1227i2CopyEntry;
                } else {
                    i3--;
                }
                e10 = (E) e10.getNext();
            }
            this.count = i3;
            return e12;
        }

        public E removeFromChainForTesting(InterfaceC1227i2 interfaceC1227i2, InterfaceC1227i2 interfaceC1227i3) {
            return (E) removeFromChain(castForTesting(interfaceC1227i2), castForTesting(interfaceC1227i3));
        }

        public boolean removeTableEntryForTesting(InterfaceC1227i2 interfaceC1227i2) {
            return removeEntryForTesting(castForTesting(interfaceC1227i2));
        }

        public boolean replace(K k, int i3, V v3, V v8) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i3;
                E e10 = atomicReferenceArray.get(length);
                for (InterfaceC1227i2 next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i3 && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        Object value = next.getValue();
                        if (value != null) {
                            if (!this.map.valueEquivalence().equivalent(v3, value)) {
                                return false;
                            }
                            this.modCount++;
                            setValue(next, v8);
                            return true;
                        }
                        if (isCollected(next)) {
                            this.modCount++;
                            InterfaceC1227i2 interfaceC1227i2RemoveFromChain = removeFromChain(e10, next);
                            int i10 = this.count - 1;
                            atomicReferenceArray.set(length, (E) interfaceC1227i2RemoveFromChain);
                            this.count = i10;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public void runCleanup() {
            runLockedCleanup();
        }

        public void runLockedCleanup() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public abstract S self();

        public void setTableEntryForTesting(int i3, InterfaceC1227i2 interfaceC1227i2) {
            this.table.set(i3, (E) castForTesting(interfaceC1227i2));
        }

        public void setValue(E e10, V v3) {
            this.map.entryHelper.d(self(), e10, v3);
        }

        public void setValueForTesting(InterfaceC1227i2 interfaceC1227i2, V v3) {
            this.map.entryHelper.d(self(), castForTesting(interfaceC1227i2), v3);
        }

        public void setWeakValueReferenceForTesting(InterfaceC1227i2 interfaceC1227i2, D2 d10) {
            throw new AssertionError();
        }

        public void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        public void maybeClearReferenceQueues() {
        }

        public void maybeDrainReferenceQueues() {
        }

        public boolean remove(Object obj, int i3, Object obj2) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i3;
                E e10 = atomicReferenceArray.get(length);
                InterfaceC1227i2 next = e10;
                while (true) {
                    boolean z10 = false;
                    if (next == null) {
                        return false;
                    }
                    Object key = next.getKey();
                    if (next.getHash() == i3 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        if (this.map.valueEquivalence().equivalent(obj2, next.getValue())) {
                            z10 = true;
                        } else if (!isCollected(next)) {
                            return false;
                        }
                        this.modCount++;
                        InterfaceC1227i2 interfaceC1227i2RemoveFromChain = removeFromChain(e10, next);
                        int i10 = this.count - 1;
                        atomicReferenceArray.set(length, (E) interfaceC1227i2RemoveFromChain);
                        this.count = i10;
                        return z10;
                    }
                    next = next.getNext();
                }
            } finally {
                unlock();
            }
        }

        public V replace(K k, int i3, V v3) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i3;
                E e10 = atomicReferenceArray.get(length);
                for (InterfaceC1227i2 next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i3 && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        V v8 = (V) next.getValue();
                        if (v8 == null) {
                            if (isCollected(next)) {
                                this.modCount++;
                                InterfaceC1227i2 interfaceC1227i2RemoveFromChain = removeFromChain(e10, next);
                                int i10 = this.count - 1;
                                atomicReferenceArray.set(length, (E) interfaceC1227i2RemoveFromChain);
                                this.count = i10;
                            }
                            return null;
                        }
                        this.modCount++;
                        setValue(next, v3);
                        return v8;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }
    }
}
