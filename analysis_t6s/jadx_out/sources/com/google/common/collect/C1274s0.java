package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.common.collect.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1274s0 extends K0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1203d3 f21955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1269r0 f21956b;
    public final /* synthetic */ ConcurrentHashMultiset c;

    public C1274s0(ConcurrentHashMultiset concurrentHashMultiset, C1269r0 c1269r0) {
        this.f21956b = c1269r0;
        this.c = concurrentHashMultiset;
    }

    @Override // com.google.common.collect.K0
    public final Object delegate() {
        return this.f21956b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21956b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        InterfaceC1203d3 interfaceC1203d3 = (InterfaceC1203d3) this.f21956b.next();
        this.f21955a = interfaceC1203d3;
        return interfaceC1203d3;
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.common.base.y.q("no calls to next() since the last call to remove()", this.f21955a != null);
        this.c.setCount(this.f21955a.getElement(), 0);
        this.f21955a = null;
    }
}
