package com.google.common.collect;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1310z1 extends C1216g1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Object[] f21992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Object[] f21993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Comparator f21994f;

    public C1310z1(Comparator comparator) {
        super(4);
        comparator.getClass();
        this.f21994f = comparator;
        this.f21992d = new Object[4];
        this.f21993e = new Object[4];
    }

    @Override // com.google.common.collect.C1216g1
    public final ImmutableMap a() {
        return d();
    }

    @Override // com.google.common.collect.C1216g1
    public final ImmutableMap c() {
        throw new UnsupportedOperationException("ImmutableSortedMap.Builder does not yet implement buildKeepingLast()");
    }

    @Override // com.google.common.collect.C1216g1
    public final C1216g1 g(Object obj, Object obj2) {
        int i3 = this.f21856b + 1;
        Object[] objArr = this.f21992d;
        if (i3 > objArr.length) {
            int iC = Z0.c(objArr.length, i3);
            this.f21992d = Arrays.copyOf(this.f21992d, iC);
            this.f21993e = Arrays.copyOf(this.f21993e, iC);
        }
        AbstractC1187a2.n(obj, obj2);
        Object[] objArr2 = this.f21992d;
        int i10 = this.f21856b;
        objArr2[i10] = obj;
        this.f21993e[i10] = obj2;
        this.f21856b = i10 + 1;
        return this;
    }

    @Override // com.google.common.collect.C1216g1
    public final C1216g1 h(Iterable iterable) {
        super.h(iterable);
        return this;
    }

    @Override // com.google.common.collect.C1216g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final ImmutableSortedMap d() {
        int i3 = this.f21856b;
        Comparator comparator = this.f21994f;
        if (i3 == 0) {
            return ImmutableSortedMap.emptyMap(comparator);
        }
        if (i3 == 1) {
            Object obj = this.f21992d[0];
            Objects.requireNonNull(obj);
            Object obj2 = this.f21993e[0];
            Objects.requireNonNull(obj2);
            return ImmutableSortedMap.of(comparator, obj, obj2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f21992d, i3);
        Arrays.sort(objArrCopyOf, comparator);
        Object[] objArr = new Object[this.f21856b];
        for (int i10 = 0; i10 < this.f21856b; i10++) {
            if (i10 > 0) {
                int i11 = i10 - 1;
                if (comparator.compare(objArrCopyOf[i11], objArrCopyOf[i10]) == 0) {
                    throw new IllegalArgumentException("keys required to be distinct but compared as equal: " + objArrCopyOf[i11] + " and " + objArrCopyOf[i10]);
                }
            }
            Object obj3 = this.f21992d[i10];
            Objects.requireNonNull(obj3);
            int iBinarySearch = Arrays.binarySearch(objArrCopyOf, obj3, comparator);
            Object obj4 = this.f21993e[i10];
            Objects.requireNonNull(obj4);
            objArr[iBinarySearch] = obj4;
        }
        return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.asImmutableList(objArrCopyOf), comparator), ImmutableList.asImmutableList(objArr));
    }
}
