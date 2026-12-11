package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class CartesianList$1 extends ImmutableList<Object> {
    final /* synthetic */ Y this$0;
    final /* synthetic */ int val$index;

    public CartesianList$1(Y y6, int i3) {
        this.val$index = i3;
    }

    @Override // java.util.List
    public Object get(int i3) {
        com.google.common.base.y.k(i3, size());
        int i10 = Y.f21781a;
        throw null;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        int i3 = Y.f21781a;
        throw null;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }
}
