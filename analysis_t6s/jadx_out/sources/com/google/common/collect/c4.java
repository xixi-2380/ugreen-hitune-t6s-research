package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c4 extends AbstractC1213f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f4 f21816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TreeMultiset f21817b;

    public c4(TreeMultiset treeMultiset, f4 f4Var) {
        this.f21816a = f4Var;
        this.f21817b = treeMultiset;
    }

    @Override // com.google.common.collect.InterfaceC1203d3
    public final int getCount() {
        f4 f4Var = this.f21816a;
        int i3 = f4Var.f21841b;
        return i3 == 0 ? this.f21817b.count(f4Var.f21840a) : i3;
    }

    @Override // com.google.common.collect.InterfaceC1203d3
    public final Object getElement() {
        return this.f21816a.f21840a;
    }
}
