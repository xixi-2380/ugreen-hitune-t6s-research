package com.google.protobuf;

import D0.c;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class BooleanArrayList extends AbstractProtobufList<Boolean> implements Internal.BooleanList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final boolean[] EMPTY_ARRAY;
    private static final BooleanArrayList EMPTY_LIST;
    private boolean[] array;
    private int size;

    static {
        boolean[] zArr = new boolean[0];
        EMPTY_ARRAY = zArr;
        EMPTY_LIST = new BooleanArrayList(zArr, 0, false);
    }

    public BooleanArrayList() {
        this(EMPTY_ARRAY, 0, true);
    }

    public static BooleanArrayList emptyList() {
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
    public boolean addAll(Collection<? extends Boolean> collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof BooleanArrayList)) {
            return super.addAll(collection);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) collection;
        int i3 = booleanArrayList.size;
        if (i3 == 0) {
            return false;
        }
        int i10 = this.size;
        if (Integer.MAX_VALUE - i10 < i3) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i3;
        boolean[] zArr = this.array;
        if (i11 > zArr.length) {
            this.array = Arrays.copyOf(zArr, i11);
        }
        System.arraycopy(booleanArrayList.array, 0, this.array, this.size, booleanArrayList.size);
        this.size = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public void addBoolean(boolean z10) {
        ensureIsMutable();
        int i3 = this.size;
        boolean[] zArr = this.array;
        if (i3 == zArr.length) {
            boolean[] zArr2 = new boolean[growSize(zArr.length)];
            System.arraycopy(this.array, 0, zArr2, 0, this.size);
            this.array = zArr2;
        }
        boolean[] zArr3 = this.array;
        int i10 = this.size;
        this.size = i10 + 1;
        zArr3[i10] = z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public void ensureCapacity(int i3) {
        boolean[] zArr = this.array;
        if (i3 <= zArr.length) {
            return;
        }
        if (zArr.length == 0) {
            this.array = new boolean[Math.max(i3, 10)];
            return;
        }
        int length = zArr.length;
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
        if (!(obj instanceof BooleanArrayList)) {
            return super.equals(obj);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) obj;
        if (this.size != booleanArrayList.size) {
            return false;
        }
        boolean[] zArr = booleanArrayList.array;
        for (int i3 = 0; i3 < this.size; i3++) {
            if (this.array[i3] != zArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public boolean getBoolean(int i3) {
        ensureIndexInRange(i3);
        return this.array[i3];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashBoolean = 1;
        for (int i3 = 0; i3 < this.size; i3++) {
            iHashBoolean = (iHashBoolean * 31) + Internal.hashBoolean(this.array[i3]);
        }
        return iHashBoolean;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.array[i3] == zBooleanValue) {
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
        boolean[] zArr = this.array;
        System.arraycopy(zArr, i10, zArr, i3, this.size - i10);
        this.size -= i10 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public boolean setBoolean(int i3, boolean z10) {
        ensureIsMutable();
        ensureIndexInRange(i3);
        boolean[] zArr = this.array;
        boolean z11 = zArr[i3];
        zArr[i3] = z10;
        return z11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private BooleanArrayList(boolean[] zArr, int i3, boolean z10) {
        super(z10);
        this.array = zArr;
        this.size = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public Boolean get(int i3) {
        return Boolean.valueOf(getBoolean(i3));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Boolean> mutableCopyWithCapacity2(int i3) {
        if (i3 >= this.size) {
            return new BooleanArrayList(i3 == 0 ? EMPTY_ARRAY : Arrays.copyOf(this.array, i3), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Boolean remove(int i3) {
        ensureIsMutable();
        ensureIndexInRange(i3);
        boolean[] zArr = this.array;
        boolean z10 = zArr[i3];
        int i10 = this.size;
        if (i3 < i10 - 1) {
            System.arraycopy(zArr, i3 + 1, zArr, i3, (i10 - i3) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Boolean set(int i3, Boolean bool) {
        return Boolean.valueOf(setBoolean(i3, bool.booleanValue()));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Boolean bool) {
        addBoolean(bool.booleanValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i3, Boolean bool) {
        addBoolean(i3, bool.booleanValue());
    }

    private void addBoolean(int i3, boolean z10) {
        int i10;
        ensureIsMutable();
        if (i3 >= 0 && i3 <= (i10 = this.size)) {
            boolean[] zArr = this.array;
            if (i10 < zArr.length) {
                System.arraycopy(zArr, i3, zArr, i3 + 1, i10 - i3);
            } else {
                boolean[] zArr2 = new boolean[growSize(zArr.length)];
                System.arraycopy(this.array, 0, zArr2, 0, i3);
                System.arraycopy(this.array, i3, zArr2, i3 + 1, this.size - i3);
                this.array = zArr2;
            }
            this.array[i3] = z10;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i3));
    }
}
