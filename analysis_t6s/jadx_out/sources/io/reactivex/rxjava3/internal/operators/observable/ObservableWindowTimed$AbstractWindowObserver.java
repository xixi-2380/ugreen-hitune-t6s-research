package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class ObservableWindowTimed$AbstractWindowObserver<T> extends AtomicInteger implements Nb.t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 5724293814035355511L;
    final int bufferSize;
    volatile boolean done;
    final Nb.t downstream;
    long emitted;
    Throwable error;
    final long timespan;
    final TimeUnit unit;
    io.reactivex.rxjava3.disposables.b upstream;
    volatile boolean upstreamCancelled;
    final io.reactivex.rxjava3.operators.f queue = new io.reactivex.rxjava3.internal.queue.a();
    final AtomicBoolean downstreamCancelled = new AtomicBoolean();
    final AtomicInteger windowCount = new AtomicInteger(1);

    public ObservableWindowTimed$AbstractWindowObserver(Nb.t tVar, long j, TimeUnit timeUnit, int i3) {
        this.downstream = tVar;
        this.timespan = j;
        this.unit = timeUnit;
        this.bufferSize = i3;
    }

    public abstract void cleanupResources();

    public abstract void createFirstWindow();

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        if (this.downstreamCancelled.compareAndSet(false, true)) {
            windowDone();
        }
    }

    public abstract void drain();

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.downstreamCancelled.get();
    }

    @Override // Nb.t
    public final void onComplete() {
        this.done = true;
        drain();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // Nb.t
    public final void onNext(T t3) {
        this.queue.offer(t3);
        drain();
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
            createFirstWindow();
        }
    }

    public final void windowDone() {
        if (this.windowCount.decrementAndGet() == 0) {
            cleanupResources();
            this.upstream.dispose();
            this.upstreamCancelled = true;
            drain();
        }
    }
}
