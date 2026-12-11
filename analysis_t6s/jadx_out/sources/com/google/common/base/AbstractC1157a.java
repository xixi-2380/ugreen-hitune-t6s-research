package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.base.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1157a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractIterator$State f21510a = AbstractIterator$State.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f21511b;

    public abstract Object a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractIterator$State abstractIterator$State = this.f21510a;
        AbstractIterator$State abstractIterator$State2 = AbstractIterator$State.FAILED;
        y.r(abstractIterator$State != abstractIterator$State2);
        int iOrdinal = this.f21510a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            this.f21510a = abstractIterator$State2;
            this.f21511b = a();
            if (this.f21510a != AbstractIterator$State.DONE) {
                this.f21510a = AbstractIterator$State.READY;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f21510a = AbstractIterator$State.NOT_READY;
        Object obj = this.f21511b;
        this.f21511b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
