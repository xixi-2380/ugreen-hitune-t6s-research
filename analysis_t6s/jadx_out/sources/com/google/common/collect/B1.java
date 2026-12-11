package com.google.common.collect;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class B1 extends C1266q1 {
    public final Comparator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f21644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f21645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21647g;

    public B1(Comparator comparator) {
        this.f21948b = false;
        this.f21947a = null;
        comparator.getClass();
        this.c = comparator;
        this.f21644d = new Object[4];
        this.f21645e = new int[4];
    }

    @Override // com.google.common.collect.C1266q1, com.google.common.collect.Z0
    public final Z0 a(Object obj) {
        h(1, obj);
        return this;
    }

    @Override // com.google.common.collect.C1266q1
    /* JADX INFO: renamed from: d */
    public final C1266q1 a(Object obj) {
        h(1, obj);
        return this;
    }

    @Override // com.google.common.collect.C1266q1
    public final C1266q1 e(Object[] objArr) {
        for (Object obj : objArr) {
            h(1, obj);
        }
        return this;
    }

    @Override // com.google.common.collect.C1266q1
    public final /* bridge */ /* synthetic */ C1266q1 f(int i3, Object obj) {
        h(i3, obj);
        return this;
    }

    public final void h(int i3, Object obj) {
        obj.getClass();
        AbstractC1187a2.o(i3, "occurrences");
        if (i3 == 0) {
            return;
        }
        int i10 = this.f21646f;
        Object[] objArr = this.f21644d;
        if (i10 == objArr.length) {
            j(true);
        } else if (this.f21647g) {
            this.f21644d = Arrays.copyOf(objArr, objArr.length);
        }
        this.f21647g = false;
        Object[] objArr2 = this.f21644d;
        int i11 = this.f21646f;
        objArr2[i11] = obj;
        this.f21645e[i11] = i3;
        this.f21646f = i11 + 1;
    }

    @Override // com.google.common.collect.C1266q1
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final ImmutableSortedMultiset b() {
        int i3;
        j(false);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i3 = this.f21646f;
            if (i10 >= i3) {
                break;
            }
            int[] iArr = this.f21645e;
            int i12 = iArr[i10];
            if (i12 > 0) {
                Object[] objArr = this.f21644d;
                objArr[i11] = objArr[i10];
                iArr[i11] = i12;
                i11++;
            }
            i10++;
        }
        Arrays.fill(this.f21644d, i11, i3, (Object) null);
        Arrays.fill(this.f21645e, i11, this.f21646f, 0);
        this.f21646f = i11;
        Comparator comparator = this.c;
        if (i11 == 0) {
            return ImmutableSortedMultiset.emptyMultiset(comparator);
        }
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) ImmutableSortedSet.construct(comparator, i11, this.f21644d);
        long[] jArr = new long[this.f21646f + 1];
        int i13 = 0;
        while (i13 < this.f21646f) {
            int i14 = i13 + 1;
            jArr[i14] = jArr[i13] + ((long) this.f21645e[i13]);
            i13 = i14;
        }
        this.f21647g = true;
        return new RegularImmutableSortedMultiset(regularImmutableSortedSet, jArr, 0, this.f21646f);
    }

    public final void j(boolean z10) {
        int i3 = this.f21646f;
        if (i3 == 0) {
            return;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f21644d, i3);
        Comparator comparator = this.c;
        Arrays.sort(objArrCopyOf, comparator);
        int i10 = 1;
        for (int i11 = 1; i11 < objArrCopyOf.length; i11++) {
            if (comparator.compare(objArrCopyOf[i10 - 1], objArrCopyOf[i11]) < 0) {
                objArrCopyOf[i10] = objArrCopyOf[i11];
                i10++;
            }
        }
        Arrays.fill(objArrCopyOf, i10, this.f21646f, (Object) null);
        if (z10) {
            int i12 = i10 * 4;
            int i13 = this.f21646f;
            if (i12 > i13 * 3) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, com.google.common.primitives.h.h(((long) i13) + ((long) ((i13 / 2) + 1))));
            }
        }
        int[] iArr = new int[objArrCopyOf.length];
        for (int i14 = 0; i14 < this.f21646f; i14++) {
            int iBinarySearch = Arrays.binarySearch(objArrCopyOf, 0, i10, this.f21644d[i14], comparator);
            int i15 = this.f21645e[i14];
            if (i15 >= 0) {
                iArr[iBinarySearch] = iArr[iBinarySearch] + i15;
            } else {
                iArr[iBinarySearch] = ~i15;
            }
        }
        this.f21644d = objArrCopyOf;
        this.f21645e = iArr;
        this.f21646f = i10;
    }
}
