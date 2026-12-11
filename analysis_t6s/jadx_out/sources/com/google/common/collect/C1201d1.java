package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.common.collect.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1201d1 extends C1246m1 {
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

    public final ImmutableListMultimap g() {
        AbstractMap abstractMap = this.f21921a;
        return abstractMap == null ? ImmutableListMultimap.of() : ImmutableListMultimap.fromMapBuilderEntries(abstractMap.entrySet(), null);
    }

    public final void h(Object obj, Object obj2) {
        super.d(obj, obj2);
    }

    public final void i(String str, Object... objArr) {
        super.f(str, Arrays.asList(objArr));
    }
}
