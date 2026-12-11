package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.flowable.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1865l extends AbstractC1854a {
    public final p045d6.h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32811d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1865l(C1866m c1866m) {
        super(c1866m);
        p045d6.h hVar = io.reactivex.rxjava3.internal.functions.c.f32731a;
        this.c = hVar;
        this.f32811d = Integer.MAX_VALUE;
    }

    @Override // Nb.g
    public final void c(Nb.i iVar) {
        this.f32800b.b(new FlowableFlatMapSingle$FlatMapSingleSubscriber(iVar, this.c, false, this.f32811d));
    }
}
