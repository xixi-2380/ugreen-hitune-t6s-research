package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class J extends J0 implements C3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient AbstractC1253n3 f21681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient D3 f21682b;
    public transient D c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K f21683d;

    public J(K k) {
        this.f21683d = k;
    }

    @Override // com.google.common.collect.C3, com.google.common.collect.A3
    public final Comparator comparator() {
        AbstractC1253n3 abstractC1253n3 = this.f21681a;
        if (abstractC1253n3 != null) {
            return abstractC1253n3;
        }
        AbstractC1253n3 abstractC1253n3Reverse = AbstractC1253n3.from(this.f21683d.comparator()).reverse();
        this.f21681a = abstractC1253n3Reverse;
        return abstractC1253n3Reverse;
    }

    @Override // com.google.common.collect.J0, com.google.common.collect.E0, com.google.common.collect.K0
    public final InterfaceC1208e3 delegate() {
        return this.f21683d;
    }

    @Override // com.google.common.collect.C3
    public final C3 descendingMultiset() {
        return this.f21683d;
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public final Set entrySet() {
        D d10 = this.c;
        if (d10 != null) {
            return d10;
        }
        D d11 = new D(this, 1);
        this.c = d11;
        return d11;
    }

    @Override // com.google.common.collect.C3
    public final InterfaceC1203d3 firstEntry() {
        return this.f21683d.lastEntry();
    }

    @Override // com.google.common.collect.C3
    public final C3 headMultiset(Object obj, BoundType boundType) {
        return this.f21683d.tailMultiset(obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.E0, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f21683d.descendingIterator();
    }

    @Override // com.google.common.collect.C3
    public final InterfaceC1203d3 lastEntry() {
        return this.f21683d.firstEntry();
    }

    @Override // com.google.common.collect.C3
    public final InterfaceC1203d3 pollFirstEntry() {
        return this.f21683d.pollLastEntry();
    }

    @Override // com.google.common.collect.C3
    public final InterfaceC1203d3 pollLastEntry() {
        return this.f21683d.pollFirstEntry();
    }

    @Override // com.google.common.collect.C3
    public final C3 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return this.f21683d.subMultiset(obj2, boundType2, obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.C3
    public final C3 tailMultiset(Object obj, BoundType boundType) {
        return this.f21683d.headMultiset(obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public final Object[] toArray() {
        return standardToArray();
    }

    @Override // com.google.common.collect.K0
    public final String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.K0
    public final Object delegate() {
        return this.f21683d;
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public final NavigableSet elementSet() {
        D3 d10 = this.f21682b;
        if (d10 != null) {
            return d10;
        }
        D3 d11 = new D3(this);
        this.f21682b = d11;
        return d11;
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return standardToArray(objArr);
    }

    @Override // com.google.common.collect.E0, com.google.common.collect.K0
    public final Collection delegate() {
        return this.f21683d;
    }
}
