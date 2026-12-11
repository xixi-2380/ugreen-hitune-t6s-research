package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1293w extends AbstractC1298x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f21975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultiset f21976g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1293w(AbstractMapBasedMultiset abstractMapBasedMultiset, int i3) {
        super(abstractMapBasedMultiset);
        this.f21975f = i3;
        this.f21976g = abstractMapBasedMultiset;
    }

    @Override // com.google.common.collect.AbstractC1298x
    public final Object b(int i3) {
        switch (this.f21975f) {
            case 0:
                C1233j3 c1233j3 = this.f21976g.backingMap;
                com.google.common.base.y.k(i3, c1233j3.c);
                return c1233j3.f21890a[i3];
            default:
                C1233j3 c1233j4 = this.f21976g.backingMap;
                com.google.common.base.y.k(i3, c1233j4.c);
                return new C1228i3(c1233j4, i3);
        }
    }
}
