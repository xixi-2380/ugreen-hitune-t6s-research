package io.reactivex.rxjava3.internal.operators.observable;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableWindowTimed$WindowSkipObserver<T> extends ObservableWindowTimed$AbstractWindowObserver<T> implements Runnable {
    private static final long serialVersionUID = -7852870764194095894L;
    final long timeskip;
    final List<io.reactivex.rxjava3.subjects.k> windows;
    final Nb.w worker;
    static final Object WINDOW_OPEN = new Object();
    static final Object WINDOW_CLOSE = new Object();

    public ObservableWindowTimed$WindowSkipObserver(Nb.t tVar, long j, long j2, TimeUnit timeUnit, Nb.w wVar, int i3) {
        super(tVar, j, timeUnit, i3);
        this.timeskip = j2;
        this.worker = wVar;
        this.windows = new LinkedList();
    }

    public void boundary(boolean z10) {
        this.queue.offer(z10 ? WINDOW_OPEN : WINDOW_CLOSE);
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void cleanupResources() {
        this.worker.dispose();
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void createFirstWindow() {
        if (this.downstreamCancelled.get()) {
            return;
        }
        this.emitted = 1L;
        this.windowCount.getAndIncrement();
        io.reactivex.rxjava3.subjects.k kVarV = io.reactivex.rxjava3.subjects.k.v(this.bufferSize, this);
        this.windows.add(kVarV);
        C1880n c1880n = new C1880n(kVarV);
        this.downstream.onNext(c1880n);
        this.worker.b(new s0(this, false), this.timespan, this.unit);
        Nb.w wVar = this.worker;
        s0 s0Var = new s0(this, true);
        long j = this.timeskip;
        wVar.c(s0Var, j, j, this.unit);
        if (c1880n.u()) {
            kVarV.onComplete();
            this.windows.remove(kVarV);
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        io.reactivex.rxjava3.operators.f fVar = this.queue;
        Nb.t tVar = this.downstream;
        List<io.reactivex.rxjava3.subjects.k> list = this.windows;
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
                        Iterator<io.reactivex.rxjava3.subjects.k> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                        tVar.onError(th);
                    } else {
                        Iterator<io.reactivex.rxjava3.subjects.k> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                        tVar.onComplete();
                    }
                    cleanupResources();
                    this.upstreamCancelled = true;
                } else if (!z11) {
                    if (objPoll == WINDOW_OPEN) {
                        if (!this.downstreamCancelled.get()) {
                            this.emitted++;
                            this.windowCount.getAndIncrement();
                            io.reactivex.rxjava3.subjects.k kVarV = io.reactivex.rxjava3.subjects.k.v(this.bufferSize, this);
                            list.add(kVarV);
                            C1880n c1880n = new C1880n(kVarV);
                            tVar.onNext(c1880n);
                            this.worker.b(new s0(this, false), this.timespan, this.unit);
                            if (c1880n.u()) {
                                kVarV.onComplete();
                            }
                        }
                    } else if (objPoll != WINDOW_CLOSE) {
                        Iterator<io.reactivex.rxjava3.subjects.k> it3 = list.iterator();
                        while (it3.hasNext()) {
                            it3.next().onNext(objPoll);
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
