package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class L extends Nb.o implements io.reactivex.rxjava3.operators.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32871a;

    public L(Object obj) {
        this.f32871a = obj;
    }

    @Override // Ob.j
    public final Object get() {
        return this.f32871a;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        ObservableScalarXMap$ScalarDisposable observableScalarXMap$ScalarDisposable = new ObservableScalarXMap$ScalarDisposable(tVar, this.f32871a);
        tVar.onSubscribe(observableScalarXMap$ScalarDisposable);
        observableScalarXMap$ScalarDisposable.run();
    }
}
