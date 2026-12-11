package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1295w1 extends C1246m1 {
    @Override // com.google.common.collect.C1246m1
    public final int b(Iterable iterable) {
        if (iterable instanceof Set) {
            return Math.max(4, ((Set) iterable).size());
        }
        return 4;
    }

    @Override // com.google.common.collect.C1246m1
    public final Z0 c(int i3) {
        return ImmutableSet.builderWithExpectedSize(i3);
    }

    @Override // com.google.common.collect.C1246m1
    public final C1246m1 d(Object obj, Object obj2) {
        super.d(obj, obj2);
        return this;
    }

    @Override // com.google.common.collect.C1246m1
    public final C1246m1 f(Object obj, Iterable iterable) {
        super.f(obj, iterable);
        return this;
    }

    public final ImmutableSetMultimap g() {
        AbstractMap abstractMap = this.f21921a;
        return abstractMap == null ? ImmutableSetMultimap.of() : ImmutableSetMultimap.fromMapBuilderEntries(abstractMap.entrySet(), null);
    }

    public final void h(Object obj, Object obj2) {
        super.d(obj, obj2);
    }
}
