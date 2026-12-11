package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1209f extends n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractIterator$State f21834a = AbstractIterator$State.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f21835b;

    public abstract Object a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractIterator$State abstractIterator$State = this.f21834a;
        AbstractIterator$State abstractIterator$State2 = AbstractIterator$State.FAILED;
        com.google.common.base.y.r(abstractIterator$State != abstractIterator$State2);
        int iOrdinal = this.f21834a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            this.f21834a = abstractIterator$State2;
            this.f21835b = a();
            if (this.f21834a != AbstractIterator$State.DONE) {
                this.f21834a = AbstractIterator$State.READY;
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
        this.f21834a = AbstractIterator$State.NOT_READY;
        Object obj = this.f21835b;
        this.f21835b = null;
        return obj;
    }
}
