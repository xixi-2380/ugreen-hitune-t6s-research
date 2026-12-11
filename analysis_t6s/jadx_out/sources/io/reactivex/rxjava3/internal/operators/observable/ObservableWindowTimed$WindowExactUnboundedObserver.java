package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableWindowTimed$WindowExactUnboundedObserver<T> extends ObservableWindowTimed$AbstractWindowObserver<T> implements Runnable {
    static final Object NEXT_WINDOW = new Object();
    private static final long serialVersionUID = 1155822639622580836L;
    final Nb.x scheduler;
    final SequentialDisposable timer;
    io.reactivex.rxjava3.subjects.k window;
    final Runnable windowRunnable;

    public ObservableWindowTimed$WindowExactUnboundedObserver(Nb.t tVar, long j, TimeUnit timeUnit, Nb.x xVar, int i3) {
        super(tVar, j, timeUnit, i3);
        this.scheduler = xVar;
        this.timer = new SequentialDisposable();
        this.windowRunnable = new n0(this, 1);
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void cleanupResources() {
        this.timer.dispose();
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void createFirstWindow() {
        if (this.downstreamCancelled.get()) {
            return;
        }
        this.windowCount.getAndIncrement();
        io.reactivex.rxjava3.subjects.k kVarV = io.reactivex.rxjava3.subjects.k.v(this.bufferSize, this.windowRunnable);
        this.window = kVarV;
        this.emitted = 1L;
        C1880n c1880n = new C1880n(kVarV);
        this.downstream.onNext(c1880n);
        SequentialDisposable sequentialDisposable = this.timer;
        Nb.x xVar = this.scheduler;
        long j = this.timespan;
        sequentialDisposable.replace(xVar.g(this, j, j, this.unit));
        if (c1880n.u()) {
            this.window.onComplete();
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        io.reactivex.rxjava3.operators.f fVar = this.queue;
        Nb.t tVar = this.downstream;
        io.reactivex.rxjava3.subjects.k kVarV = this.window;
        int iAddAndGet = 1;
        while (true) {
            if (this.upstreamCancelled) {
                fVar.clear();
                this.window = null;
                kVarV = null;
            } else {
                boolean z10 = this.done;
                Object objPoll = fVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    Throwable th = this.error;
                    if (th != null) {
                        if (kVarV != null) {
                            kVarV.onError(th);
                        }
                        tVar.onError(th);
                    } else {
                        if (kVarV != null) {
                            kVarV.onComplete();
                        }
                        tVar.onComplete();
                    }
                    cleanupResources();
                    this.upstreamCancelled = true;
                } else if (!z11) {
                    if (objPoll == NEXT_WINDOW) {
                        if (kVarV != null) {
                            kVarV.onComplete();
                            this.window = null;
                            kVarV = null;
                        }
                        if (this.downstreamCancelled.get()) {
                            this.timer.dispose();
                        } else {
                            this.emitted++;
                            this.windowCount.getAndIncrement();
                            kVarV = io.reactivex.rxjava3.subjects.k.v(this.bufferSize, this.windowRunnable);
                            this.window = kVarV;
                            C1880n c1880n = new C1880n(kVarV);
                            tVar.onNext(c1880n);
                            if (c1880n.u()) {
                                kVarV.onComplete();
                            }
                        }
                    } else if (kVarV != null) {
                        kVarV.onNext(objPoll);
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.queue.offer(NEXT_WINDOW);
        drain();
    }
}
