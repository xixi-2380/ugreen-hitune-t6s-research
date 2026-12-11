package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class G extends Nb.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ObservableGroupBy$State f32864b;

    public G(Object obj, ObservableGroupBy$State observableGroupBy$State) {
        this.f32863a = obj;
        this.f32864b = observableGroupBy$State;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        this.f32864b.subscribe(tVar);
    }
}
