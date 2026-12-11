package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableSkipLastTimed$SkipLastTimedObserver<T> extends AtomicInteger implements Nb.t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    final Nb.t downstream;
    Throwable error;
    final io.reactivex.rxjava3.operators.h queue;
    final Nb.x scheduler;
    final long time;
    final TimeUnit unit;
    io.reactivex.rxjava3.disposables.b upstream;

    public ObservableSkipLastTimed$SkipLastTimedObserver(Nb.t tVar, long j, TimeUnit timeUnit, Nb.x xVar, int i3, boolean z10) {
        this.downstream = tVar;
        this.time = j;
        this.unit = timeUnit;
        this.scheduler = xVar;
        this.queue = new io.reactivex.rxjava3.operators.h(i3);
        this.delayError = z10;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        Nb.t tVar = this.downstream;
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        boolean z10 = this.delayError;
        TimeUnit timeUnit = this.unit;
        Nb.x xVar = this.scheduler;
        long j = this.time;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            boolean z11 = this.done;
            Long l3 = (Long) hVar.peek();
            boolean z12 = l3 == null;
            xVar.getClass();
            long jA = Nb.x.a(timeUnit);
            if (!z12 && l3.longValue() > jA - j) {
                z12 = true;
            }
            if (z11) {
                if (!z10) {
                    Throwable th = this.error;
                    if (th != null) {
                        this.queue.clear();
                        tVar.onError(th);
                        return;
                    } else if (z12) {
                        tVar.onComplete();
                        return;
                    }
                } else if (z12) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        tVar.onError(th2);
                        return;
                    } else {
                        tVar.onComplete();
                        return;
                    }
                }
            }
            if (z12) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                hVar.poll();
                tVar.onNext(hVar.poll());
            }
        }
        this.queue.clear();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // Nb.t
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // Nb.t
    public void onNext(T t3) {
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        Nb.x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        hVar.a(Long.valueOf(Nb.x.a(timeUnit)), t3);
        drain();
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
