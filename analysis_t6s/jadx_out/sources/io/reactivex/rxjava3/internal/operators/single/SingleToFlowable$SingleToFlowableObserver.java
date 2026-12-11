package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleToFlowable$SingleToFlowableObserver<T> extends DeferredScalarSubscription<T> implements A {
    private static final long serialVersionUID = 187782011903685568L;
    io.reactivex.rxjava3.disposables.b upstream;

    public SingleToFlowable$SingleToFlowableObserver(Ae.c cVar) {
        super(cVar);
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription, io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, Ae.d
    public void cancel() {
        super.cancel();
        this.upstream.dispose();
    }

    @Override // Nb.A
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Nb.A
    public void onSuccess(T t3) {
        complete(t3);
    }
}
