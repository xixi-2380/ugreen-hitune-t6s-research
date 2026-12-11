package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableWindowTimed$WindowSkipSubscriber<T> extends FlowableWindowTimed$AbstractWindowSubscriber<T> implements Runnable {
    private static final long serialVersionUID = -7852870764194095894L;
    final long timeskip;
    final List<io.reactivex.rxjava3.processors.h> windows;
    final Nb.w worker;
    static final Object WINDOW_OPEN = new Object();
    static final Object WINDOW_CLOSE = new Object();

    public FlowableWindowTimed$WindowSkipSubscriber(Ae.c cVar, long j, long j2, TimeUnit timeUnit, Nb.w wVar, int i3) {
        super(cVar, j, timeUnit, i3);
        this.timeskip = j2;
        this.worker = wVar;
        this.windows = new LinkedList();
    }

    public void boundary(boolean z10) {
        this.queue.offer(z10 ? WINDOW_OPEN : WINDOW_CLOSE);
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableWindowTimed$AbstractWindowSubscriber
    public void cleanupResources() {
        this.worker.dispose();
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
        io.reactivex.rxjava3.processors.h hVarG = io.reactivex.rxjava3.processors.h.g(this.bufferSize, this);
        this.windows.add(hVarG);
        z zVar = new z(hVarG);
        this.downstream.onNext(zVar);
        this.worker.b(new K(this, false), this.timespan, this.unit);
        Nb.w wVar = this.worker;
        K k = new K(this, true);
        long j = this.timeskip;
        wVar.c(k, j, j, this.unit);
        if (zVar.f()) {
            hVarG.onComplete();
            this.windows.remove(hVarG);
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
        List<io.reactivex.rxjava3.processors.h> list = this.windows;
        int iAddAndGet = 1;
        while (true) {
            if (this.upstreamCancelled) {
                fVar.clear();
                list.clear();
            } else {
                boolean z10 = this.done;
                Object objPoll = fVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    Throwable th = this.error;
                    if (th != null) {
                        Iterator<io.reactivex.rxjava3.processors.h> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                        cVar.onError(th);
                    } else {
                        Iterator<io.reactivex.rxjava3.processors.h> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                        cVar.onComplete();
                    }
                    cleanupResources();
                    this.upstreamCancelled = true;
                } else if (!z11) {
                    if (objPoll == WINDOW_OPEN) {
                        if (!this.downstreamCancelled.get()) {
                            long j = this.emitted;
                            if (this.requested.get() != j) {
                                this.emitted = j + 1;
                                this.windowCount.getAndIncrement();
                                io.reactivex.rxjava3.processors.h hVarG = io.reactivex.rxjava3.processors.h.g(this.bufferSize, this);
                                list.add(hVarG);
                                z zVar = new z(hVarG);
                                cVar.onNext(zVar);
                                this.worker.b(new K(this, false), this.timespan, this.unit);
                                if (zVar.f()) {
                                    hVarG.onComplete();
                                }
                            } else {
                                this.upstream.cancel();
                                MissingBackpressureException missingBackpressureException = new MissingBackpressureException(L.f(j));
                                Iterator<io.reactivex.rxjava3.processors.h> it3 = list.iterator();
                                while (it3.hasNext()) {
                                    it3.next().onError(missingBackpressureException);
                                }
                                cVar.onError(missingBackpressureException);
                                cleanupResources();
                                this.upstreamCancelled = true;
                            }
                        }
                    } else if (objPoll != WINDOW_CLOSE) {
                        Iterator<io.reactivex.rxjava3.processors.h> it4 = list.iterator();
                        while (it4.hasNext()) {
                            it4.next().onNext(objPoll);
                        }
                    } else if (!list.isEmpty()) {
                        list.remove(0).onComplete();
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
