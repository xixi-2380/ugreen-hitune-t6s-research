package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1275s1 extends AbstractC1209f {
    public final n4 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n4 f21957d = J1.f21684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImmutableRangeSet.AsSet f21958e;

    public C1275s1(ImmutableRangeSet.AsSet asSet) {
        this.f21958e = asSet;
        this.c = ImmutableRangeSet.this.ranges.iterator();
    }

    @Override // com.google.common.collect.AbstractC1209f
    public final Object a() {
        while (!this.f21957d.hasNext()) {
            n4 n4Var = this.c;
            if (!n4Var.hasNext()) {
                this.f21834a = AbstractIterator$State.DONE;
                return null;
            }
            this.f21957d = ContiguousSet.create((Range) n4Var.next(), this.f21958e.domain).iterator();
        }
        return (Comparable) this.f21957d.next();
    }
}
