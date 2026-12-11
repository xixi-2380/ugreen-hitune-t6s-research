package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class T1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f21747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V1 f21748b;
    public V1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedListMultimap f21750e;

    public T1(LinkedListMultimap linkedListMultimap) {
        this.f21750e = linkedListMultimap;
        this.f21747a = new HashSet(AbstractC1187a2.l(linkedListMultimap.keySet().size()));
        this.f21748b = linkedListMultimap.head;
        this.f21749d = linkedListMultimap.modCount;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f21750e.modCount == this.f21749d) {
            return this.f21748b != null;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final Object next() {
        V1 v1;
        if (this.f21750e.modCount != this.f21749d) {
            throw new ConcurrentModificationException();
        }
        V1 v3 = this.f21748b;
        if (v3 == null) {
            throw new NoSuchElementException();
        }
        this.c = v3;
        Object obj = v3.f21759a;
        HashSet hashSet = this.f21747a;
        hashSet.add(obj);
        do {
            v1 = this.f21748b.c;
            this.f21748b = v1;
            if (v1 == null) {
                break;
            }
        } while (!hashSet.add(v1.f21759a));
        return this.c.f21759a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        LinkedListMultimap linkedListMultimap = this.f21750e;
        if (linkedListMultimap.modCount != this.f21749d) {
            throw new ConcurrentModificationException();
        }
        com.google.common.base.y.q("no calls to next() since the last call to remove()", this.c != null);
        linkedListMultimap.removeAllNodes(this.c.f21759a);
        this.c = null;
        this.f21749d = linkedListMultimap.modCount;
    }
}
