package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements Nb.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableSequenceEqual$EqualCoordinator f32909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.reactivex.rxjava3.operators.h f32910b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f32911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Throwable f32912e;

    public c0(ObservableSequenceEqual$EqualCoordinator observableSequenceEqual$EqualCoordinator, int i3, int i10) {
        this.f32909a = observableSequenceEqual$EqualCoordinator;
        this.c = i3;
        this.f32910b = new io.reactivex.rxjava3.operators.h(i10);
    }

    @Override // Nb.t
    public final void onComplete() {
        this.f32911d = true;
        this.f32909a.drain();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        this.f32912e = th;
        this.f32911d = true;
        this.f32909a.drain();
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        this.f32910b.offer(obj);
        this.f32909a.drain();
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        this.f32909a.setDisposable(bVar, this.c);
    }
}
