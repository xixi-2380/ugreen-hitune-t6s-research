package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Q2 extends E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Collection f21729a;

    public Q2(Collection collection) {
        this.f21729a = collection;
    }

    @Override // com.google.common.collect.K0
    public final Object delegate() {
        return this.f21729a;
    }

    @Override // com.google.common.collect.E0, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new H1(this.f21729a.iterator(), 1);
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public final Object[] toArray() {
        return standardToArray();
    }

    @Override // com.google.common.collect.E0, com.google.common.collect.K0
    public final Collection delegate() {
        return this.f21729a;
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return standardToArray(objArr);
    }
}
