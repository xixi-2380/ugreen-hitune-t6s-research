package com.google.common.collect;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class X1 implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21775b;
    public V1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V1 f21776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public V1 f21777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedListMultimap f21778f;

    public X1(LinkedListMultimap linkedListMultimap, Object obj) {
        this.f21778f = linkedListMultimap;
        this.f21774a = obj;
        U1 u3 = (U1) linkedListMultimap.keyToKeyList.get(obj);
        this.c = u3 == null ? null : u3.f21753a;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f21777e = this.f21778f.addNode(this.f21774a, obj, this.c);
        this.f21775b++;
        this.f21776d = null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.c != null;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f21777e != null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        V1 v1 = this.c;
        if (v1 == null) {
            throw new NoSuchElementException();
        }
        this.f21776d = v1;
        this.f21777e = v1;
        this.c = v1.f21762e;
        this.f21775b++;
        return v1.f21760b;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f21775b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        V1 v1 = this.f21777e;
        if (v1 == null) {
            throw new NoSuchElementException();
        }
        this.f21776d = v1;
        this.c = v1;
        this.f21777e = v1.f21763f;
        this.f21775b--;
        return v1.f21760b;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f21775b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        com.google.common.base.y.q("no calls to next() since the last call to remove()", this.f21776d != null);
        V1 v1 = this.f21776d;
        if (v1 != this.c) {
            this.f21777e = v1.f21763f;
            this.f21775b--;
        } else {
            this.c = v1.f21762e;
        }
        this.f21778f.removeNode(v1);
        this.f21776d = null;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        com.google.common.base.y.r(this.f21776d != null);
        this.f21776d.f21760b = obj;
    }

    public X1(LinkedListMultimap linkedListMultimap, Object obj, int i3) {
        this.f21778f = linkedListMultimap;
        U1 u3 = (U1) linkedListMultimap.keyToKeyList.get(obj);
        int i10 = u3 == null ? 0 : u3.c;
        com.google.common.base.y.m(i3, i10);
        if (i3 >= i10 / 2) {
            this.f21777e = u3 == null ? null : u3.f21754b;
            this.f21775b = i10;
            while (true) {
                int i11 = i3 + 1;
                if (i3 >= i10) {
                    break;
                }
                previous();
                i3 = i11;
            }
        } else {
            this.c = u3 == null ? null : u3.f21753a;
            while (true) {
                int i12 = i3 - 1;
                if (i3 <= 0) {
                    break;
                }
                next();
                i3 = i12;
            }
        }
        this.f21774a = obj;
        this.f21776d = null;
    }
}
