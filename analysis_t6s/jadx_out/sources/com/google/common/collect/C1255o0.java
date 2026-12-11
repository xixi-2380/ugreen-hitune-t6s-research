package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: renamed from: com.google.common.collect.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1255o0 extends AbstractC1265q0 {
    public static AbstractC1265q0 g(int i3) {
        if (i3 < 0) {
            return AbstractC1265q0.f21946b;
        }
        return i3 > 0 ? AbstractC1265q0.c : AbstractC1265q0.f21945a;
    }

    @Override // com.google.common.collect.AbstractC1265q0
    public final AbstractC1265q0 a(int i3, int i10) {
        return g(Integer.compare(i3, i10));
    }

    @Override // com.google.common.collect.AbstractC1265q0
    public final AbstractC1265q0 b(Comparable comparable, Comparable comparable2) {
        return g(comparable.compareTo(comparable2));
    }

    @Override // com.google.common.collect.AbstractC1265q0
    public final AbstractC1265q0 c(Object obj, Object obj2, Comparator comparator) {
        return g(comparator.compare(obj, obj2));
    }

    @Override // com.google.common.collect.AbstractC1265q0
    public final AbstractC1265q0 d(boolean z10, boolean z11) {
        return g(Boolean.compare(z10, z11));
    }

    @Override // com.google.common.collect.AbstractC1265q0
    public final AbstractC1265q0 e(boolean z10, boolean z11) {
        return g(Boolean.compare(z11, z10));
    }

    @Override // com.google.common.collect.AbstractC1265q0
    public final int f() {
        return 0;
    }
}
