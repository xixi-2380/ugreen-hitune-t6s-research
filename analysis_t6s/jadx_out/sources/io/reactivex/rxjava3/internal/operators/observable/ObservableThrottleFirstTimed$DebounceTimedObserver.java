package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableThrottleFirstTimed$DebounceTimedObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.t, io.reactivex.rxjava3.disposables.b, Runnable {
    private static final long serialVersionUID = 786994795061867455L;
    final Nb.t downstream;
    volatile boolean gate;
    final long timeout;
    final TimeUnit unit;
    io.reactivex.rxjava3.disposables.b upstream;
    final Nb.w worker;

    public ObservableThrottleFirstTimed$DebounceTimedObserver(Nb.t tVar, long j, TimeUnit timeUnit, Nb.w wVar) {
        this.downstream = tVar;
        this.timeout = j;
        this.unit = timeUnit;
        this.worker = wVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.upstream.dispose();
        this.worker.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.worker.isDisposed();
    }

    @Override // Nb.t
    public void onComplete() {
        this.downstream.onComplete();
        this.worker.dispose();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        this.downstream.onError(th);
        this.worker.dispose();
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (this.gate) {
            return;
        }
        this.gate = true;
        this.downstream.onNext(t3);
        io.reactivex.rxjava3.disposables.b bVar = get();
        if (bVar != null) {
            bVar.dispose();
        }
        DisposableHelper.replace(this, this.worker.b(this, this.timeout, this.unit));
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.gate = false;
    }
}
