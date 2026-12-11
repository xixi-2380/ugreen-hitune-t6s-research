package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableWindowTimed$WindowExactBoundedObserver<T> extends ObservableWindowTimed$AbstractWindowObserver<T> implements Runnable {
    private static final long serialVersionUID = -6130475889925953722L;
    long count;
    final long maxSize;
    final boolean restartTimerOnMaxSize;
    final Nb.x scheduler;
    final SequentialDisposable timer;
    io.reactivex.rxjava3.subjects.k window;
    final Nb.w worker;

    public ObservableWindowTimed$WindowExactBoundedObserver(Nb.t tVar, long j, TimeUnit timeUnit, Nb.x xVar, int i3, long j2, boolean z10) {
        super(tVar, j, timeUnit, i3);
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

    public void boundary(r0 r0Var) {
        this.queue.offer(r0Var);
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void cleanupResources() {
        this.timer.dispose();
        Nb.w wVar = this.worker;
        if (wVar != null) {
            wVar.dispose();
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void createFirstWindow() {
        if (this.downstreamCancelled.get()) {
            return;
        }
        this.emitted = 1L;
        this.windowCount.getAndIncrement();
        io.reactivex.rxjava3.subjects.k kVarV = io.reactivex.rxjava3.subjects.k.v(this.bufferSize, this);
        this.window = kVarV;
        C1880n c1880n = new C1880n(kVarV);
        this.downstream.onNext(c1880n);
        r0 r0Var = new r0(this, 1L);
        if (this.restartTimerOnMaxSize) {
            SequentialDisposable sequentialDisposable = this.timer;
            Nb.w wVar = this.worker;
            long j = this.timespan;
            sequentialDisposable.replace(wVar.c(r0Var, j, j, this.unit));
        } else {
            SequentialDisposable sequentialDisposable2 = this.timer;
            Nb.x xVar = this.scheduler;
            long j2 = this.timespan;
            sequentialDisposable2.replace(xVar.g(r0Var, j2, j2, this.unit));
        }
        if (c1880n.u()) {
            this.window.onComplete();
        }
    }

    public io.reactivex.rxjava3.subjects.k createNewWindow(io.reactivex.rxjava3.subjects.k kVar) {
        if (kVar != null) {
            kVar.onComplete();
            kVar = null;
        }
        if (this.downstreamCancelled.get()) {
            cleanupResources();
            return kVar;
        }
        long j = this.emitted + 1;
        this.emitted = j;
        this.windowCount.getAndIncrement();
        io.reactivex.rxjava3.subjects.k kVarV = io.reactivex.rxjava3.subjects.k.v(this.bufferSize, this);
        this.window = kVarV;
        C1880n c1880n = new C1880n(kVarV);
        this.downstream.onNext(c1880n);
        if (this.restartTimerOnMaxSize) {
            SequentialDisposable sequentialDisposable = this.timer;
            Nb.w wVar = this.worker;
            r0 r0Var = new r0(this, j);
            long j2 = this.timespan;
            sequentialDisposable.update(wVar.c(r0Var, j2, j2, this.unit));
        }
        if (c1880n.u()) {
            kVarV.onComplete();
        }
        return kVarV;
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        io.reactivex.rxjava3.operators.f fVar = this.queue;
        Nb.t tVar = this.downstream;
        io.reactivex.rxjava3.subjects.k kVarCreateNewWindow = this.window;
        int iAddAndGet = 1;
        while (true) {
            if (this.upstreamCancelled) {
                fVar.clear();
                kVarCreateNewWindow = null;
                this.window = null;
            } else {
                boolean z10 = this.done;
                Object objPoll = fVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    Throwable th = this.error;
                    if (th != null) {
                        if (kVarCreateNewWindow != null) {
                            kVarCreateNewWindow.onError(th);
                        }
                        tVar.onError(th);
                    } else {
                        if (kVarCreateNewWindow != null) {
                            kVarCreateNewWindow.onComplete();
                        }
                        tVar.onComplete();
                    }
                    cleanupResources();
                    this.upstreamCancelled = true;
                } else if (!z11) {
                    if (objPoll instanceof r0) {
                        if (((r0) objPoll).f32974b == this.emitted || !this.restartTimerOnMaxSize) {
                            this.count = 0L;
                            kVarCreateNewWindow = createNewWindow(kVarCreateNewWindow);
                        }
                    } else if (kVarCreateNewWindow != null) {
                        kVarCreateNewWindow.onNext(objPoll);
                        long j = this.count + 1;
                        if (j == this.maxSize) {
                            this.count = 0L;
                            kVarCreateNewWindow = createNewWindow(kVarCreateNewWindow);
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
