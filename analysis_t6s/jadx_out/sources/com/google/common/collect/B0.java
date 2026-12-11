package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class B0 extends AbstractC1213f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A0 f21643b;

    public B0(A0 a2, int i3) {
        this.f21642a = i3;
        this.f21643b = a2;
    }

    @Override // com.google.common.collect.InterfaceC1203d3
    public final int getCount() {
        return this.f21643b.f21639e.counts[this.f21642a];
    }

    @Override // com.google.common.collect.InterfaceC1203d3
    public final Object getElement() {
        return this.f21643b.f21639e.enumConstants[this.f21642a];
    }
}
