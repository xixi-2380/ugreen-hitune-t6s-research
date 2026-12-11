package io.reactivex.rxjava3.internal.operators.maybe;

import Nb.t;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class MaybeToObservable$MaybeToObservableObserver<T> extends DeferredScalarDisposable<T> implements Nb.l {
    private static final long serialVersionUID = 7603343402964826922L;
    io.reactivex.rxjava3.disposables.b upstream;

    public MaybeToObservable$MaybeToObservableObserver(t tVar) {
        super(tVar);
    }

    @Override // io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable, io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.b
    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    @Override // Nb.l
    public void onComplete() {
        complete();
    }

    @Override // Nb.l, Nb.A
    public void onError(Throwable th) {
        error(th);
    }

    @Override // Nb.l, Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Nb.l, Nb.A
    public void onSuccess(T t3) {
        complete(t3);
    }
}
