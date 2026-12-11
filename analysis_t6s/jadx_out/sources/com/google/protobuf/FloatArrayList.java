package com.google.protobuf;

import D0.c;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class FloatArrayList extends AbstractProtobufList<Float> implements Internal.FloatList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final float[] EMPTY_ARRAY;
    private static final FloatArrayList EMPTY_LIST;
    private float[] array;
    private int size;

    static {
        float[] fArr = new float[0];
        EMPTY_ARRAY = fArr;
        EMPTY_LIST = new FloatArrayList(fArr, 0, false);
    }

    public FloatArrayList() {
        this(EMPTY_ARRAY, 0, true);
    }

    public static FloatArrayList emptyList() {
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
    public boolean addAll(Collection<? extends Float> collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof FloatArrayList)) {
            return super.addAll(collection);
        }
        FloatArrayList floatArrayList = (FloatArrayList) collection;
        int i3 = floatArrayList.size;
        if (i3 == 0) {
            return false;
        }
        int i10 = this.size;
        if (Integer.MAX_VALUE - i10 < i3) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i3;
        float[] fArr = this.array;
        if (i11 > fArr.length) {
            this.array = Arrays.copyOf(fArr, i11);
        }
        System.arraycopy(floatArrayList.array, 0, this.array, this.size, floatArrayList.size);
        this.size = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public void addFloat(float f10) {
        ensureIsMutable();
        int i3 = this.size;
        float[] fArr = this.array;
        if (i3 == fArr.length) {
            float[] fArr2 = new float[growSize(fArr.length)];
            System.arraycopy(this.array, 0, fArr2, 0, this.size);
            this.array = fArr2;
        }
        float[] fArr3 = this.array;
        int i10 = this.size;
        this.size = i10 + 1;
        fArr3[i10] = f10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public void ensureCapacity(int i3) {
        float[] fArr = this.array;
        if (i3 <= fArr.length) {
            return;
        }
        if (fArr.length == 0) {
            this.array = new float[Math.max(i3, 10)];
            return;
        }
        int length = fArr.length;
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
        if (!(obj instanceof FloatArrayList)) {
            return super.equals(obj);
        }
        FloatArrayList floatArrayList = (FloatArrayList) obj;
        if (this.size != floatArrayList.size) {
            return false;
        }
        float[] fArr = floatArrayList.array;
        for (int i3 = 0; i3 < this.size; i3++) {
            if (Float.floatToIntBits(this.array[i3]) != Float.floatToIntBits(fArr[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public float getFloat(int i3) {
        ensureIndexInRange(i3);
        return this.array[i3];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i3 = 0; i3 < this.size; i3++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.array[i3]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.array[i3] == fFloatValue) {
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
        float[] fArr = this.array;
        System.arraycopy(fArr, i10, fArr, i3, this.size - i10);
        this.size -= i10 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public float setFloat(int i3, float f10) {
        ensureIsMutable();
        ensureIndexInRange(i3);
        float[] fArr = this.array;
        float f11 = fArr[i3];
        fArr[i3] = f10;
        return f11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private FloatArrayList(float[] fArr, int i3, boolean z10) {
        super(z10);
        this.array = fArr;
        this.size = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public Float get(int i3) {
        return Float.valueOf(getFloat(i3));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Float> mutableCopyWithCapacity2(int i3) {
        if (i3 >= this.size) {
            return new FloatArrayList(i3 == 0 ? EMPTY_ARRAY : Arrays.copyOf(this.array, i3), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Float remove(int i3) {
        ensureIsMutable();
        ensureIndexInRange(i3);
        float[] fArr = this.array;
        float f10 = fArr[i3];
        int i10 = this.size;
        if (i3 < i10 - 1) {
            System.arraycopy(fArr, i3 + 1, fArr, i3, (i10 - i3) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Float set(int i3, Float f10) {
        return Float.valueOf(setFloat(i3, f10.floatValue()));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Float f10) {
        addFloat(f10.floatValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i3, Float f10) {
        addFloat(i3, f10.floatValue());
    }

    private void addFloat(int i3, float f10) {
        int i10;
        ensureIsMutable();
        if (i3 >= 0 && i3 <= (i10 = this.size)) {
            float[] fArr = this.array;
            if (i10 < fArr.length) {
                System.arraycopy(fArr, i3, fArr, i3 + 1, i10 - i3);
            } else {
                float[] fArr2 = new float[growSize(fArr.length)];
                System.arraycopy(this.array, 0, fArr2, 0, i3);
                System.arraycopy(this.array, i3, fArr2, i3 + 1, this.size - i3);
                this.array = fArr2;
            }
            this.array[i3] = f10;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i3));
    }
}
