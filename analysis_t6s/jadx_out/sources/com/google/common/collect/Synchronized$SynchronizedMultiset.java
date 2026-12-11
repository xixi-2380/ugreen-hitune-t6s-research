package com.google.common.collect;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Synchronized$SynchronizedMultiset<E> extends Synchronized$SynchronizedCollection<E> implements InterfaceC1208e3 {
    private static final long serialVersionUID = 0;
    transient Set<E> elementSet;
    transient Set<InterfaceC1203d3> entrySet;

    public Synchronized$SynchronizedMultiset(InterfaceC1208e3 interfaceC1208e3, Object obj) {
        super(interfaceC1208e3, obj);
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int add(E e10, int i3) {
        int iAdd;
        synchronized (this.mutex) {
            iAdd = delegate().add(e10, i3);
        }
        return iAdd;
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int count(Object obj) {
        int iCount;
        synchronized (this.mutex) {
            iCount = delegate().count(obj);
        }
        return iCount;
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public Set<E> elementSet() {
        Set<E> set;
        synchronized (this.mutex) {
            try {
                if (this.elementSet == null) {
                    this.elementSet = AbstractC1187a2.c(delegate().elementSet(), this.mutex);
                }
                set = this.elementSet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public Set<InterfaceC1203d3> entrySet() {
        Set<InterfaceC1203d3> set;
        synchronized (this.mutex) {
            try {
                if (this.entrySet == null) {
                    this.entrySet = AbstractC1187a2.c(delegate().entrySet(), this.mutex);
                }
                set = this.entrySet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    @Override // java.util.Collection, com.google.common.collect.InterfaceC1208e3
    public boolean equals(Object obj) {
        boolean zEquals;
        if (obj == this) {
            return true;
        }
        synchronized (this.mutex) {
            zEquals = delegate().equals(obj);
        }
        return zEquals;
    }

    @Override // java.util.Collection, com.google.common.collect.InterfaceC1208e3
    public int hashCode() {
        int iHashCode;
        synchronized (this.mutex) {
            iHashCode = delegate().hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int remove(Object obj, int i3) {
        int iRemove;
        synchronized (this.mutex) {
            iRemove = delegate().remove(obj, i3);
        }
        return iRemove;
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int setCount(E e10, int i3) {
        int count;
        synchronized (this.mutex) {
            count = delegate().setCount(e10, i3);
        }
        return count;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedCollection, com.google.common.collect.Synchronized$SynchronizedObject
    public InterfaceC1208e3 delegate() {
        return (InterfaceC1208e3) super.delegate();
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public boolean setCount(E e10, int i3, int i10) {
        boolean count;
        synchronized (this.mutex) {
            count = delegate().setCount(e10, i3, i10);
        }
        return count;
    }
}
