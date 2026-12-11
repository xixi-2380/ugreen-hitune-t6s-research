package com.google.protobuf;

import D0.c;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class ProtobufArrayList<E> extends AbstractProtobufList<E> implements RandomAccess {
    private static final Object[] EMPTY_ARRAY;
    private static final ProtobufArrayList<Object> EMPTY_LIST;
    private E[] array;
    private int size;

    static {
        Object[] objArr = new Object[0];
        EMPTY_ARRAY = objArr;
        EMPTY_LIST = new ProtobufArrayList<>(objArr, 0, false);
    }

    public ProtobufArrayList() {
        this(EMPTY_ARRAY, 0, true);
    }

    private static <E> E[] createArray(int i3) {
        return (E[]) new Object[i3];
    }

    public static <E> ProtobufArrayList<E> emptyList() {
        return (ProtobufArrayList<E>) EMPTY_LIST;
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

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        ensureIsMutable();
        int i3 = this.size;
        E[] eArr = this.array;
        if (i3 == eArr.length) {
            this.array = (E[]) Arrays.copyOf(this.array, growSize(eArr.length));
        }
        E[] eArr2 = this.array;
        int i10 = this.size;
        this.size = i10 + 1;
        eArr2[i10] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void ensureCapacity(int i3) {
        E[] eArr = this.array;
        if (i3 <= eArr.length) {
            return;
        }
        if (eArr.length == 0) {
            this.array = (E[]) new Object[Math.max(i3, 10)];
            return;
        }
        int length = eArr.length;
        while (length < i3) {
            length = growSize(length);
        }
        this.array = (E[]) Arrays.copyOf(this.array, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i3) {
        ensureIndexInRange(i3);
        return this.array[i3];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public E remove(int i3) {
        ensureIsMutable();
        ensureIndexInRange(i3);
        E[] eArr = this.array;
        E e10 = eArr[i3];
        int i10 = this.size;
        if (i3 < i10 - 1) {
            System.arraycopy(eArr, i3 + 1, eArr, i3, (i10 - i3) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public E set(int i3, E e10) {
        ensureIsMutable();
        ensureIndexInRange(i3);
        E[] eArr = this.array;
        E e11 = eArr[i3];
        eArr[i3] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private ProtobufArrayList(E[] eArr, int i3, boolean z10) {
        super(z10);
        this.array = eArr;
        this.size = i3;
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public ProtobufArrayList<E> mutableCopyWithCapacity2(int i3) {
        if (i3 >= this.size) {
            return new ProtobufArrayList<>(i3 == 0 ? EMPTY_ARRAY : Arrays.copyOf(this.array, i3), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i3, E e10) {
        int i10;
        ensureIsMutable();
        if (i3 >= 0 && i3 <= (i10 = this.size)) {
            E[] eArr = this.array;
            if (i10 < eArr.length) {
                System.arraycopy(eArr, i3, eArr, i3 + 1, i10 - i3);
            } else {
                E[] eArr2 = (E[]) createArray(growSize(eArr.length));
                System.arraycopy(this.array, 0, eArr2, 0, i3);
                System.arraycopy(this.array, i3, eArr2, i3 + 1, this.size - i3);
                this.array = eArr2;
            }
            this.array[i3] = e10;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i3));
    }
}
