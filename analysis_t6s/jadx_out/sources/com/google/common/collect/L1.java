package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class L1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f21696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21697b;
    public Object c;

    public L1(Iterator it) {
        it.getClass();
        this.f21696a = it;
    }

    public final Object a() {
        if (!this.f21697b) {
            this.c = this.f21696a.next();
            this.f21697b = true;
        }
        return this.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21697b || this.f21696a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f21697b) {
            return this.f21696a.next();
        }
        Object obj = this.c;
        this.f21697b = false;
        this.c = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.common.base.y.q("Can't remove after you've peeked at next", !this.f21697b);
        this.f21696a.remove();
    }
}
