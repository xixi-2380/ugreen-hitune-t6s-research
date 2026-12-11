package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class V0 extends C1216g1 {
    @Override // com.google.common.collect.C1216g1
    public final ImmutableMap a() {
        return d();
    }

    @Override // com.google.common.collect.C1216g1
    public final ImmutableMap c() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // com.google.common.collect.C1216g1
    public final C1216g1 e(C1216g1 c1216g1) {
        super.e(c1216g1);
        return this;
    }

    @Override // com.google.common.collect.C1216g1
    public final C1216g1 g(Object obj, Object obj2) {
        super.g(obj, obj2);
        return this;
    }

    @Override // com.google.common.collect.C1216g1
    public final C1216g1 h(Iterable iterable) {
        super.h(iterable);
        return this;
    }

    @Override // com.google.common.collect.C1216g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final ImmutableBiMap d() {
        return this.f21856b == 0 ? ImmutableBiMap.of() : new RegularImmutableBiMap(this.f21855a, this.f21856b);
    }

    public final void k(V0 v1) {
        super.e(v1);
    }

    public final void l(Object obj, Object obj2) {
        super.g(obj, obj2);
    }

    public final void m(Iterable iterable) {
        super.h(iterable);
    }
}
