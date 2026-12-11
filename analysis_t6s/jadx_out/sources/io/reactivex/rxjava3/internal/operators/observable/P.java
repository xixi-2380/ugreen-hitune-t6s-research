package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class P extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nb.x f32881b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32882d;

    public P(Nb.o oVar, Nb.x xVar, boolean z10, int i3) {
        super(oVar);
        this.f32881b = xVar;
        this.c = z10;
        this.f32882d = i3;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        Nb.x xVar = this.f32881b;
        boolean z10 = xVar instanceof io.reactivex.rxjava3.internal.schedulers.y;
        Nb.r rVar = this.f32901a;
        if (z10) {
            rVar.subscribe(tVar);
        } else {
            rVar.subscribe(new ObservableObserveOn$ObserveOnObserver(tVar, xVar.b(), this.c, this.f32882d));
        }
    }
}
