package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements Nb.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableSequenceEqualSingle$EqualCoordinator f32915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.reactivex.rxjava3.operators.h f32916b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f32917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Throwable f32918e;

    public d0(ObservableSequenceEqualSingle$EqualCoordinator observableSequenceEqualSingle$EqualCoordinator, int i3, int i10) {
        this.f32915a = observableSequenceEqualSingle$EqualCoordinator;
        this.c = i3;
        this.f32916b = new io.reactivex.rxjava3.operators.h(i10);
    }

    @Override // Nb.t
    public final void onComplete() {
        this.f32917d = true;
        this.f32915a.drain();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        this.f32918e = th;
        this.f32917d = true;
        this.f32915a.drain();
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        this.f32916b.offer(obj);
        this.f32915a.drain();
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        this.f32915a.setDisposable(bVar, this.c);
    }
}
