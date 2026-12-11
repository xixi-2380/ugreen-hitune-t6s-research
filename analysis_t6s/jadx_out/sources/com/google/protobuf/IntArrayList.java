package com.google.protobuf;

import D0.c;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class IntArrayList extends AbstractProtobufList<Integer> implements Internal.IntList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final int[] EMPTY_ARRAY;
    private static final IntArrayList EMPTY_LIST;
    private int[] array;
    private int size;

    static {
        int[] iArr = new int[0];
        EMPTY_ARRAY = iArr;
        EMPTY_LIST = new IntArrayList(iArr, 0, false);
    }

    public IntArrayList() {
        this(EMPTY_ARRAY, 0, true);
    }

    public static IntArrayList emptyList() {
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
    public boolean addAll(Collection<? extends Integer> collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof IntArrayList)) {
            return super.addAll(collection);
        }
        IntArrayList intArrayList = (IntArrayList) collection;
        int i3 = intArrayList.size;
        if (i3 == 0) {
            return false;
        }
        int i10 = this.size;
        if (Integer.MAX_VALUE - i10 < i3) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i3;
        int[] iArr = this.array;
        if (i11 > iArr.length) {
            this.array = Arrays.copyOf(iArr, i11);
        }
        System.arraycopy(intArrayList.array, 0, this.array, this.size, intArrayList.size);
        this.size = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.IntList
    public void addInt(int i3) {
        ensureIsMutable();
        int i10 = this.size;
        int[] iArr = this.array;
        if (i10 == iArr.length) {
            int[] iArr2 = new int[growSize(iArr.length)];
            System.arraycopy(this.array, 0, iArr2, 0, this.size);
            this.array = iArr2;
        }
        int[] iArr3 = this.array;
        int i11 = this.size;
        this.size = i11 + 1;
        iArr3[i11] = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public void ensureCapacity(int i3) {
        int[] iArr = this.array;
        if (i3 <= iArr.length) {
            return;
        }
        if (iArr.length == 0) {
            this.array = new int[Math.max(i3, 10)];
            return;
        }
        int length = iArr.length;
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
        if (!(obj instanceof IntArrayList)) {
            return super.equals(obj);
        }
        IntArrayList intArrayList = (IntArrayList) obj;
        if (this.size != intArrayList.size) {
            return false;
        }
        int[] iArr = intArrayList.array;
        for (int i3 = 0; i3 < this.size; i3++) {
            if (this.array[i3] != iArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.IntList
    public int getInt(int i3) {
        ensureIndexInRange(i3);
        return this.array[i3];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i3 = 1;
        for (int i10 = 0; i10 < this.size; i10++) {
            i3 = (i3 * 31) + this.array[i10];
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.array[i3] == iIntValue) {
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
        int[] iArr = this.array;
        System.arraycopy(iArr, i10, iArr, i3, this.size - i10);
        this.size -= i10 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.IntList
    public int setInt(int i3, int i10) {
        ensureIsMutable();
        ensureIndexInRange(i3);
        int[] iArr = this.array;
        int i11 = iArr[i3];
        iArr[i3] = i10;
        return i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private IntArrayList(int[] iArr, int i3, boolean z10) {
        super(z10);
        this.array = iArr;
        this.size = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer get(int i3) {
        return Integer.valueOf(getInt(i3));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Integer> mutableCopyWithCapacity2(int i3) {
        if (i3 >= this.size) {
            return new IntArrayList(i3 == 0 ? EMPTY_ARRAY : Arrays.copyOf(this.array, i3), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Integer remove(int i3) {
        ensureIsMutable();
        ensureIndexInRange(i3);
        int[] iArr = this.array;
        int i10 = iArr[i3];
        int i11 = this.size;
        if (i3 < i11 - 1) {
            System.arraycopy(iArr, i3 + 1, iArr, i3, (i11 - i3) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i10);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Integer set(int i3, Integer num) {
        return Integer.valueOf(setInt(i3, num.intValue()));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Integer num) {
        addInt(num.intValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i3, Integer num) {
        addInt(i3, num.intValue());
    }

    private void addInt(int i3, int i10) {
        int i11;
        ensureIsMutable();
        if (i3 >= 0 && i3 <= (i11 = this.size)) {
            int[] iArr = this.array;
            if (i11 < iArr.length) {
                System.arraycopy(iArr, i3, iArr, i3 + 1, i11 - i3);
            } else {
                int[] iArr2 = new int[growSize(iArr.length)];
                System.arraycopy(this.array, 0, iArr2, 0, i3);
                System.arraycopy(this.array, i3, iArr2, i3 + 1, this.size - i3);
                this.array = iArr2;
            }
            this.array[i3] = i10;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i3));
    }
}
