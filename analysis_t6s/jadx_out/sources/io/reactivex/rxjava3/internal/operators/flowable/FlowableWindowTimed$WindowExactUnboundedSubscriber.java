package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableWindowTimed$WindowExactUnboundedSubscriber<T> extends FlowableWindowTimed$AbstractWindowSubscriber<T> implements Runnable {
    static final Object NEXT_WINDOW = new Object();
    private static final long serialVersionUID = 1155822639622580836L;
    final Nb.x scheduler;
    final SequentialDisposable timer;
    io.reactivex.rxjava3.processors.h window;
    final Runnable windowRunnable;

    public FlowableWindowTimed$WindowExactUnboundedSubscriber(Ae.c cVar, long j, TimeUnit timeUnit, Nb.x xVar, int i3) {
        super(cVar, j, timeUnit, i3);
        this.scheduler = xVar;
        this.timer = new SequentialDisposable();
        this.windowRunnable = new F(this, 1);
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableWindowTimed$AbstractWindowSubscriber
    public void cleanupResources() {
        this.timer.dispose();
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableWindowTimed$AbstractWindowSubscriber
    public void createFirstWindow() {
        if (this.downstreamCancelled.get()) {
            return;
        }
        if (this.requested.get() == 0) {
            this.upstream.cancel();
            this.downstream.onError(new MissingBackpressureException(L.f(this.emitted)));
            cleanupResources();
            this.upstreamCancelled = true;
            return;
        }
        this.windowCount.getAndIncrement();
        this.window = io.reactivex.rxjava3.processors.h.g(this.bufferSize, this.windowRunnable);
        this.emitted = 1L;
        z zVar = new z(this.window);
        this.downstream.onNext(zVar);
        SequentialDisposable sequentialDisposable = this.timer;
        Nb.x xVar = this.scheduler;
        long j = this.timespan;
        sequentialDisposable.replace(xVar.g(this, j, j, this.unit));
        if (zVar.f()) {
            this.window.onComplete();
        }
        this.upstream.request(Long.MAX_VALUE);
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableWindowTimed$AbstractWindowSubscriber
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        io.reactivex.rxjava3.operators.f fVar = this.queue;
        Ae.c cVar = this.downstream;
        io.reactivex.rxjava3.processors.h hVarG = this.window;
        int iAddAndGet = 1;
        while (true) {
            if (this.upstreamCancelled) {
                fVar.clear();
                this.window = null;
                hVarG = null;
            } else {
                boolean z10 = this.done;
                Object objPoll = fVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    Throwable th = this.error;
                    if (th != null) {
                        if (hVarG != null) {
                            hVarG.onError(th);
                        }
                        cVar.onError(th);
                    } else {
                        if (hVarG != null) {
                            hVarG.onComplete();
                        }
                        cVar.onComplete();
                    }
                    cleanupResources();
                    this.upstreamCancelled = true;
                } else if (!z11) {
                    if (objPoll == NEXT_WINDOW) {
                        if (hVarG != null) {
                            hVarG.onComplete();
                            this.window = null;
                            hVarG = null;
                        }
                        if (this.downstreamCancelled.get()) {
                            this.timer.dispose();
                        } else {
                            long j = this.requested.get();
                            long j2 = this.emitted;
                            if (j == j2) {
                                this.upstream.cancel();
                                cleanupResources();
                                this.upstreamCancelled = true;
                                cVar.onError(new MissingBackpressureException(L.f(this.emitted)));
                            } else {
                                this.emitted = j2 + 1;
                                this.windowCount.getAndIncrement();
                                hVarG = io.reactivex.rxjava3.processors.h.g(this.bufferSize, this.windowRunnable);
                                this.window = hVarG;
                                z zVar = new z(hVarG);
                                cVar.onNext(zVar);
                                if (zVar.f()) {
                                    hVarG.onComplete();
                                }
                            }
                        }
                    } else if (hVarG != null) {
                        hVarG.onNext(objPoll);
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
