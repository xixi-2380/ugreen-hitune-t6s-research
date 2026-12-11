package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableWindowTimed$WindowExactBoundedSubscriber<T> extends FlowableWindowTimed$AbstractWindowSubscriber<T> implements Runnable {
    private static final long serialVersionUID = -6130475889925953722L;
    long count;
    final long maxSize;
    final boolean restartTimerOnMaxSize;
    final Nb.x scheduler;
    final SequentialDisposable timer;
    io.reactivex.rxjava3.processors.h window;
    final Nb.w worker;

    public FlowableWindowTimed$WindowExactBoundedSubscriber(Ae.c cVar, long j, TimeUnit timeUnit, Nb.x xVar, int i3, long j2, boolean z10) {
        super(cVar, j, timeUnit, i3);
        this.scheduler = xVar;
        this.maxSize = j2;
        this.restartTimerOnMaxSize = z10;
        if (z10) {
            this.worker = xVar.b();
        } else {
            this.worker = null;
        }
        this.timer = new SequentialDisposable();
    }

    public void boundary(J j) {
        this.queue.offer(j);
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableWindowTimed$AbstractWindowSubscriber
    public void cleanupResources() {
        this.timer.dispose();
        Nb.w wVar = this.worker;
        if (wVar != null) {
            wVar.dispose();
        }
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
        this.emitted = 1L;
        this.windowCount.getAndIncrement();
        this.window = io.reactivex.rxjava3.processors.h.g(this.bufferSize, this);
        z zVar = new z(this.window);
        this.downstream.onNext(zVar);
        J j = new J(this, 1L);
        if (this.restartTimerOnMaxSize) {
            SequentialDisposable sequentialDisposable = this.timer;
            Nb.w wVar = this.worker;
            long j2 = this.timespan;
            sequentialDisposable.replace(wVar.c(j, j2, j2, this.unit));
        } else {
            SequentialDisposable sequentialDisposable2 = this.timer;
            Nb.x xVar = this.scheduler;
            long j3 = this.timespan;
            sequentialDisposable2.replace(xVar.g(j, j3, j3, this.unit));
        }
        if (zVar.f()) {
            this.window.onComplete();
        }
        this.upstream.request(Long.MAX_VALUE);
    }

    public io.reactivex.rxjava3.processors.h createNewWindow(io.reactivex.rxjava3.processors.h hVar) {
        if (hVar != null) {
            hVar.onComplete();
            hVar = null;
        }
        if (this.downstreamCancelled.get()) {
            cleanupResources();
            return hVar;
        }
        long j = this.emitted;
        if (this.requested.get() == j) {
            this.upstream.cancel();
            cleanupResources();
            this.upstreamCancelled = true;
            this.downstream.onError(new MissingBackpressureException(L.f(j)));
            return hVar;
        }
        long j2 = j + 1;
        this.emitted = j2;
        this.windowCount.getAndIncrement();
        io.reactivex.rxjava3.processors.h hVarG = io.reactivex.rxjava3.processors.h.g(this.bufferSize, this);
        this.window = hVarG;
        z zVar = new z(hVarG);
        this.downstream.onNext(zVar);
        if (this.restartTimerOnMaxSize) {
            SequentialDisposable sequentialDisposable = this.timer;
            Nb.w wVar = this.worker;
            J j3 = new J(this, j2);
            long j9 = this.timespan;
            sequentialDisposable.update(wVar.c(j3, j9, j9, this.unit));
        }
        if (zVar.f()) {
            hVarG.onComplete();
        }
        return hVarG;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableWindowTimed$AbstractWindowSubscriber
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        io.reactivex.rxjava3.operators.f fVar = this.queue;
        Ae.c cVar = this.downstream;
        io.reactivex.rxjava3.processors.h hVarCreateNewWindow = this.window;
        int iAddAndGet = 1;
        while (true) {
            if (this.upstreamCancelled) {
                fVar.clear();
                hVarCreateNewWindow = null;
                this.window = null;
            } else {
                boolean z10 = this.done;
                Object objPoll = fVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    Throwable th = this.error;
                    if (th != null) {
                        if (hVarCreateNewWindow != null) {
                            hVarCreateNewWindow.onError(th);
                        }
                        cVar.onError(th);
                    } else {
                        if (hVarCreateNewWindow != null) {
                            hVarCreateNewWindow.onComplete();
                        }
                        cVar.onComplete();
                    }
                    cleanupResources();
                    this.upstreamCancelled = true;
                } else if (!z11) {
                    if (objPoll instanceof J) {
                        if (((J) objPoll).f32795b == this.emitted || !this.restartTimerOnMaxSize) {
                            this.count = 0L;
                            hVarCreateNewWindow = createNewWindow(hVarCreateNewWindow);
                        }
                    } else if (hVarCreateNewWindow != null) {
                        hVarCreateNewWindow.onNext(objPoll);
                        long j = this.count + 1;
                        if (j == this.maxSize) {
                            this.count = 0L;
                            hVarCreateNewWindow = createNewWindow(hVarCreateNewWindow);
                        } else {
                            this.count = j;
                        }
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
        windowDone();
    }
}
