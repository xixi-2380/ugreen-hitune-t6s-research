package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.google.common.collect.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1269r0 extends AbstractC1209f {
    public final Iterator c;

    public C1269r0(ConcurrentHashMultiset concurrentHashMultiset) {
        this.c = concurrentHashMultiset.countMap.entrySet().iterator();
    }

    @Override // com.google.common.collect.AbstractC1209f
    public final Object a() {
        Map.Entry entry;
        int i3;
        do {
            Iterator it = this.c;
            if (!it.hasNext()) {
                this.f21834a = AbstractIterator$State.DONE;
                return null;
            }
            entry = (Map.Entry) it.next();
            i3 = ((AtomicInteger) entry.getValue()).get();
        } while (i3 == 0);
        return new Multisets$ImmutableEntry(entry.getKey(), i3);
    }
}
