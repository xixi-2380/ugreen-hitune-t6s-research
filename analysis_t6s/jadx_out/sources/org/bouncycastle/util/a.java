package org.bouncycastle.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f36688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36689b = 0;

    public a(Object[] objArr) {
        this.f36688a = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f36689b < this.f36688a.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i3 = this.f36689b;
        Object[] objArr = this.f36688a;
        if (i3 != objArr.length) {
            this.f36689b = i3 + 1;
            return objArr[i3];
        }
        throw new NoSuchElementException("Out of elements: " + this.f36689b);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove element from an Array.");
    }
}
