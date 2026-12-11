package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    transient Object[] elements;
    private transient int[] entries;
    private transient int metadata;
    private transient int size;
    private transient Object table;

    public CompactHashSet() {
        init(3);
    }

    public static <E> CompactHashSet<E> create() {
        return new CompactHashSet<>();
    }

    private Set<E> createHashFloodingResistantDelegate(int i3) {
        return new LinkedHashSet(i3, 1.0f);
    }

    public static <E> CompactHashSet<E> createWithExpectedSize(int i3) {
        return new CompactHashSet<>(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public E element(int i3) {
        return (E) requireElements()[i3];
    }

    private int entry(int i3) {
        return requireEntries()[i3];
    }

    private int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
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
            add(objectInputStream.readObject());
        }
    }

    private Object[] requireElements() {
        Object[] objArr = this.elements;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private int[] requireEntries() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private Object requireTable() {
        Object obj = this.table;
        Objects.requireNonNull(obj);
        return obj;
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

    private void setElement(int i3, E e10) {
        requireElements()[i3] = e10;
    }

    private void setEntry(int i3, int i10) {
        requireEntries()[i3] = i10;
    }

    private void setHashTableMask(int i3) {
        this.metadata = AbstractC1187a2.M(this.metadata, 32 - Integer.numberOfLeadingZeros(i3), 31);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e10) {
        if (needsAllocArrays()) {
            allocArrays();
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.add(e10);
        }
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireElements = requireElements();
        int i3 = this.size;
        int i10 = i3 + 1;
        int iE0 = AbstractC1187a2.e0(e10);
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
                if ((i16 & i12) == i13 && com.google.common.base.y.u(e10, objArrRequireElements[i15])) {
                    return false;
                }
                int i17 = i16 & iHashTableMask;
                i14++;
                if (i17 != 0) {
                    iF0 = i17;
                } else {
                    if (i14 >= 9) {
                        return convertToHashFloodingResistantImplementation().add(e10);
                    }
                    if (i10 > iHashTableMask) {
                        iHashTableMask = resizeTable(iHashTableMask, AbstractC1187a2.P(iHashTableMask), iE0, i3);
                    } else {
                        iArrRequireEntries[i15] = AbstractC1187a2.M(i16, i10, iHashTableMask);
                    }
                }
            }
        } else if (i10 > iHashTableMask) {
            iHashTableMask = resizeTable(iHashTableMask, AbstractC1187a2.P(iHashTableMask), iE0, i3);
        } else {
            AbstractC1187a2.g0(i11, i10, requireTable());
        }
        resizeMeMaybe(i10);
        insertEntry(i3, e10, iE0, iHashTableMask);
        this.size = i10;
        incrementModCount();
        return true;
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
        this.elements = new Object[i3];
        return i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            this.metadata = com.google.common.primitives.h.c(size(), 3);
            setDelegateOrNull.clear();
            this.table = null;
            this.size = 0;
            return;
        }
        Arrays.fill(requireElements(), 0, this.size, (Object) null);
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.contains(obj);
        }
        int iE0 = AbstractC1187a2.e0(obj);
        int iHashTableMask = hashTableMask();
        int iF0 = AbstractC1187a2.f0(iE0 & iHashTableMask, requireTable());
        if (iF0 == 0) {
            return false;
        }
        int i3 = ~iHashTableMask;
        int i10 = iE0 & i3;
        do {
            int i11 = iF0 - 1;
            int iEntry = entry(i11);
            if ((iEntry & i3) == i10 && com.google.common.base.y.u(obj, element(i11))) {
                return true;
            }
            iF0 = iEntry & iHashTableMask;
        } while (iF0 != 0);
        return false;
    }

    public Set<E> convertToHashFloodingResistantImplementation() {
        Set<E> setCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            setCreateHashFloodingResistantDelegate.add(element(iFirstEntryIndex));
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.table = setCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.elements = null;
        incrementModCount();
        return setCreateHashFloodingResistantDelegate;
    }

    public Set<E> delegateOrNull() {
        Object obj = this.table;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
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

    public void insertEntry(int i3, E e10, int i10, int i11) {
        setEntry(i3, AbstractC1187a2.M(i10, 0, i11));
        setElement(i3, e10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isUsingHashFloodingResistance() {
        return delegateOrNull() != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.iterator() : new C1250n0(this);
    }

    public void moveLastEntry(int i3, int i10) {
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireElements = requireElements();
        int size = size();
        int i11 = size - 1;
        if (i3 >= i11) {
            objArrRequireElements[i3] = null;
            iArrRequireEntries[i3] = 0;
            return;
        }
        Object obj = objArrRequireElements[i11];
        objArrRequireElements[i3] = obj;
        objArrRequireElements[i11] = null;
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.remove(obj);
        }
        int iHashTableMask = hashTableMask();
        int iV = AbstractC1187a2.V(obj, null, iHashTableMask, requireTable(), requireEntries(), requireElements(), null);
        if (iV == -1) {
            return false;
        }
        moveLastEntry(iV, iHashTableMask);
        this.size--;
        incrementModCount();
        return true;
    }

    public void resizeEntries(int i3) {
        this.entries = Arrays.copyOf(requireEntries(), i3);
        this.elements = Arrays.copyOf(requireElements(), i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.size() : this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (needsAllocArrays()) {
            return new Object[0];
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.toArray() : Arrays.copyOf(requireElements(), this.size);
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            Set<E> setCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            setCreateHashFloodingResistantDelegate.addAll(setDelegateOrNull);
            this.table = setCreateHashFloodingResistantDelegate;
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

    public static <E> CompactHashSet<E> create(Collection<? extends E> collection) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactHashSetCreateWithExpectedSize.addAll(collection);
        return compactHashSetCreateWithExpectedSize;
    }

    public CompactHashSet(int i3) {
        init(i3);
    }

    @SafeVarargs
    public static <E> CompactHashSet<E> create(E... eArr) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactHashSetCreateWithExpectedSize, eArr);
        return compactHashSetCreateWithExpectedSize;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (needsAllocArrays()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return (T[]) setDelegateOrNull.toArray(tArr);
        }
        Object[] objArrRequireElements = requireElements();
        int i3 = this.size;
        com.google.common.base.y.n(0, i3, objArrRequireElements.length);
        if (tArr.length < i3) {
            if (tArr.length != 0) {
                tArr = (T[]) Arrays.copyOf(tArr, 0);
            }
            tArr = (T[]) Arrays.copyOf(tArr, i3);
        } else if (tArr.length > i3) {
            tArr[i3] = null;
        }
        System.arraycopy(objArrRequireElements, 0, tArr, 0, i3);
        return tArr;
    }
}
