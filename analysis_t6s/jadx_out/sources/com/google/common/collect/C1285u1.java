package com.google.common.collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.google.common.collect.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1285u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21967a = new ArrayList();

    public final ImmutableRangeSet a() {
        ArrayList arrayList = this.f21967a;
        int size = arrayList.size();
        AbstractC1187a2.o(size, "initialCapacity");
        Object[] objArrCopyOf = new Object[size];
        Collections.sort(arrayList, Range.rangeLexOrdering());
        L1 l1Q = AbstractC1187a2.Q(arrayList.iterator());
        int i3 = 0;
        while (l1Q.hasNext()) {
            Range rangeSpan = (Range) l1Q.next();
            while (l1Q.hasNext()) {
                Range range = (Range) l1Q.a();
                if (!rangeSpan.isConnected(range)) {
                    break;
                }
                com.google.common.base.y.j(rangeSpan.intersection(range).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", rangeSpan, range);
                rangeSpan = rangeSpan.span((Range) l1Q.next());
            }
            rangeSpan.getClass();
            int i10 = i3 + 1;
            int iC = Z0.c(objArrCopyOf.length, i10);
            if (iC > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
            }
            objArrCopyOf[i3] = rangeSpan;
            i3 = i10;
        }
        ImmutableList immutableListAsImmutableList = ImmutableList.asImmutableList(objArrCopyOf, i3);
        if (immutableListAsImmutableList.isEmpty()) {
            return ImmutableRangeSet.of();
        }
        return (immutableListAsImmutableList.size() == 1 && ((Range) AbstractC1187a2.E(immutableListAsImmutableList)).equals(Range.all())) ? ImmutableRangeSet.all() : new ImmutableRangeSet(immutableListAsImmutableList);
    }
}
