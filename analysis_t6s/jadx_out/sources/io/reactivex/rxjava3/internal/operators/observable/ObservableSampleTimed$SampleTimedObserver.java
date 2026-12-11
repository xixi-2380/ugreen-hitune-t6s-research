package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class ObservableSampleTimed$SampleTimedObserver<T> extends AtomicReference<T> implements Nb.t, io.reactivex.rxjava3.disposables.b, Runnable {
    private static final long serialVersionUID = -3517602651313910099L;
    final Nb.t downstream;
    final long period;
    final Nb.x scheduler;
    final AtomicReference<io.reactivex.rxjava3.disposables.b> timer = new AtomicReference<>();
    final TimeUnit unit;
    io.reactivex.rxjava3.disposables.b upstream;

    public ObservableSampleTimed$SampleTimedObserver(Nb.t tVar, long j, TimeUnit timeUnit, Nb.x xVar) {
        this.downstream = tVar;
        this.period = j;
        this.unit = timeUnit;
        this.scheduler = xVar;
    }

    public void cancelTimer() {
        DisposableHelper.dispose(this.timer);
    }

    public abstract void complete();

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        cancelTimer();
        this.upstream.dispose();
    }

    public void emit() {
        T andSet = getAndSet(null);
        if (andSet != null) {
            this.downstream.onNext(andSet);
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // Nb.t
    public void onComplete() {
        cancelTimer();
        complete();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        cancelTimer();
        this.downstream.onError(th);
    }

    @Override // Nb.t
    public void onNext(T t3) {
        lazySet(t3);
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
            Nb.x xVar = this.scheduler;
            long j = this.period;
            DisposableHelper.replace(this.timer, xVar.g(this, j, j, this.unit));
        }
    }
}
