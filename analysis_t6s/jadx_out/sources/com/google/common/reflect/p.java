package com.google.common.reflect;

import com.google.common.collect.C1196c1;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p extends r {
    public final r c;

    public p(r rVar) {
        this.c = rVar;
    }

    @Override // com.google.common.reflect.r
    public final ImmutableList b(ImmutableCollection immutableCollection) {
        C1196c1 c1196c1Builder = ImmutableList.builder();
        for (Object obj : immutableCollection) {
            if (!this.c.d(obj).isInterface()) {
                c1196c1Builder.d(obj);
            }
        }
        return super.b(c1196c1Builder.b());
    }

    @Override // com.google.common.reflect.r
    public final Iterable c(Object obj) {
        return ImmutableSet.of();
    }

    @Override // com.google.common.reflect.r
    public final Class d(Object obj) {
        return this.c.d(obj);
    }

    @Override // com.google.common.reflect.r
    public final Object e(Object obj) {
        return this.c.e(obj);
    }
}
