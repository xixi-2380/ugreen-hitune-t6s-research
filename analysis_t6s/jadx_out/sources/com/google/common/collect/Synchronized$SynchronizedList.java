package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Synchronized$SynchronizedList<E> extends Synchronized$SynchronizedCollection<E> implements List<E> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedList(List<E> list, Object obj) {
        super(list, obj);
    }

    @Override // java.util.List
    public void add(int i3, E e10) {
        synchronized (this.mutex) {
            delegate().add(i3, e10);
        }
    }

    @Override // java.util.List
    public boolean addAll(int i3, Collection<? extends E> collection) {
        boolean zAddAll;
        synchronized (this.mutex) {
            zAddAll = delegate().addAll(i3, collection);
        }
        return zAddAll;
    }

    @Override // java.util.Collection, java.util.List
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

    @Override // java.util.List
    public E get(int i3) {
        E e10;
        synchronized (this.mutex) {
            e10 = delegate().get(i3);
        }
        return e10;
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int iHashCode;
        synchronized (this.mutex) {
            iHashCode = delegate().hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        int iIndexOf;
        synchronized (this.mutex) {
            iIndexOf = delegate().indexOf(obj);
        }
        return iIndexOf;
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        int iLastIndexOf;
        synchronized (this.mutex) {
            iLastIndexOf = delegate().lastIndexOf(obj);
        }
        return iLastIndexOf;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return delegate().listIterator();
    }

    @Override // java.util.List
    public E remove(int i3) {
        E eRemove;
        synchronized (this.mutex) {
            eRemove = delegate().remove(i3);
        }
        return eRemove;
    }

    @Override // java.util.List
    public E set(int i3, E e10) {
        E e11;
        synchronized (this.mutex) {
            e11 = delegate().set(i3, e10);
        }
        return e11;
    }

    @Override // java.util.List
    public List<E> subList(int i3, int i10) {
        List<E> listL;
        synchronized (this.mutex) {
            listL = AbstractC1187a2.L(delegate().subList(i3, i10), this.mutex);
        }
        return listL;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i3) {
        return delegate().listIterator(i3);
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedCollection, com.google.common.collect.Synchronized$SynchronizedObject
    public List<E> delegate() {
        return (List) super.delegate();
    }
}
