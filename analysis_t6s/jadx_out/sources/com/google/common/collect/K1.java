package com.google.common.collect;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class K1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f21689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f21690b;
    public Iterator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayDeque f21691d;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        while (true) {
            Iterator it2 = this.f21690b;
            it2.getClass();
            if (it2.hasNext()) {
                return true;
            }
            while (true) {
                Iterator it3 = this.c;
                if (it3 != null && it3.hasNext()) {
                    it = this.c;
                    break;
                }
                ArrayDeque arrayDeque = this.f21691d;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    it = null;
                    break;
                }
                this.c = (Iterator) this.f21691d.removeFirst();
            }
            this.c = it;
            if (it == null) {
                return false;
            }
            Iterator it4 = (Iterator) it.next();
            this.f21690b = it4;
            if (it4 instanceof K1) {
                K1 k2 = (K1) it4;
                this.f21690b = k2.f21690b;
                if (this.f21691d == null) {
                    this.f21691d = new ArrayDeque();
                }
                this.f21691d.addFirst(this.c);
                if (k2.f21691d != null) {
                    while (!k2.f21691d.isEmpty()) {
                        this.f21691d.addFirst((Iterator) k2.f21691d.removeLast());
                    }
                }
                this.c = k2.c;
            }
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Iterator it = this.f21690b;
        this.f21689a = it;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        Iterator it = this.f21689a;
        if (it == null) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        it.remove();
        this.f21689a = null;
    }
}
