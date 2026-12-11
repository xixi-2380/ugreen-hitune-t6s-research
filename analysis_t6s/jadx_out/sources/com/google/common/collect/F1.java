package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class F1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21662a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterator f21663b;

    public F1(Iterator it) {
        this.f21663b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21663b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.f21663b.next();
        this.f21662a = false;
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractC1187a2.r(!this.f21662a);
        this.f21663b.remove();
    }
}
