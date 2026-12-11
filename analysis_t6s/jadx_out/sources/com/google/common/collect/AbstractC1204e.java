package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1204e extends o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21828b;

    public AbstractC1204e(int i3, int i10) {
        com.google.common.base.y.m(i10, i3);
        this.f21827a = i3;
        this.f21828b = i10;
    }

    public abstract Object a(int i3);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f21828b < this.f21827a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f21828b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f21828b;
        this.f21828b = i3 + 1;
        return a(i3);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f21828b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f21828b - 1;
        this.f21828b = i3;
        return a(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f21828b - 1;
    }
}
