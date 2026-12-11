package com.google.common.collect;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.common.collect.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1279t0 extends D {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConcurrentHashMultiset f21961d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1279t0(ConcurrentHashMultiset concurrentHashMultiset) {
        super(concurrentHashMultiset, 0);
        this.f21961d = concurrentHashMultiset;
    }

    @Override // com.google.common.collect.D, com.google.common.collect.K2
    public final InterfaceC1208e3 b() {
        return this.f21961d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        E e10 = (E) this.c;
        int iDistinctElements = e10.distinctElements();
        AbstractC1187a2.o(iDistinctElements, "arraySize");
        ArrayList arrayList = new ArrayList(com.google.common.primitives.h.h(((long) iDistinctElements) + 5 + ((long) (iDistinctElements / 10))));
        AbstractC1187a2.h(arrayList, e10.entryIterator());
        return arrayList.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        E e10 = (E) this.c;
        int iDistinctElements = e10.distinctElements();
        AbstractC1187a2.o(iDistinctElements, "arraySize");
        ArrayList arrayList = new ArrayList(com.google.common.primitives.h.h(((long) iDistinctElements) + 5 + ((long) (iDistinctElements / 10))));
        AbstractC1187a2.h(arrayList, e10.entryIterator());
        return arrayList.toArray(objArr);
    }
}
