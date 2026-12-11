package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumMultiset<E extends Enum<E>> extends E implements Serializable {
    private static final long serialVersionUID = 0;
    private transient int[] counts;
    private transient int distinctElements;
    private transient E[] enumConstants;
    private transient long size;
    private transient Class<E> type;

    private EnumMultiset(Class<E> cls) {
        this.type = cls;
        com.google.common.base.y.f(cls.isEnum());
        E[] enumConstants = cls.getEnumConstants();
        this.enumConstants = enumConstants;
        this.counts = new int[enumConstants.length];
    }

    public static /* synthetic */ int access$210(EnumMultiset enumMultiset) {
        int i3 = enumMultiset.distinctElements;
        enumMultiset.distinctElements = i3 - 1;
        return i3;
    }

    public static /* synthetic */ long access$322(EnumMultiset enumMultiset, long j) {
        long j2 = enumMultiset.size - j;
        enumMultiset.size = j2;
        return j2;
    }

    private void checkIsE(Object obj) {
        obj.getClass();
        if (isActuallyE(obj)) {
            return;
        }
        throw new ClassCastException("Expected an " + this.type + " but got " + obj);
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Class<E> cls) {
        return new EnumMultiset<>(cls);
    }

    private boolean isActuallyE(Object obj) {
        if (obj instanceof Enum) {
            Enum r5 = (Enum) obj;
            int iOrdinal = r5.ordinal();
            E[] eArr = this.enumConstants;
            if (iOrdinal < eArr.length && eArr[iOrdinal] == r5) {
                return true;
            }
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        Class<E> cls = (Class) object;
        this.type = cls;
        E[] enumConstants = cls.getEnumConstants();
        this.enumConstants = enumConstants;
        this.counts = new int[enumConstants.length];
        AbstractC1187a2.U(this, objectInputStream, objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.type);
        AbstractC1187a2.p0(this, objectOutputStream);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.counts, 0);
        this.size = 0L;
        this.distinctElements = 0;
    }

    @Override // com.google.common.collect.E, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int count(Object obj) {
        if (obj == null || !isActuallyE(obj)) {
            return 0;
        }
        return this.counts[((Enum) obj).ordinal()];
    }

    @Override // com.google.common.collect.E
    public int distinctElements() {
        return this.distinctElements;
    }

    @Override // com.google.common.collect.E
    public Iterator<E> elementIterator() {
        return new A0(this, 0);
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.E
    public Iterator<InterfaceC1203d3> entryIterator() {
        return new A0(this, 1);
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.E, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return AbstractC1187a2.J(this);
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int remove(Object obj, int i3) {
        if (obj != null && isActuallyE(obj)) {
            Enum r3 = (Enum) obj;
            AbstractC1187a2.o(i3, "occurrences");
            if (i3 == 0) {
                return count(obj);
            }
            int iOrdinal = r3.ordinal();
            int[] iArr = this.counts;
            int i10 = iArr[iOrdinal];
            if (i10 != 0) {
                if (i10 > i3) {
                    iArr[iOrdinal] = i10 - i3;
                    this.size -= (long) i3;
                    return i10;
                }
                iArr[iOrdinal] = 0;
                this.distinctElements--;
                this.size -= (long) i10;
                return i10;
            }
        }
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return com.google.common.primitives.h.h(this.size);
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> iterable) {
        Iterator<E> it = iterable.iterator();
        com.google.common.base.y.g(it.hasNext(), "EnumMultiset constructor passed empty Iterable");
        EnumMultiset<E> enumMultiset = new EnumMultiset<>(it.next().getDeclaringClass());
        AbstractC1187a2.g(iterable, enumMultiset);
        return enumMultiset;
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public int add(E e10, int i3) {
        checkIsE(e10);
        AbstractC1187a2.o(i3, "occurrences");
        if (i3 == 0) {
            return count(e10);
        }
        int iOrdinal = e10.ordinal();
        int i10 = this.counts[iOrdinal];
        long j = i3;
        long j2 = ((long) i10) + j;
        com.google.common.base.y.h(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.counts[iOrdinal] = (int) j2;
        if (i10 == 0) {
            this.distinctElements++;
        }
        this.size += j;
        return i10;
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public boolean setCount(Object obj, int i3, int i10) {
        return AbstractC1187a2.b0(this, obj, i3, i10);
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public int setCount(E e10, int i3) {
        checkIsE(e10);
        AbstractC1187a2.o(i3, "count");
        int iOrdinal = e10.ordinal();
        int[] iArr = this.counts;
        int i10 = iArr[iOrdinal];
        iArr[iOrdinal] = i3;
        this.size += (long) (i3 - i10);
        if (i10 == 0 && i3 > 0) {
            this.distinctElements++;
            return i10;
        }
        if (i10 > 0 && i3 == 0) {
            this.distinctElements--;
        }
        return i10;
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> iterable, Class<E> cls) {
        EnumMultiset<E> enumMultisetCreate = create(cls);
        AbstractC1187a2.g(iterable, enumMultisetCreate);
        return enumMultisetCreate;
    }
}
