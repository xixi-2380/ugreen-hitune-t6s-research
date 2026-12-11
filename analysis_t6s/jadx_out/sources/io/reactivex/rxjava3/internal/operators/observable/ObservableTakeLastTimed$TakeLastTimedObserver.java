package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableTakeLastTimed$TakeLastTimedObserver<T> extends AtomicBoolean implements Nb.t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final long count;
    final boolean delayError;
    final Nb.t downstream;
    Throwable error;
    final io.reactivex.rxjava3.operators.h queue;
    final Nb.x scheduler;
    final long time;
    final TimeUnit unit;
    io.reactivex.rxjava3.disposables.b upstream;

    public ObservableTakeLastTimed$TakeLastTimedObserver(Nb.t tVar, long j, long j2, TimeUnit timeUnit, Nb.x xVar, int i3, boolean z10) {
        this.downstream = tVar;
        this.count = j;
        this.time = j2;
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
        if (compareAndSet(false, true)) {
            this.queue.clear();
        }
    }

    public void drain() {
        Throwable th;
        if (compareAndSet(false, true)) {
            Nb.t tVar = this.downstream;
            io.reactivex.rxjava3.operators.h hVar = this.queue;
            boolean z10 = this.delayError;
            Nb.x xVar = this.scheduler;
            TimeUnit timeUnit = this.unit;
            xVar.getClass();
            long jA = Nb.x.a(timeUnit) - this.time;
            while (!this.cancelled) {
                if (!z10 && (th = this.error) != null) {
                    hVar.clear();
                    tVar.onError(th);
                    return;
                }
                Object objPoll = hVar.poll();
                if (objPoll == null) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        tVar.onError(th2);
                        return;
                    } else {
                        tVar.onComplete();
                        return;
                    }
                }
                Object objPoll2 = hVar.poll();
                if (((Long) objPoll).longValue() >= jA) {
                    tVar.onNext(objPoll2);
                }
            }
            hVar.clear();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // Nb.t
    public void onComplete() {
        drain();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        this.error = th;
        drain();
    }

    @Override // Nb.t
    public void onNext(T t3) {
        long j;
        long j2;
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        Nb.x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        long jA = Nb.x.a(timeUnit);
        long j3 = this.time;
        long j9 = this.count;
        boolean z10 = j9 == Long.MAX_VALUE;
        hVar.a(Long.valueOf(jA), t3);
        while (!hVar.isEmpty()) {
            if (((Long) hVar.peek()).longValue() > jA - j3) {
                if (z10) {
                    return;
                }
                AtomicLong atomicLong = hVar.f33094h;
                long j10 = atomicLong.get();
                while (true) {
                    j = hVar.f33088a.get();
                    j2 = atomicLong.get();
                    if (j10 == j2) {
                        break;
                    } else {
                        j10 = j2;
                    }
                }
                if ((((int) (j - j2)) >> 1) <= j9) {
                    return;
                }
            }
            hVar.poll();
            hVar.poll();
        }
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
