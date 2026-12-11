package com.google.protobuf;

import D0.c;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class LongArrayList extends AbstractProtobufList<Long> implements Internal.LongList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final long[] EMPTY_ARRAY;
    private static final LongArrayList EMPTY_LIST;
    private long[] array;
    private int size;

    static {
        long[] jArr = new long[0];
        EMPTY_ARRAY = jArr;
        EMPTY_LIST = new LongArrayList(jArr, 0, false);
    }

    public LongArrayList() {
        this(EMPTY_ARRAY, 0, true);
    }

    public static LongArrayList emptyList() {
        return EMPTY_LIST;
    }

    private void ensureIndexInRange(int i3) {
        if (i3 < 0 || i3 >= this.size) {
            throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i3));
        }
    }

    private static int growSize(int i3) {
        return Math.max(((i3 * 3) / 2) + 1, 10);
    }

    private String makeOutOfBoundsExceptionMessage(int i3) {
        StringBuilder sbP = c.p(i3, "Index:", ", Size:");
        sbP.append(this.size);
        return sbP.toString();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof LongArrayList)) {
            return super.addAll(collection);
        }
        LongArrayList longArrayList = (LongArrayList) collection;
        int i3 = longArrayList.size;
        if (i3 == 0) {
            return false;
        }
        int i10 = this.size;
        if (Integer.MAX_VALUE - i10 < i3) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i3;
        long[] jArr = this.array;
        if (i11 > jArr.length) {
            this.array = Arrays.copyOf(jArr, i11);
        }
        System.arraycopy(longArrayList.array, 0, this.array, this.size, longArrayList.size);
        this.size = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.LongList
    public void addLong(long j) {
        ensureIsMutable();
        int i3 = this.size;
        long[] jArr = this.array;
        if (i3 == jArr.length) {
            long[] jArr2 = new long[growSize(jArr.length)];
            System.arraycopy(this.array, 0, jArr2, 0, this.size);
            this.array = jArr2;
        }
        long[] jArr3 = this.array;
        int i10 = this.size;
        this.size = i10 + 1;
        jArr3[i10] = j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public void ensureCapacity(int i3) {
        long[] jArr = this.array;
        if (i3 <= jArr.length) {
            return;
        }
        if (jArr.length == 0) {
            this.array = new long[Math.max(i3, 10)];
            return;
        }
        int length = jArr.length;
        while (length < i3) {
            length = growSize(length);
        }
        this.array = Arrays.copyOf(this.array, length);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongArrayList)) {
            return super.equals(obj);
        }
        LongArrayList longArrayList = (LongArrayList) obj;
        if (this.size != longArrayList.size) {
            return false;
        }
        long[] jArr = longArrayList.array;
        for (int i3 = 0; i3 < this.size; i3++) {
            if (this.array[i3] != jArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.LongList
    public long getLong(int i3) {
        ensureIndexInRange(i3);
        return this.array[i3];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashLong = 1;
        for (int i3 = 0; i3 < this.size; i3++) {
            iHashLong = (iHashLong * 31) + Internal.hashLong(this.array[i3]);
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.array[i3] == jLongValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i3, int i10) {
        ensureIsMutable();
        if (i10 < i3) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.array;
        System.arraycopy(jArr, i10, jArr, i3, this.size - i10);
        this.size -= i10 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.LongList
    public long setLong(int i3, long j) {
        ensureIsMutable();
        ensureIndexInRange(i3);
        long[] jArr = this.array;
        long j2 = jArr[i3];
        jArr[i3] = j;
        return j2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private LongArrayList(long[] jArr, int i3, boolean z10) {
        super(z10);
        this.array = jArr;
        this.size = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int i3) {
        return Long.valueOf(getLong(i3));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Long> mutableCopyWithCapacity2(int i3) {
        if (i3 >= this.size) {
            return new LongArrayList(i3 == 0 ? EMPTY_ARRAY : Arrays.copyOf(this.array, i3), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Long remove(int i3) {
        ensureIsMutable();
        ensureIndexInRange(i3);
        long[] jArr = this.array;
        long j = jArr[i3];
        int i10 = this.size;
        if (i3 < i10 - 1) {
            System.arraycopy(jArr, i3 + 1, jArr, i3, (i10 - i3) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Long set(int i3, Long l3) {
        return Long.valueOf(setLong(i3, l3.longValue()));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Long l3) {
        addLong(l3.longValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i3, Long l3) {
        addLong(i3, l3.longValue());
    }

    private void addLong(int i3, long j) {
        int i10;
        ensureIsMutable();
        if (i3 >= 0 && i3 <= (i10 = this.size)) {
            long[] jArr = this.array;
            if (i10 < jArr.length) {
                System.arraycopy(jArr, i3, jArr, i3 + 1, i10 - i3);
            } else {
                long[] jArr2 = new long[growSize(jArr.length)];
                System.arraycopy(this.array, 0, jArr2, 0, i3);
                System.arraycopy(this.array, i3, jArr2, i3 + 1, this.size - i3);
                this.array = jArr2;
            }
            this.array[i3] = j;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i3));
    }
}
