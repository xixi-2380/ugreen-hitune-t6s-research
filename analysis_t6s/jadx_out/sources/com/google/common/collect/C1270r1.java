package com.google.common.collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1270r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21951a = new ArrayList();

    public final ImmutableRangeMap a() {
        AbstractC1253n3 abstractC1253n3OnKeys = Range.rangeLexOrdering().onKeys();
        ArrayList arrayList = this.f21951a;
        Collections.sort(arrayList, abstractC1253n3OnKeys);
        int size = arrayList.size();
        AbstractC1187a2.o(size, "initialCapacity");
        Object[] objArrCopyOf = new Object[size];
        int size2 = arrayList.size();
        AbstractC1187a2.o(size2, "initialCapacity");
        Object[] objArrCopyOf2 = new Object[size2];
        int i3 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i3 < arrayList.size()) {
            Range range = (Range) ((Map.Entry) arrayList.get(i3)).getKey();
            if (i3 > 0) {
                Range range2 = (Range) ((Map.Entry) arrayList.get(i3 - 1)).getKey();
                if (range.isConnected(range2) && !range.intersection(range2).isEmpty()) {
                    throw new IllegalArgumentException("Overlapping ranges: range " + range2 + " overlaps with entry " + range);
                }
            }
            range.getClass();
            int i12 = i10 + 1;
            int iC = Z0.c(objArrCopyOf.length, i12);
            if (iC > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
            }
            objArrCopyOf[i10] = range;
            Object value = ((Map.Entry) arrayList.get(i3)).getValue();
            value.getClass();
            int i13 = i11 + 1;
            int iC2 = Z0.c(objArrCopyOf2.length, i13);
            if (iC2 > objArrCopyOf2.length) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iC2);
            }
            objArrCopyOf2[i11] = value;
            i3++;
            i11 = i13;
            i10 = i12;
        }
        return new ImmutableRangeMap(ImmutableList.asImmutableList(objArrCopyOf, i10), ImmutableList.asImmutableList(objArrCopyOf2, i11));
    }

    public final void b(Range range, Object obj) {
        range.getClass();
        obj.getClass();
        com.google.common.base.y.i(!range.isEmpty(), "Range must not be empty, but was %s", range);
        this.f21951a.add(new ImmutableEntry(range, obj));
    }
}
