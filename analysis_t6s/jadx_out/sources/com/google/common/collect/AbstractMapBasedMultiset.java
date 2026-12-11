package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractMapBasedMultiset<E> extends E implements Serializable {
    private static final long serialVersionUID = 0;
    transient C1233j3 backingMap;
    transient long size;

    public AbstractMapBasedMultiset(int i3) {
        this.backingMap = newBackingMap(i3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i3 = objectInputStream.readInt();
        this.backingMap = newBackingMap(3);
        AbstractC1187a2.U(this, objectInputStream, i3);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        AbstractC1187a2.p0(this, objectOutputStream);
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public final int add(E e10, int i3) {
        if (i3 == 0) {
            return count(e10);
        }
        com.google.common.base.y.e(i3, "occurrences cannot be negative: %s", i3 > 0);
        int iF = this.backingMap.f(e10);
        if (iF == -1) {
            this.backingMap.l(i3, e10);
            this.size += (long) i3;
            return 0;
        }
        int iE = this.backingMap.e(iF);
        long j = i3;
        long j2 = ((long) iE) + j;
        com.google.common.base.y.h(j2 <= 2147483647L, "too many occurrences: %s", j2);
        C1233j3 c1233j3 = this.backingMap;
        com.google.common.base.y.k(iF, c1233j3.c);
        c1233j3.f21891b[iF] = (int) j2;
        this.size += j;
        return iE;
    }

    public void addTo(InterfaceC1208e3 interfaceC1208e3) {
        interfaceC1208e3.getClass();
        int iC = this.backingMap.c();
        while (iC >= 0) {
            C1233j3 c1233j3 = this.backingMap;
            com.google.common.base.y.k(iC, c1233j3.c);
            interfaceC1208e3.add(c1233j3.f21890a[iC], this.backingMap.e(iC));
            iC = this.backingMap.j(iC);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.a();
        this.size = 0L;
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public final int count(Object obj) {
        return this.backingMap.d(obj);
    }

    @Override // com.google.common.collect.E
    public final int distinctElements() {
        return this.backingMap.c;
    }

    @Override // com.google.common.collect.E
    public final Iterator<E> elementIterator() {
        return new C1293w(this, 0);
    }

    @Override // com.google.common.collect.E
    public final Iterator<InterfaceC1203d3> entryIterator() {
        return new C1293w(this, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return AbstractC1187a2.J(this);
    }

    public abstract C1233j3 newBackingMap(int i3);

    @Override // com.google.common.collect.InterfaceC1208e3
    public final int remove(Object obj, int i3) {
        if (i3 == 0) {
            return count(obj);
        }
        com.google.common.base.y.e(i3, "occurrences cannot be negative: %s", i3 > 0);
        int iF = this.backingMap.f(obj);
        if (iF == -1) {
            return 0;
        }
        int iE = this.backingMap.e(iF);
        if (iE > i3) {
            C1233j3 c1233j3 = this.backingMap;
            com.google.common.base.y.k(iF, c1233j3.c);
            c1233j3.f21891b[iF] = iE - i3;
        } else {
            this.backingMap.n(iF);
            i3 = iE;
        }
        this.size -= (long) i3;
        return iE;
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public final int setCount(E e10, int i3) {
        int iL;
        AbstractC1187a2.o(i3, "count");
        C1233j3 c1233j3 = this.backingMap;
        if (i3 == 0) {
            c1233j3.getClass();
            iL = c1233j3.m(e10, AbstractC1187a2.e0(e10));
        } else {
            iL = c1233j3.l(i3, e10);
        }
        this.size += (long) (i3 - iL);
        return iL;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return com.google.common.primitives.h.h(this.size);
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public final boolean setCount(E e10, int i3, int i10) {
        AbstractC1187a2.o(i3, "oldCount");
        AbstractC1187a2.o(i10, "newCount");
        int iF = this.backingMap.f(e10);
        if (iF == -1) {
            if (i3 != 0) {
                return false;
            }
            if (i10 > 0) {
                this.backingMap.l(i10, e10);
                this.size += (long) i10;
            }
            return true;
        }
        if (this.backingMap.e(iF) != i3) {
            return false;
        }
        if (i10 == 0) {
            this.backingMap.n(iF);
            this.size -= (long) i3;
            return true;
        }
        C1233j3 c1233j3 = this.backingMap;
        com.google.common.base.y.k(iF, c1233j3.c);
        c1233j3.f21891b[iF] = i10;
        this.size += (long) (i10 - i3);
        return true;
    }
}
