package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class O1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Q1 f21710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedHashMultimap.ValueEntry f21711b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P1 f21712d;

    public O1(P1 p3) {
        this.f21712d = p3;
        this.f21710a = p3.f21722e;
        this.c = p3.f21721d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        P1 p3 = this.f21712d;
        if (p3.f21721d == this.c) {
            return this.f21710a != p3;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        LinkedHashMultimap.ValueEntry valueEntry = (LinkedHashMultimap.ValueEntry) this.f21710a;
        V value = valueEntry.getValue();
        this.f21711b = valueEntry;
        this.f21710a = valueEntry.getSuccessorInValueSet();
        return value;
    }

    @Override // java.util.Iterator
    public final void remove() {
        P1 p3 = this.f21712d;
        if (p3.f21721d != this.c) {
            throw new ConcurrentModificationException();
        }
        com.google.common.base.y.q("no calls to next() since the last call to remove()", this.f21711b != null);
        p3.remove(this.f21711b.getValue());
        this.c = p3.f21721d;
        this.f21711b = null;
    }
}
