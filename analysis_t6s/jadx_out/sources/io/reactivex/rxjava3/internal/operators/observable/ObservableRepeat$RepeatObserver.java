package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableRepeat$RepeatObserver<T> extends AtomicInteger implements Nb.t {
    private static final long serialVersionUID = -7098360935104053232L;
    final Nb.t downstream;
    long remaining;

    /* JADX INFO: renamed from: sd, reason: collision with root package name */
    final SequentialDisposable f32878sd;
    final Nb.r source;

    public ObservableRepeat$RepeatObserver(Nb.t tVar, long j, SequentialDisposable sequentialDisposable, Nb.r rVar) {
        this.downstream = tVar;
        this.f32878sd = sequentialDisposable;
        this.source = rVar;
        this.remaining = j;
    }

    @Override // Nb.t
    public void onComplete() {
        long j = this.remaining;
        if (j != Long.MAX_VALUE) {
            this.remaining = j - 1;
        }
        if (j != 0) {
            subscribeNext();
        } else {
            this.downstream.onComplete();
        }
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Nb.t
    public void onNext(T t3) {
        this.downstream.onNext(t3);
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        this.f32878sd.replace(bVar);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.f32878sd.isDisposed()) {
                this.source.subscribe(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }
}
