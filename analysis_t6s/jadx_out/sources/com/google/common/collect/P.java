package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class P extends AbstractC1303y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S f21718b;

    public P(S s10, int i3) {
        this.f21717a = i3;
        this.f21718b = s10;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f21718b.f21736a.keySet().asList().get(this.f21717a);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f21718b.c(this.f21717a);
    }

    @Override // com.google.common.collect.AbstractC1303y, java.util.Map.Entry
    public final Object setValue(Object obj) {
        return this.f21718b.d(this.f21717a, obj);
    }
}
