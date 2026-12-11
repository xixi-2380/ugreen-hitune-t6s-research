package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C extends K2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f21649b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(E e10) {
        super(1);
        this.f21649b = e10;
    }

    @Override // com.google.common.collect.K2
    public final InterfaceC1208e3 b() {
        return this.f21649b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.f21649b.elementIterator();
    }
}
