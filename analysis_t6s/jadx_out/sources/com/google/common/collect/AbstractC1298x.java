package com.google.common.collect;

import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1298x implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21979b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Serializable f21981e;

    public AbstractC1298x(AbstractMapBasedMultiset abstractMapBasedMultiset) {
        this.f21978a = 0;
        this.f21981e = abstractMapBasedMultiset;
        this.f21979b = abstractMapBasedMultiset.backingMap.c();
        this.c = -1;
        this.f21980d = abstractMapBasedMultiset.backingMap.f21892d;
    }

    public abstract Object a(int i3);

    public abstract Object b(int i3);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f21978a) {
            case 0:
                if (((AbstractMapBasedMultiset) this.f21981e).backingMap.f21892d == this.f21980d) {
                    return this.f21979b >= 0;
                }
                throw new ConcurrentModificationException();
            default:
                return this.c >= 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f21978a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object objB = b(this.f21979b);
                int i3 = this.f21979b;
                this.c = i3;
                this.f21979b = ((AbstractMapBasedMultiset) this.f21981e).backingMap.j(i3);
                return objB;
            default:
                CompactHashMap compactHashMap = (CompactHashMap) this.f21981e;
                if (compactHashMap.metadata != this.f21979b) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i10 = this.c;
                this.f21980d = i10;
                Object objA = a(i10);
                this.c = compactHashMap.getSuccessor(this.c);
                return objA;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f21978a) {
            case 0:
                AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) this.f21981e;
                if (abstractMapBasedMultiset.backingMap.f21892d != this.f21980d) {
                    throw new ConcurrentModificationException();
                }
                AbstractC1187a2.r(this.c != -1);
                abstractMapBasedMultiset.size -= (long) abstractMapBasedMultiset.backingMap.n(this.c);
                this.f21979b = abstractMapBasedMultiset.backingMap.k(this.f21979b, this.c);
                this.c = -1;
                this.f21980d = abstractMapBasedMultiset.backingMap.f21892d;
                return;
            default:
                CompactHashMap compactHashMap = (CompactHashMap) this.f21981e;
                if (compactHashMap.metadata != this.f21979b) {
                    throw new ConcurrentModificationException();
                }
                AbstractC1187a2.r(this.f21980d >= 0);
                this.f21979b += 32;
                compactHashMap.remove(compactHashMap.key(this.f21980d));
                this.c = compactHashMap.adjustAfterRemove(this.c, this.f21980d);
                this.f21980d = -1;
                return;
        }
    }

    public AbstractC1298x(CompactHashMap compactHashMap) {
        this.f21978a = 1;
        this.f21981e = compactHashMap;
        this.f21979b = compactHashMap.metadata;
        this.c = compactHashMap.firstEntryIndex();
        this.f21980d = -1;
    }
}
