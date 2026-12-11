package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableUnsubscribeOn$UnsubscribeObserver<T> extends AtomicBoolean implements Nb.t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 1015244841293359600L;
    final Nb.t downstream;
    final Nb.x scheduler;
    io.reactivex.rxjava3.disposables.b upstream;

    public ObservableUnsubscribeOn$UnsubscribeObserver(Nb.t tVar, Nb.x xVar) {
        this.downstream = tVar;
        this.scheduler = xVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (compareAndSet(false, true)) {
            this.scheduler.c(new n0(this, 0));
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return get();
    }

    @Override // Nb.t
    public void onComplete() {
        if (get()) {
            return;
        }
        this.downstream.onComplete();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        if (get()) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.downstream.onError(th);
        }
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (get()) {
            return;
        }
        this.downstream.onNext(t3);
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
