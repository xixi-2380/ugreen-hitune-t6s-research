package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f21796a;

    public a4(Iterator it) {
        it.getClass();
        this.f21796a = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21796a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f21796a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f21796a.remove();
    }
}
