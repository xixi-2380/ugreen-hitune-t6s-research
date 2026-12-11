package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class T0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21744b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ U0 f21746e;

    public T0(U0 u3) {
        this.f21746e = u3;
        HashBiMap hashBiMap = u3.f21752a;
        this.f21743a = hashBiMap.firstInInsertionOrder;
        this.f21744b = -1;
        this.c = hashBiMap.modCount;
        this.f21745d = hashBiMap.size;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f21746e.f21752a.modCount == this.c) {
            return this.f21743a != -2 && this.f21745d > 0;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f21743a;
        U0 u3 = this.f21746e;
        Object objA = u3.a(i3);
        this.f21744b = this.f21743a;
        this.f21743a = u3.f21752a.nextInInsertionOrder[this.f21743a];
        this.f21745d--;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        U0 u3 = this.f21746e;
        HashBiMap hashBiMap = u3.f21752a;
        if (u3.f21752a.modCount != this.c) {
            throw new ConcurrentModificationException();
        }
        AbstractC1187a2.r(this.f21744b != -1);
        hashBiMap.removeEntry(this.f21744b);
        if (this.f21743a == hashBiMap.size) {
            this.f21743a = this.f21744b;
        }
        this.f21744b = -1;
        this.c = hashBiMap.modCount;
    }
}
