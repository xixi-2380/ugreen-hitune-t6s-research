package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class J3 extends AbstractC1209f {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f21686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Iterator f21687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f21688f;

    public J3(C1231j1 c1231j1, Comparator comparator) {
        this.c = 1;
        this.f21687e = c1231j1;
        this.f21688f = comparator;
    }

    @Override // com.google.common.collect.AbstractC1209f
    public final Object a() {
        switch (this.c) {
            case 0:
                Map map = (Map) this.f21686d;
                while (true) {
                    if (((Iterator) this.f21688f).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((Iterator) this.f21688f).next();
                        if (!map.containsKey(entry.getKey())) {
                            map.put(entry.getKey(), entry.getValue());
                            return entry.getKey();
                        }
                    } else {
                        Iterator it = this.f21687e;
                        if (!it.hasNext()) {
                            this.f21834a = AbstractIterator$State.DONE;
                            return null;
                        }
                        this.f21688f = ((Map) it.next()).entrySet().iterator();
                    }
                }
                break;
            case 1:
                C1231j1 c1231j1 = (C1231j1) this.f21687e;
                while (c1231j1.hasNext()) {
                    Object next = c1231j1.next();
                    Object obj = this.f21686d;
                    if (obj == null || ((Comparator) this.f21688f).compare(next, obj) != 0) {
                        this.f21686d = next;
                        return next;
                    }
                }
                this.f21686d = null;
                this.f21834a = AbstractIterator$State.DONE;
                return null;
            default:
                Iterator it2 = this.f21687e;
                if (!it2.hasNext()) {
                    this.f21834a = AbstractIterator$State.DONE;
                    return null;
                }
                Range range = (Range) it2.next();
                if (((Cut) this.f21686d).isLessThan(range.lowerBound)) {
                    this.f21834a = AbstractIterator$State.DONE;
                    return null;
                }
                Range rangeIntersection = range.intersection(((m4) this.f21688f).f21924b);
                return new ImmutableEntry(rangeIntersection.lowerBound, rangeIntersection);
        }
    }

    public J3(StandardTable standardTable) {
        this.c = 0;
        this.f21686d = (Map) standardTable.factory.get();
        this.f21687e = standardTable.backingMap.values().iterator();
        this.f21688f = J1.f21684d;
    }

    public J3(m4 m4Var, Iterator it, Cut cut) {
        this.c = 2;
        this.f21687e = it;
        this.f21686d = cut;
        this.f21688f = m4Var;
    }
}
