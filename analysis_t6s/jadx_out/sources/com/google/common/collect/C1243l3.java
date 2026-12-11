package com.google.common.collect;

import java.util.AbstractMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.google.common.collect.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1243l3 extends AbstractC1253n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f21914a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractMap f21915b;

    public C1243l3() {
        C1192b2 c1192b2 = new C1192b2();
        c1192b2.d(MapMakerInternalMap.Strength.WEAK);
        this.f21915b = (AbstractMap) c1192b2.c();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.AbstractMap, java.util.Map, java.util.concurrent.ConcurrentMap] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        int iIdentityHashCode = System.identityHashCode(obj);
        int iIdentityHashCode2 = System.identityHashCode(obj2);
        if (iIdentityHashCode != iIdentityHashCode2) {
            return iIdentityHashCode < iIdentityHashCode2 ? -1 : 1;
        }
        ?? r3 = this.f21915b;
        Integer numValueOf = (Integer) r3.get(obj);
        AtomicInteger atomicInteger = this.f21914a;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(atomicInteger.getAndIncrement());
            Integer num = (Integer) r3.putIfAbsent(obj, numValueOf);
            if (num != null) {
                numValueOf = num;
            }
        }
        Integer numValueOf2 = (Integer) r3.get(obj2);
        if (numValueOf2 == null) {
            numValueOf2 = Integer.valueOf(atomicInteger.getAndIncrement());
            Integer num2 = (Integer) r3.putIfAbsent(obj2, numValueOf2);
            if (num2 != null) {
                numValueOf2 = num2;
            }
        }
        int iCompareTo = numValueOf.compareTo(numValueOf2);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        throw new AssertionError();
    }

    public final String toString() {
        return "Ordering.arbitrary()";
    }
}
