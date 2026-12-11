package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: com.google.common.collect.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1231j1 extends n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21888a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f21889b;

    public C1231j1(ImmutableMapValues immutableMapValues) {
        this.f21889b = immutableMapValues.map.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f21888a) {
            case 0:
                return ((n4) this.f21889b).hasNext();
            default:
                return !((PriorityQueue) this.f21889b).isEmpty();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f21888a) {
            case 0:
                return ((Map.Entry) ((n4) this.f21889b).next()).getValue();
            default:
                PriorityQueue priorityQueue = (PriorityQueue) this.f21889b;
                L1 l3 = (L1) priorityQueue.remove();
                Object next = l3.next();
                if (l3.hasNext()) {
                    priorityQueue.add(l3);
                }
                return next;
        }
    }

    public C1231j1(E1 e10, Comparator comparator) {
        this.f21889b = new PriorityQueue(2, new C1305y1(comparator, 1));
        Iterator it = e10.iterator();
        while (true) {
            a4 a4Var = (a4) it;
            if (!a4Var.f21796a.hasNext()) {
                return;
            }
            Iterator it2 = (Iterator) a4Var.next();
            if (it2.hasNext()) {
                ((PriorityQueue) this.f21889b).add(AbstractC1187a2.Q(it2));
            }
        }
    }
}
