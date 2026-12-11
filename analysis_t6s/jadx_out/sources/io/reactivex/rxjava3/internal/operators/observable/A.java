package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class A extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ob.h f32848b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32849d;

    public A(Nb.o oVar, Ob.h hVar, int i3, int i10) {
        super(oVar);
        this.f32848b = hVar;
        this.c = i3;
        this.f32849d = i10;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        Ob.h hVar = this.f32848b;
        Nb.r rVar = this.f32901a;
        if (com.th3rdwave.safeareacontext.g.b0(tVar, hVar, rVar)) {
            return;
        }
        rVar.subscribe(new ObservableFlatMap$MergeObserver(tVar, this.f32848b, false, this.c, this.f32849d));
    }
}
