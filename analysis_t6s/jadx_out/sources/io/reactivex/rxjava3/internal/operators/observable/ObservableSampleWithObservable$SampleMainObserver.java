package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class ObservableSampleWithObservable$SampleMainObserver<T> extends AtomicReference<T> implements Nb.t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -3517602651313910099L;
    final Nb.t downstream;
    final AtomicReference<io.reactivex.rxjava3.disposables.b> other = new AtomicReference<>();
    final Nb.r sampler;
    io.reactivex.rxjava3.disposables.b upstream;

    public ObservableSampleWithObservable$SampleMainObserver(Nb.t tVar, Nb.r rVar) {
        this.downstream = tVar;
        this.sampler = rVar;
    }

    public void complete() {
        this.upstream.dispose();
        completion();
    }

    public abstract void completion();

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.other);
        this.upstream.dispose();
    }

    public void emit() {
        T andSet = getAndSet(null);
        if (andSet != null) {
            this.downstream.onNext(andSet);
        }
    }

    public void error(Throwable th) {
        this.upstream.dispose();
        this.downstream.onError(th);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.other.get() == DisposableHelper.DISPOSED;
    }

    @Override // Nb.t
    public void onComplete() {
        DisposableHelper.dispose(this.other);
        completion();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        DisposableHelper.dispose(this.other);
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
            if (this.other.get() == null) {
                this.sampler.subscribe(new b0(this, 0));
            }
        }
    }

    public abstract void run();

    public boolean setOther(io.reactivex.rxjava3.disposables.b bVar) {
        return DisposableHelper.setOnce(this.other, bVar);
    }
}
