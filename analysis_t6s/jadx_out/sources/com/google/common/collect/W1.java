package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class W1 implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V1 f21767b;
    public V1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V1 f21768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedListMultimap f21770f;

    public W1(LinkedListMultimap linkedListMultimap, int i3) {
        this.f21770f = linkedListMultimap;
        this.f21769e = linkedListMultimap.modCount;
        int size = linkedListMultimap.size();
        com.google.common.base.y.m(i3, size);
        if (i3 >= size / 2) {
            this.f21768d = linkedListMultimap.tail;
            this.f21766a = size;
            while (true) {
                int i10 = i3 + 1;
                if (i3 >= size) {
                    break;
                }
                a();
                V1 v1 = this.f21768d;
                if (v1 == null) {
                    throw new NoSuchElementException();
                }
                this.c = v1;
                this.f21767b = v1;
                this.f21768d = v1.f21761d;
                this.f21766a--;
                i3 = i10;
            }
        } else {
            this.f21767b = linkedListMultimap.head;
            while (true) {
                int i11 = i3 - 1;
                if (i3 > 0) {
                    a();
                    V1 v3 = this.f21767b;
                    if (v3 == null) {
                        throw new NoSuchElementException();
                    }
                    this.c = v3;
                    this.f21768d = v3;
                    this.f21767b = v3.c;
                    this.f21766a++;
                    i3 = i11;
                }
            }
        }
        this.c = null;
    }

    public final void a() {
        if (this.f21770f.modCount != this.f21769e) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.f21767b != null;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return this.f21768d != null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        V1 v1 = this.f21767b;
        if (v1 == null) {
            throw new NoSuchElementException();
        }
        this.c = v1;
        this.f21768d = v1;
        this.f21767b = v1.c;
        this.f21766a++;
        return v1;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f21766a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        V1 v1 = this.f21768d;
        if (v1 == null) {
            throw new NoSuchElementException();
        }
        this.c = v1;
        this.f21767b = v1;
        this.f21768d = v1.f21761d;
        this.f21766a--;
        return v1;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f21766a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        com.google.common.base.y.q("no calls to next() since the last call to remove()", this.c != null);
        V1 v1 = this.c;
        if (v1 != this.f21767b) {
            this.f21768d = v1.f21761d;
            this.f21766a--;
        } else {
            this.f21767b = v1.c;
        }
        LinkedListMultimap linkedListMultimap = this.f21770f;
        linkedListMultimap.removeNode(v1);
        this.c = null;
        this.f21769e = linkedListMultimap.modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
