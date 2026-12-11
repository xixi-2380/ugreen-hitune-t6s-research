package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nb.r f32934b;

    public i0(Nb.o oVar, Nb.r rVar) {
        super(oVar);
        this.f32934b = rVar;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        ObservableTakeUntil$TakeUntilMainObserver observableTakeUntil$TakeUntilMainObserver = new ObservableTakeUntil$TakeUntilMainObserver(tVar);
        tVar.onSubscribe(observableTakeUntil$TakeUntilMainObserver);
        this.f32934b.subscribe(observableTakeUntil$TakeUntilMainObserver.otherObserver);
        this.f32901a.subscribe(observableTakeUntil$TakeUntilMainObserver);
    }
}
