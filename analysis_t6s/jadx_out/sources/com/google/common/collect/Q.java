package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Q extends AbstractC1204e {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f21725d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q(Object obj, int i3, int i10) {
        super(i3, 0);
        this.c = i10;
        this.f21725d = obj;
    }

    @Override // com.google.common.collect.AbstractC1204e
    public final Object a(int i3) {
        switch (this.c) {
            case 0:
                S s10 = (S) this.f21725d;
                com.google.common.base.y.k(i3, s10.f21736a.size());
                return new P(s10, i3);
            case 1:
                return ((Iterable[]) ((C0) this.f21725d).c)[i3].iterator();
            default:
                return ((ImmutableList) this.f21725d).get(i3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(ImmutableList immutableList, int i3) {
        super(immutableList.size(), i3);
        this.c = 2;
        this.f21725d = immutableList;
    }
}
