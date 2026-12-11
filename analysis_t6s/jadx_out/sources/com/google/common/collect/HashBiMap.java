package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements X, Serializable {
    private static final int ABSENT = -1;
    private static final int ENDPOINT = -2;
    private transient Set<Map.Entry<K, V>> entrySet;
    private transient int firstInInsertionOrder;
    private transient int[] hashTableKToV;
    private transient int[] hashTableVToK;

    @RetainedWith
    private transient X inverse;
    private transient Set<K> keySet;
    transient K[] keys;
    private transient int lastInInsertionOrder;
    transient int modCount;
    private transient int[] nextInBucketKToV;
    private transient int[] nextInBucketVToK;
    private transient int[] nextInInsertionOrder;
    private transient int[] prevInInsertionOrder;
    transient int size;
    private transient Set<V> valueSet;
    transient V[] values;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Inverse<K, V> extends AbstractMap<V, K> implements X, Serializable {
        private final HashBiMap<K, V> forward;
        private transient Set<Map.Entry<V, K>> inverseEntrySet;

        public Inverse(HashBiMap<K, V> hashBiMap) {
            this.forward = hashBiMap;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            ((HashBiMap) this.forward).inverse = this;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.forward.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.forward.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object obj) {
            return this.forward.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            Set<Map.Entry<V, K>> set = this.inverseEntrySet;
            if (set != null) {
                return set;
            }
            S0 s10 = new S0(this.forward);
            this.inverseEntrySet = s10;
            return s10;
        }

        @Override // com.google.common.collect.X
        public K forcePut(V v3, K k) {
            return this.forward.putInverse(v3, k, true);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K get(Object obj) {
            return this.forward.getInverse(obj);
        }

        @Override // com.google.common.collect.X
        public X inverse() {
            return this.forward;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.forward.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K put(V v3, K k) {
            return this.forward.putInverse(v3, k, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K remove(Object obj) {
            return this.forward.removeInverse(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.forward.size;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> values() {
            return this.forward.keySet();
        }
    }

    private HashBiMap(int i3) {
        init(i3);
    }

    private int bucket(int i3) {
        return i3 & (this.hashTableKToV.length - 1);
    }

    public static <K, V> HashBiMap<K, V> create() {
        return create(16);
    }

    private static int[] createFilledWithAbsent(int i3) {
        int[] iArr = new int[i3];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void deleteFromTableKToV(int i3, int i10) {
        com.google.common.base.y.f(i3 != -1);
        int iBucket = bucket(i10);
        int[] iArr = this.hashTableKToV;
        int i11 = iArr[iBucket];
        if (i11 == i3) {
            int[] iArr2 = this.nextInBucketKToV;
            iArr[iBucket] = iArr2[i3];
            iArr2[i3] = -1;
            return;
        }
        int i12 = this.nextInBucketKToV[i11];
        while (true) {
            int i13 = i11;
            i11 = i12;
            if (i11 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.keys[i3]);
            }
            if (i11 == i3) {
                int[] iArr3 = this.nextInBucketKToV;
                iArr3[i13] = iArr3[i3];
                iArr3[i3] = -1;
                return;
            }
            i12 = this.nextInBucketKToV[i11];
        }
    }

    private void deleteFromTableVToK(int i3, int i10) {
        com.google.common.base.y.f(i3 != -1);
        int iBucket = bucket(i10);
        int[] iArr = this.hashTableVToK;
        int i11 = iArr[iBucket];
        if (i11 == i3) {
            int[] iArr2 = this.nextInBucketVToK;
            iArr[iBucket] = iArr2[i3];
            iArr2[i3] = -1;
            return;
        }
        int i12 = this.nextInBucketVToK[i11];
        while (true) {
            int i13 = i11;
            i11 = i12;
            if (i11 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.values[i3]);
            }
            if (i11 == i3) {
                int[] iArr3 = this.nextInBucketVToK;
                iArr3[i13] = iArr3[i3];
                iArr3[i3] = -1;
                return;
            }
            i12 = this.nextInBucketVToK[i11];
        }
    }

    private void ensureCapacity(int i3) {
        int[] iArr = this.nextInBucketKToV;
        if (iArr.length < i3) {
            int iC = Z0.c(iArr.length, i3);
            this.keys = (K[]) Arrays.copyOf(this.keys, iC);
            this.values = (V[]) Arrays.copyOf(this.values, iC);
            this.nextInBucketKToV = expandAndFillWithAbsent(this.nextInBucketKToV, iC);
            this.nextInBucketVToK = expandAndFillWithAbsent(this.nextInBucketVToK, iC);
            this.prevInInsertionOrder = expandAndFillWithAbsent(this.prevInInsertionOrder, iC);
            this.nextInInsertionOrder = expandAndFillWithAbsent(this.nextInInsertionOrder, iC);
        }
        if (this.hashTableKToV.length < i3) {
            int iT = AbstractC1187a2.t(1.0d, i3);
            this.hashTableKToV = createFilledWithAbsent(iT);
            this.hashTableVToK = createFilledWithAbsent(iT);
            for (int i10 = 0; i10 < this.size; i10++) {
                int iBucket = bucket(AbstractC1187a2.e0(this.keys[i10]));
                int[] iArr2 = this.nextInBucketKToV;
                int[] iArr3 = this.hashTableKToV;
                iArr2[i10] = iArr3[iBucket];
                iArr3[iBucket] = i10;
                int iBucket2 = bucket(AbstractC1187a2.e0(this.values[i10]));
                int[] iArr4 = this.nextInBucketVToK;
                int[] iArr5 = this.hashTableVToK;
                iArr4[i10] = iArr5[iBucket2];
                iArr5[iBucket2] = i10;
            }
        }
    }

    private static int[] expandAndFillWithAbsent(int[] iArr, int i3) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, i3);
        Arrays.fill(iArrCopyOf, length, i3, -1);
        return iArrCopyOf;
    }

    private void insertIntoTableKToV(int i3, int i10) {
        com.google.common.base.y.f(i3 != -1);
        int iBucket = bucket(i10);
        int[] iArr = this.nextInBucketKToV;
        int[] iArr2 = this.hashTableKToV;
        iArr[i3] = iArr2[iBucket];
        iArr2[iBucket] = i3;
    }

    private void insertIntoTableVToK(int i3, int i10) {
        com.google.common.base.y.f(i3 != -1);
        int iBucket = bucket(i10);
        int[] iArr = this.nextInBucketVToK;
        int[] iArr2 = this.hashTableVToK;
        iArr[i3] = iArr2[iBucket];
        iArr2[iBucket] = i3;
    }

    private void moveEntryToIndex(int i3, int i10) {
        int i11;
        int i12;
        if (i3 == i10) {
            return;
        }
        int i13 = this.prevInInsertionOrder[i3];
        int i14 = this.nextInInsertionOrder[i3];
        setSucceeds(i13, i10);
        setSucceeds(i10, i14);
        K[] kArr = this.keys;
        K k = kArr[i3];
        V[] vArr = this.values;
        V v3 = vArr[i3];
        kArr[i10] = k;
        vArr[i10] = v3;
        int iBucket = bucket(AbstractC1187a2.e0(k));
        int[] iArr = this.hashTableKToV;
        int i15 = iArr[iBucket];
        if (i15 == i3) {
            iArr[iBucket] = i10;
        } else {
            int i16 = this.nextInBucketKToV[i15];
            while (true) {
                i11 = i15;
                i15 = i16;
                if (i15 == i3) {
                    break;
                } else {
                    i16 = this.nextInBucketKToV[i15];
                }
            }
            this.nextInBucketKToV[i11] = i10;
        }
        int[] iArr2 = this.nextInBucketKToV;
        iArr2[i10] = iArr2[i3];
        iArr2[i3] = -1;
        int iBucket2 = bucket(AbstractC1187a2.e0(v3));
        int[] iArr3 = this.hashTableVToK;
        int i17 = iArr3[iBucket2];
        if (i17 == i3) {
            iArr3[iBucket2] = i10;
        } else {
            int i18 = this.nextInBucketVToK[i17];
            while (true) {
                i12 = i17;
                i17 = i18;
                if (i17 == i3) {
                    break;
                } else {
                    i18 = this.nextInBucketVToK[i17];
                }
            }
            this.nextInBucketVToK[i12] = i10;
        }
        int[] iArr4 = this.nextInBucketVToK;
        iArr4[i10] = iArr4[i3];
        iArr4[i3] = -1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i3 = objectInputStream.readInt();
        init(16);
        AbstractC1187a2.S(this, objectInputStream, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceKeyInEntry(int i3, K k, boolean z10) {
        int i10;
        com.google.common.base.y.f(i3 != -1);
        int iE0 = AbstractC1187a2.e0(k);
        int iFindEntryByKey = findEntryByKey(k, iE0);
        int i11 = this.lastInInsertionOrder;
        if (iFindEntryByKey == -1) {
            i10 = -2;
        } else {
            if (!z10) {
                throw new IllegalArgumentException(androidx.media3.common.d.f(k, "Key already present in map: "));
            }
            i11 = this.prevInInsertionOrder[iFindEntryByKey];
            i10 = this.nextInInsertionOrder[iFindEntryByKey];
            removeEntryKeyHashKnown(iFindEntryByKey, iE0);
            if (i3 == this.size) {
                i3 = iFindEntryByKey;
            }
        }
        if (i11 == i3) {
            i11 = this.prevInInsertionOrder[i3];
        } else if (i11 == this.size) {
            i11 = iFindEntryByKey;
        }
        if (i10 == i3) {
            iFindEntryByKey = this.nextInInsertionOrder[i3];
        } else if (i10 != this.size) {
            iFindEntryByKey = i10;
        }
        setSucceeds(this.prevInInsertionOrder[i3], this.nextInInsertionOrder[i3]);
        deleteFromTableKToV(i3, AbstractC1187a2.e0(this.keys[i3]));
        this.keys[i3] = k;
        insertIntoTableKToV(i3, AbstractC1187a2.e0(k));
        setSucceeds(i11, i3);
        setSucceeds(i3, iFindEntryByKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceValueInEntry(int i3, V v3, boolean z10) {
        com.google.common.base.y.f(i3 != -1);
        int iE0 = AbstractC1187a2.e0(v3);
        int iFindEntryByValue = findEntryByValue(v3, iE0);
        if (iFindEntryByValue != -1) {
            if (!z10) {
                throw new IllegalArgumentException(androidx.media3.common.d.f(v3, "Value already present in map: "));
            }
            removeEntryValueHashKnown(iFindEntryByValue, iE0);
            if (i3 == this.size) {
                i3 = iFindEntryByValue;
            }
        }
        deleteFromTableVToK(i3, AbstractC1187a2.e0(this.values[i3]));
        this.values[i3] = v3;
        insertIntoTableVToK(i3, iE0);
    }

    private void setSucceeds(int i3, int i10) {
        if (i3 == -2) {
            this.firstInInsertionOrder = i10;
        } else {
            this.nextInInsertionOrder[i3] = i10;
        }
        if (i10 == -2) {
            this.lastInInsertionOrder = i3;
        } else {
            this.prevInInsertionOrder[i10] = i3;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        AbstractC1187a2.n0(this, objectOutputStream);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.keys, 0, this.size, (Object) null);
        Arrays.fill(this.values, 0, this.size, (Object) null);
        Arrays.fill(this.hashTableKToV, -1);
        Arrays.fill(this.hashTableVToK, -1);
        Arrays.fill(this.nextInBucketKToV, 0, this.size, -1);
        Arrays.fill(this.nextInBucketVToK, 0, this.size, -1);
        Arrays.fill(this.prevInInsertionOrder, 0, this.size, -1);
        Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
        this.size = 0;
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.modCount++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findEntryByKey(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        return findEntryByValue(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        R0 r3 = new R0(this, 0);
        this.entrySet = r3;
        return r3;
    }

    public int findEntry(Object obj, int i3, int[] iArr, int[] iArr2, Object[] objArr) {
        int i10 = iArr[bucket(i3)];
        while (i10 != -1) {
            if (com.google.common.base.y.u(objArr[i10], obj)) {
                return i10;
            }
            i10 = iArr2[i10];
        }
        return -1;
    }

    public int findEntryByKey(Object obj) {
        return findEntryByKey(obj, AbstractC1187a2.e0(obj));
    }

    public int findEntryByValue(Object obj) {
        return findEntryByValue(obj, AbstractC1187a2.e0(obj));
    }

    @Override // com.google.common.collect.X
    public V forcePut(K k, V v3) {
        return put(k, v3, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int iFindEntryByKey = findEntryByKey(obj);
        if (iFindEntryByKey == -1) {
            return null;
        }
        return this.values[iFindEntryByKey];
    }

    public K getInverse(Object obj) {
        int iFindEntryByValue = findEntryByValue(obj);
        if (iFindEntryByValue == -1) {
            return null;
        }
        return this.keys[iFindEntryByValue];
    }

    public void init(int i3) {
        AbstractC1187a2.o(i3, "expectedSize");
        int iT = AbstractC1187a2.t(1.0d, i3);
        this.size = 0;
        this.keys = (K[]) new Object[i3];
        this.values = (V[]) new Object[i3];
        this.hashTableKToV = createFilledWithAbsent(iT);
        this.hashTableVToK = createFilledWithAbsent(iT);
        this.nextInBucketKToV = createFilledWithAbsent(i3);
        this.nextInBucketVToK = createFilledWithAbsent(i3);
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.prevInInsertionOrder = createFilledWithAbsent(i3);
        this.nextInInsertionOrder = createFilledWithAbsent(i3);
    }

    @Override // com.google.common.collect.X
    public X inverse() {
        X x = this.inverse;
        if (x != null) {
            return x;
        }
        Inverse inverse = new Inverse(this);
        this.inverse = inverse;
        return inverse;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        R0 r3 = new R0(this, 1);
        this.keySet = r3;
        return r3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v3) {
        return put(k, v3, false);
    }

    public K putInverse(V v3, K k, boolean z10) {
        int iE0 = AbstractC1187a2.e0(v3);
        int iFindEntryByValue = findEntryByValue(v3, iE0);
        if (iFindEntryByValue != -1) {
            K k2 = this.keys[iFindEntryByValue];
            if (com.google.common.base.y.u(k2, k)) {
                return k;
            }
            replaceKeyInEntry(iFindEntryByValue, k, z10);
            return k2;
        }
        int i3 = this.lastInInsertionOrder;
        int iE1 = AbstractC1187a2.e0(k);
        int iFindEntryByKey = findEntryByKey(k, iE1);
        if (!z10) {
            com.google.common.base.y.i(iFindEntryByKey == -1, "Key already present: %s", k);
        } else if (iFindEntryByKey != -1) {
            i3 = this.prevInInsertionOrder[iFindEntryByKey];
            removeEntryKeyHashKnown(iFindEntryByKey, iE1);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i10 = this.size;
        kArr[i10] = k;
        this.values[i10] = v3;
        insertIntoTableKToV(i10, iE1);
        insertIntoTableVToK(this.size, iE0);
        int i11 = i3 == -2 ? this.firstInInsertionOrder : this.nextInInsertionOrder[i3];
        setSucceeds(i3, this.size);
        setSucceeds(this.size, i11);
        this.size++;
        this.modCount++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        int iE0 = AbstractC1187a2.e0(obj);
        int iFindEntryByKey = findEntryByKey(obj, iE0);
        if (iFindEntryByKey == -1) {
            return null;
        }
        V v3 = this.values[iFindEntryByKey];
        removeEntryKeyHashKnown(iFindEntryByKey, iE0);
        return v3;
    }

    public void removeEntry(int i3) {
        removeEntryKeyHashKnown(i3, AbstractC1187a2.e0(this.keys[i3]));
    }

    public void removeEntryKeyHashKnown(int i3, int i10) {
        removeEntry(i3, i10, AbstractC1187a2.e0(this.values[i3]));
    }

    public void removeEntryValueHashKnown(int i3, int i10) {
        removeEntry(i3, AbstractC1187a2.e0(this.keys[i3]), i10);
    }

    public K removeInverse(Object obj) {
        int iE0 = AbstractC1187a2.e0(obj);
        int iFindEntryByValue = findEntryByValue(obj, iE0);
        if (iFindEntryByValue == -1) {
            return null;
        }
        K k = this.keys[iFindEntryByValue];
        removeEntryValueHashKnown(iFindEntryByValue, iE0);
        return k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public static <K, V> HashBiMap<K, V> create(int i3) {
        return new HashBiMap<>(i3);
    }

    private void removeEntry(int i3, int i10, int i11) {
        com.google.common.base.y.f(i3 != -1);
        deleteFromTableKToV(i3, i10);
        deleteFromTableVToK(i3, i11);
        setSucceeds(this.prevInInsertionOrder[i3], this.nextInInsertionOrder[i3]);
        moveEntryToIndex(this.size - 1, i3);
        K[] kArr = this.keys;
        int i12 = this.size;
        kArr[i12 - 1] = null;
        this.values[i12 - 1] = null;
        this.size = i12 - 1;
        this.modCount++;
    }

    public int findEntryByKey(Object obj, int i3) {
        return findEntry(obj, i3, this.hashTableKToV, this.nextInBucketKToV, this.keys);
    }

    public int findEntryByValue(Object obj, int i3) {
        return findEntry(obj, i3, this.hashTableVToK, this.nextInBucketVToK, this.values);
    }

    public V put(K k, V v3, boolean z10) {
        int iE0 = AbstractC1187a2.e0(k);
        int iFindEntryByKey = findEntryByKey(k, iE0);
        if (iFindEntryByKey != -1) {
            V v8 = this.values[iFindEntryByKey];
            if (com.google.common.base.y.u(v8, v3)) {
                return v3;
            }
            replaceValueInEntry(iFindEntryByKey, v3, z10);
            return v8;
        }
        int iE1 = AbstractC1187a2.e0(v3);
        int iFindEntryByValue = findEntryByValue(v3, iE1);
        if (!z10) {
            com.google.common.base.y.i(iFindEntryByValue == -1, "Value already present: %s", v3);
        } else if (iFindEntryByValue != -1) {
            removeEntryValueHashKnown(iFindEntryByValue, iE1);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i3 = this.size;
        kArr[i3] = k;
        this.values[i3] = v3;
        insertIntoTableKToV(i3, iE0);
        insertIntoTableVToK(this.size, iE1);
        setSucceeds(this.lastInInsertionOrder, this.size);
        setSucceeds(this.size, -2);
        this.size++;
        this.modCount++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<V> values() {
        Set<V> set = this.valueSet;
        if (set != null) {
            return set;
        }
        R0 r3 = new R0(this, 2);
        this.valueSet = r3;
        return r3;
    }

    public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> map) {
        HashBiMap<K, V> hashBiMapCreate = create(map.size());
        hashBiMapCreate.putAll(map);
        return hashBiMapCreate;
    }
}
