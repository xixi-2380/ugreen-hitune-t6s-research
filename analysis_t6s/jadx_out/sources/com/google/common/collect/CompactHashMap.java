package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    private static final Object NOT_FOUND = new Object();
    transient int[] entries;
    private transient Set<Map.Entry<K, V>> entrySetView;
    private transient Set<K> keySetView;
    transient Object[] keys;
    private transient int metadata;
    private transient int size;
    private transient Object table;
    transient Object[] values;
    private transient Collection<V> valuesView;

    public CompactHashMap() {
        init(3);
    }

    public static /* synthetic */ int access$1210(CompactHashMap compactHashMap) {
        int i3 = compactHashMap.size;
        compactHashMap.size = i3 - 1;
        return i3;
    }

    public static <K, V> CompactHashMap<K, V> create() {
        return new CompactHashMap<>();
    }

    public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int i3) {
        return new CompactHashMap<>(i3);
    }

    private int entry(int i3) {
        return requireEntries()[i3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int indexOf(Object obj) {
        if (needsAllocArrays()) {
            return -1;
        }
        int iE0 = AbstractC1187a2.e0(obj);
        int iHashTableMask = hashTableMask();
        int iF0 = AbstractC1187a2.f0(iE0 & iHashTableMask, requireTable());
        if (iF0 == 0) {
            return -1;
        }
        int i3 = ~iHashTableMask;
        int i10 = iE0 & i3;
        do {
            int i11 = iF0 - 1;
            int iEntry = entry(i11);
            if ((iEntry & i3) == i10 && com.google.common.base.y.u(obj, key(i11))) {
                return i11;
            }
            iF0 = iEntry & iHashTableMask;
        } while (iF0 != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public K key(int i3) {
        return (K) requireKeys()[i3];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i3 = objectInputStream.readInt();
        if (i3 < 0) {
            throw new InvalidObjectException(p167n.B.b(i3, "Invalid size: "));
        }
        init(i3);
        for (int i10 = 0; i10 < i3; i10++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object removeHelper(Object obj) {
        if (needsAllocArrays()) {
            return NOT_FOUND;
        }
        int iHashTableMask = hashTableMask();
        int iV = AbstractC1187a2.V(obj, null, iHashTableMask, requireTable(), requireEntries(), requireKeys(), null);
        if (iV == -1) {
            return NOT_FOUND;
        }
        V vValue = value(iV);
        moveLastEntry(iV, iHashTableMask);
        this.size--;
        incrementModCount();
        return vValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] requireEntries() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] requireKeys() {
        Object[] objArr = this.keys;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object requireTable() {
        Object obj = this.table;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] requireValues() {
        Object[] objArr = this.values;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void resizeMeMaybe(int i3) {
        int iMin;
        int length = requireEntries().length;
        if (i3 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        resizeEntries(iMin);
    }

    private int resizeTable(int i3, int i10, int i11, int i12) {
        Object objX = AbstractC1187a2.x(i10);
        int i13 = i10 - 1;
        if (i12 != 0) {
            AbstractC1187a2.g0(i11 & i13, i12 + 1, objX);
        }
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        for (int i14 = 0; i14 <= i3; i14++) {
            int iF0 = AbstractC1187a2.f0(i14, objRequireTable);
            while (iF0 != 0) {
                int i15 = iF0 - 1;
                int i16 = iArrRequireEntries[i15];
                int i17 = ((~i3) & i16) | i14;
                int i18 = i17 & i13;
                int iF1 = AbstractC1187a2.f0(i18, objX);
                AbstractC1187a2.g0(i18, iF0, objX);
                iArrRequireEntries[i15] = AbstractC1187a2.M(i17, iF1, i13);
                iF0 = i16 & i3;
            }
        }
        this.table = objX;
        setHashTableMask(i13);
        return i13;
    }

    private void setEntry(int i3, int i10) {
        requireEntries()[i3] = i10;
    }

    private void setHashTableMask(int i3) {
        this.metadata = AbstractC1187a2.M(this.metadata, 32 - Integer.numberOfLeadingZeros(i3), 31);
    }

    private void setKey(int i3, K k) {
        requireKeys()[i3] = k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(int i3, V v3) {
        requireValues()[i3] = v3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V value(int i3) {
        return (V) requireValues()[i3];
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<K, V>> itEntrySetIterator = entrySetIterator();
        while (itEntrySetIterator.hasNext()) {
            Map.Entry<K, V> next = itEntrySetIterator.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    public int adjustAfterRemove(int i3, int i10) {
        return i3 - 1;
    }

    public int allocArrays() {
        com.google.common.base.y.q("Arrays already allocated", needsAllocArrays());
        int i3 = this.metadata;
        int iH0 = AbstractC1187a2.h0(i3);
        this.table = AbstractC1187a2.x(iH0);
        setHashTableMask(iH0 - 1);
        this.entries = new int[i3];
        this.keys = new Object[i3];
        this.values = new Object[i3];
        return i3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            this.metadata = com.google.common.primitives.h.c(size(), 3);
            mapDelegateOrNull.clear();
            this.table = null;
            this.size = 0;
            return;
        }
        Arrays.fill(requireKeys(), 0, this.size, (Object) null);
        Arrays.fill(requireValues(), 0, this.size, (Object) null);
        Object objRequireTable = requireTable();
        if (objRequireTable instanceof byte[]) {
            Arrays.fill((byte[]) objRequireTable, (byte) 0);
        } else if (objRequireTable instanceof short[]) {
            Arrays.fill((short[]) objRequireTable, (short) 0);
        } else {
            Arrays.fill((int[]) objRequireTable, 0);
        }
        Arrays.fill(requireEntries(), 0, this.size, 0);
        this.size = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsKey(obj);
        }
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsValue(obj);
        }
        for (int i3 = 0; i3 < this.size; i3++) {
            if (com.google.common.base.y.u(obj, value(i3))) {
                return true;
            }
        }
        return false;
    }

    public Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            mapCreateHashFloodingResistantDelegate.put(key(iFirstEntryIndex), value(iFirstEntryIndex));
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.table = mapCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return mapCreateHashFloodingResistantDelegate;
    }

    public Set<Map.Entry<K, V>> createEntrySet() {
        return new C1240l0(this, 0);
    }

    public Map<K, V> createHashFloodingResistantDelegate(int i3) {
        return new LinkedHashMap(i3, 1.0f);
    }

    public Set<K> createKeySet() {
        return new C1240l0(this, 1);
    }

    public Collection<V> createValues() {
        return new C1245m0(this, 0);
    }

    public Map<K, V> delegateOrNull() {
        Object obj = this.table;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySetView;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setCreateEntrySet = createEntrySet();
        this.entrySetView = setCreateEntrySet;
        return setCreateEntrySet;
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.entrySet().iterator() : new C1235k0(this, 1);
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(obj);
        }
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        accessEntry(iIndexOf);
        return value(iIndexOf);
    }

    public int getSuccessor(int i3) {
        int i10 = i3 + 1;
        if (i10 < this.size) {
            return i10;
        }
        return -1;
    }

    public void incrementModCount() {
        this.metadata += 32;
    }

    public void init(int i3) {
        com.google.common.base.y.g(i3 >= 0, "Expected size must be >= 0");
        this.metadata = com.google.common.primitives.h.c(i3, 1);
    }

    public void insertEntry(int i3, K k, V v3, int i10, int i11) {
        setEntry(i3, AbstractC1187a2.M(i10, 0, i11));
        setKey(i3, k);
        setValue(i3, v3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySetView;
        if (set != null) {
            return set;
        }
        Set<K> setCreateKeySet = createKeySet();
        this.keySetView = setCreateKeySet;
        return setCreateKeySet;
    }

    public Iterator<K> keySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.keySet().iterator() : new C1235k0(this, 0);
    }

    public void moveLastEntry(int i3, int i10) {
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireKeys = requireKeys();
        Object[] objArrRequireValues = requireValues();
        int size = size();
        int i11 = size - 1;
        if (i3 >= i11) {
            objArrRequireKeys[i3] = null;
            objArrRequireValues[i3] = null;
            iArrRequireEntries[i3] = 0;
            return;
        }
        Object obj = objArrRequireKeys[i11];
        objArrRequireKeys[i3] = obj;
        objArrRequireValues[i3] = objArrRequireValues[i11];
        objArrRequireKeys[i11] = null;
        objArrRequireValues[i11] = null;
        iArrRequireEntries[i3] = iArrRequireEntries[i11];
        iArrRequireEntries[i11] = 0;
        int iE0 = AbstractC1187a2.e0(obj) & i10;
        int iF0 = AbstractC1187a2.f0(iE0, objRequireTable);
        if (iF0 == size) {
            AbstractC1187a2.g0(iE0, i3 + 1, objRequireTable);
            return;
        }
        while (true) {
            int i12 = iF0 - 1;
            int i13 = iArrRequireEntries[i12];
            int i14 = i13 & i10;
            if (i14 == size) {
                iArrRequireEntries[i12] = AbstractC1187a2.M(i13, i3 + 1, i10);
                return;
            }
            iF0 = i14;
        }
    }

    public boolean needsAllocArrays() {
        return this.table == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v3) {
        if (needsAllocArrays()) {
            allocArrays();
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(k, v3);
        }
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireKeys = requireKeys();
        Object[] objArrRequireValues = requireValues();
        int i3 = this.size;
        int i10 = i3 + 1;
        int iE0 = AbstractC1187a2.e0(k);
        int iHashTableMask = hashTableMask();
        int i11 = iE0 & iHashTableMask;
        int iF0 = AbstractC1187a2.f0(i11, requireTable());
        if (iF0 != 0) {
            int i12 = ~iHashTableMask;
            int i13 = iE0 & i12;
            int i14 = 0;
            while (true) {
                int i15 = iF0 - 1;
                int i16 = iArrRequireEntries[i15];
                if ((i16 & i12) == i13 && com.google.common.base.y.u(k, objArrRequireKeys[i15])) {
                    V v8 = (V) objArrRequireValues[i15];
                    objArrRequireValues[i15] = v3;
                    accessEntry(i15);
                    return v8;
                }
                int i17 = i16 & iHashTableMask;
                i14++;
                if (i17 == 0) {
                    if (i14 < 9) {
                        if (i10 <= iHashTableMask) {
                            iArrRequireEntries[i15] = AbstractC1187a2.M(i16, i10, iHashTableMask);
                            break;
                        }
                        iHashTableMask = resizeTable(iHashTableMask, AbstractC1187a2.P(iHashTableMask), iE0, i3);
                        break;
                    }
                    return convertToHashFloodingResistantImplementation().put(k, v3);
                }
                k = k;
                v3 = v3;
                iF0 = i17;
            }
        } else if (i10 > iHashTableMask) {
            iHashTableMask = resizeTable(iHashTableMask, AbstractC1187a2.P(iHashTableMask), iE0, i3);
        } else {
            AbstractC1187a2.g0(i11, i10, requireTable());
        }
        int i18 = iHashTableMask;
        resizeMeMaybe(i10);
        insertEntry(i3, k, v3, iE0, i18);
        this.size = i10;
        incrementModCount();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.remove(obj);
        }
        V v3 = (V) removeHelper(obj);
        if (v3 == NOT_FOUND) {
            return null;
        }
        return v3;
    }

    public void resizeEntries(int i3) {
        this.entries = Arrays.copyOf(requireEntries(), i3);
        this.keys = Arrays.copyOf(requireKeys(), i3);
        this.values = Arrays.copyOf(requireValues(), i3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.size() : this.size;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            mapCreateHashFloodingResistantDelegate.putAll(mapDelegateOrNull);
            this.table = mapCreateHashFloodingResistantDelegate;
            return;
        }
        int i3 = this.size;
        if (i3 < requireEntries().length) {
            resizeEntries(i3);
        }
        int iH0 = AbstractC1187a2.h0(i3);
        int iHashTableMask = hashTableMask();
        if (iH0 < iHashTableMask) {
            resizeTable(iHashTableMask, iH0, 0, 0);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.valuesView;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionCreateValues = createValues();
        this.valuesView = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<V> valuesIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.values().iterator() : new C1235k0(this, 2);
    }

    public CompactHashMap(int i3) {
        init(i3);
    }

    public void accessEntry(int i3) {
    }
}
