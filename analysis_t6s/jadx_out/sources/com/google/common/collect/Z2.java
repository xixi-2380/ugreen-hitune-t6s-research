package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Z2 extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f21789a;

    public Z2(B b10) {
        this.f21789a = b10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f21789a.clear();
    }

    @Override // com.google.common.collect.E, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f21789a.containsKey(obj);
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public final int count(Object obj) {
        Collection collection = (Collection) AbstractC1187a2.a0(obj, this.f21789a.asMap());
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    @Override // com.google.common.collect.E
    public final int distinctElements() {
        return this.f21789a.asMap().size();
    }

    @Override // com.google.common.collect.E
    public final Iterator elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public final Set elementSet() {
        return this.f21789a.keySet();
    }

    @Override // com.google.common.collect.E
    public final Iterator entryIterator() {
        return new L(this.f21789a.asMap().entrySet().iterator(), 2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new H2(this.f21789a.entries().iterator());
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public final int remove(Object obj, int i3) {
        AbstractC1187a2.o(i3, "occurrences");
        if (i3 == 0) {
            return count(obj);
        }
        Collection collection = (Collection) AbstractC1187a2.a0(obj, this.f21789a.asMap());
        if (collection == null) {
            return 0;
        }
        int size = collection.size();
        if (i3 >= size) {
            collection.clear();
            return size;
        }
        Iterator it = collection.iterator();
        for (int i10 = 0; i10 < i3; i10++) {
            it.next();
            it.remove();
        }
        return size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f21789a.size();
    }
}
