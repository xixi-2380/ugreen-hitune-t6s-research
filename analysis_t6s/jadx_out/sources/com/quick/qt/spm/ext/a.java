package com.quick.qt.spm.ext;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class a<E> implements Queue<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<E> f25083b = new LinkedList();

    public a(int i3) {
        this.f25082a = i3;
    }

    public Queue<E> a() {
        return this.f25083b;
    }

    @Override // java.util.Queue, java.util.Collection
    public boolean add(E e10) {
        return this.f25083b.add(e10);
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        return this.f25083b.addAll(collection);
    }

    public int b() {
        return this.f25082a;
    }

    @Override // java.util.Collection
    public void clear() {
        this.f25083b.clear();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.f25083b.contains(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.f25083b.containsAll(collection);
    }

    @Override // java.util.Queue
    public E element() {
        return this.f25083b.element();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f25083b.size() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this.f25083b.iterator();
    }

    @Override // java.util.Queue
    public boolean offer(E e10) {
        if (this.f25083b.size() >= this.f25082a) {
            this.f25083b.poll();
        }
        return this.f25083b.offer(e10);
    }

    @Override // java.util.Queue
    public E peek() {
        return this.f25083b.peek();
    }

    @Override // java.util.Queue
    public E poll() {
        return this.f25083b.poll();
    }

    @Override // java.util.Queue
    public E remove() {
        return this.f25083b.remove();
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return this.f25083b.removeAll(collection);
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return this.f25083b.retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return this.f25083b.size();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return this.f25083b.toArray();
    }

    public E a(int i3) {
        int size = this.f25083b.size();
        if (i3 < 0 || i3 >= size) {
            return null;
        }
        Object[] objArr = new Object[size];
        this.f25083b.toArray(objArr);
        return (E) objArr[i3];
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        return this.f25083b.remove(obj);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.f25083b.toArray(tArr);
    }

    public boolean a(int i3, E e10) {
        int size = this.f25083b.size();
        if (i3 < 0 || i3 >= size) {
            return false;
        }
        Object[] objArr = new Object[size];
        this.f25083b.toArray(objArr);
        objArr[i3] = e10;
        this.f25083b.clear();
        for (int i10 = 0; i10 < size; i10++) {
            this.f25083b.offer((E) objArr[i10]);
        }
        return true;
    }
}
