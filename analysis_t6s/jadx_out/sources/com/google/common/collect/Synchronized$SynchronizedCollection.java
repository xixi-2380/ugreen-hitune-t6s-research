package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Synchronized$SynchronizedCollection<E> extends Synchronized$SynchronizedObject implements Collection<E> {
    private static final long serialVersionUID = 0;

    @Override // java.util.Collection
    public boolean add(E e10) {
        boolean zAdd;
        synchronized (this.mutex) {
            zAdd = delegate().add(e10);
        }
        return zAdd;
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        boolean zAddAll;
        synchronized (this.mutex) {
            zAddAll = delegate().addAll(collection);
        }
        return zAddAll;
    }

    @Override // java.util.Collection
    public void clear() {
        synchronized (this.mutex) {
            delegate().clear();
        }
    }

    public boolean contains(Object obj) {
        boolean zContains;
        synchronized (this.mutex) {
            zContains = delegate().contains(obj);
        }
        return zContains;
    }

    public boolean containsAll(Collection<?> collection) {
        boolean zContainsAll;
        synchronized (this.mutex) {
            zContainsAll = delegate().containsAll(collection);
        }
        return zContainsAll;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.mutex) {
            zIsEmpty = delegate().isEmpty();
        }
        return zIsEmpty;
    }

    public Iterator<E> iterator() {
        return delegate().iterator();
    }

    public boolean remove(Object obj) {
        boolean zRemove;
        synchronized (this.mutex) {
            zRemove = delegate().remove(obj);
        }
        return zRemove;
    }

    public boolean removeAll(Collection<?> collection) {
        boolean zRemoveAll;
        synchronized (this.mutex) {
            zRemoveAll = delegate().removeAll(collection);
        }
        return zRemoveAll;
    }

    public boolean retainAll(Collection<?> collection) {
        boolean zRetainAll;
        synchronized (this.mutex) {
            zRetainAll = delegate().retainAll(collection);
        }
        return zRetainAll;
    }

    @Override // java.util.Collection
    public int size() {
        int size;
        synchronized (this.mutex) {
            size = delegate().size();
        }
        return size;
    }

    public Object[] toArray() {
        Object[] array;
        synchronized (this.mutex) {
            array = delegate().toArray();
        }
        return array;
    }

    private Synchronized$SynchronizedCollection(Collection<E> collection, Object obj) {
        super(collection, obj);
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedObject
    public Collection<E> delegate() {
        return (Collection) super.delegate();
    }

    public <T> T[] toArray(T[] tArr) {
        T[] tArr2;
        synchronized (this.mutex) {
            tArr2 = (T[]) delegate().toArray(tArr);
        }
        return tArr2;
    }
}
