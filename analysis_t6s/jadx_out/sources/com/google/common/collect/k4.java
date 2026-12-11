package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k4 extends G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NavigableMap f21907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l4 f21908b;
    public final Range c;

    public k4(NavigableMap navigableMap, Range range) {
        this.f21907a = navigableMap;
        this.f21908b = new l4(navigableMap);
        this.c = range;
    }

    @Override // com.google.common.collect.L2
    public final Iterator a() {
        Collection collectionValues;
        Cut cutBelowAll;
        Range range = this.c;
        boolean zHasLowerBound = range.hasLowerBound();
        l4 l4Var = this.f21908b;
        if (zHasLowerBound) {
            collectionValues = l4Var.tailMap((Cut) range.lowerEndpoint(), range.lowerBoundType() == BoundType.CLOSED).values();
        } else {
            collectionValues = l4Var.values();
        }
        L1 l1Q = AbstractC1187a2.Q(collectionValues.iterator());
        if (range.contains(Cut.belowAll()) && (!l1Q.hasNext() || ((Range) l1Q.a()).lowerBound != Cut.belowAll())) {
            cutBelowAll = Cut.belowAll();
        } else {
            if (!l1Q.hasNext()) {
                return J1.f21684d;
            }
            cutBelowAll = ((Range) l1Q.next()).upperBound;
        }
        return new j4(this, cutBelowAll, l1Q, 0);
    }

    @Override // com.google.common.collect.G
    public final Iterator b() {
        Object obj;
        Range range = this.c;
        L1 l1Q = AbstractC1187a2.Q(this.f21908b.headMap(range.hasUpperBound() ? (Cut) range.upperEndpoint() : Cut.aboveAll(), range.hasUpperBound() && range.upperBoundType() == BoundType.CLOSED).descendingMap().values().iterator());
        boolean zHasNext = l1Q.hasNext();
        NavigableMap navigableMap = this.f21907a;
        if (zHasNext) {
            obj = ((Range) l1Q.a()).upperBound == Cut.aboveAll() ? ((Range) l1Q.next()).lowerBound : (Cut) navigableMap.higherKey(((Range) l1Q.a()).upperBound);
        } else {
            if (!range.contains(Cut.belowAll()) || navigableMap.containsKey(Cut.belowAll())) {
                return J1.f21684d;
            }
            obj = (Cut) navigableMap.higherKey(Cut.belowAll());
        }
        return new j4(this, (Cut) com.google.common.base.y.w(obj, Cut.aboveAll()), l1Q, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Range get(Object obj) {
        if (!(obj instanceof Cut)) {
            return null;
        }
        try {
            Cut cut = (Cut) obj;
            Map.Entry entryFirstEntry = d(Range.downTo(cut, BoundType.forBoolean(true))).firstEntry();
            if (entryFirstEntry == null || !((Cut) entryFirstEntry.getKey()).equals(cut)) {
                return null;
            }
            return (Range) entryFirstEntry.getValue();
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return AbstractC1253n3.natural();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    public final NavigableMap d(Range range) {
        Range range2 = this.c;
        if (!range2.isConnected(range)) {
            return ImmutableSortedMap.of();
        }
        return new k4(this.f21907a, range.intersection(range2));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z10) {
        return d(Range.upTo((Cut) obj, BoundType.forBoolean(z10)));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return AbstractC1187a2.c0(a());
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z10, Object obj2, boolean z11) {
        return d(Range.range((Cut) obj, BoundType.forBoolean(z10), (Cut) obj2, BoundType.forBoolean(z11)));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z10) {
        return d(Range.downTo((Cut) obj, BoundType.forBoolean(z10)));
    }
}
