package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class G1 extends D0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterable f21667b;
    public final /* synthetic */ int c;

    public G1(Collection collection, int i3) {
        this.f21667b = collection;
        this.c = i3;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterable iterable = this.f21667b;
        boolean z10 = iterable instanceof List;
        int i3 = this.c;
        if (z10) {
            List list = (List) iterable;
            return list.subList(Math.min(list.size(), i3), list.size()).iterator();
        }
        Iterator it = iterable.iterator();
        it.getClass();
        com.google.common.base.y.g(i3 >= 0, "numberToAdvance must be nonnegative");
        for (int i10 = 0; i10 < i3 && it.hasNext(); i10++) {
            it.next();
        }
        return new F1(it);
    }
}
