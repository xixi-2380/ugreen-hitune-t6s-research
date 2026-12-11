package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1250n0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21927b;
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CompactHashSet f21928d;

    public C1250n0(CompactHashSet compactHashSet) {
        this.f21928d = compactHashSet;
        this.f21926a = compactHashSet.metadata;
        this.f21927b = compactHashSet.firstEntryIndex();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21927b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        CompactHashSet compactHashSet = this.f21928d;
        if (compactHashSet.metadata != this.f21926a) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f21927b;
        this.c = i3;
        Object objElement = compactHashSet.element(i3);
        this.f21927b = compactHashSet.getSuccessor(this.f21927b);
        return objElement;
    }

    @Override // java.util.Iterator
    public final void remove() {
        CompactHashSet compactHashSet = this.f21928d;
        if (compactHashSet.metadata != this.f21926a) {
            throw new ConcurrentModificationException();
        }
        AbstractC1187a2.r(this.c >= 0);
        this.f21926a += 32;
        compactHashSet.remove(compactHashSet.element(this.c));
        this.f21927b = compactHashSet.adjustAfterRemove(this.f21927b, this.c);
        this.c = -1;
    }
}
