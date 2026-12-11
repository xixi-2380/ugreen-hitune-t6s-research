package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableWindowBoundary$WindowBoundaryMainObserver<T, B> extends AtomicInteger implements Nb.t, io.reactivex.rxjava3.disposables.b, Runnable {
    static final Object NEXT_WINDOW = new Object();
    private static final long serialVersionUID = 2233020065421370272L;
    final int capacityHint;
    volatile boolean done;
    final Nb.t downstream;
    io.reactivex.rxjava3.subjects.k window;
    final o0 boundaryObserver = new o0(this);
    final AtomicReference<io.reactivex.rxjava3.disposables.b> upstream = new AtomicReference<>();
    final AtomicInteger windows = new AtomicInteger(1);
    final io.reactivex.rxjava3.internal.queue.a queue = new io.reactivex.rxjava3.internal.queue.a();
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicBoolean stopWindows = new AtomicBoolean();

    public ObservableWindowBoundary$WindowBoundaryMainObserver(Nb.t tVar, int i3) {
        this.downstream = tVar;
        this.capacityHint = i3;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.stopWindows.compareAndSet(false, true)) {
            this.boundaryObserver.dispose();
            if (this.windows.decrementAndGet() == 0) {
                DisposableHelper.dispose(this.upstream);
            }
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        Nb.t tVar = this.downstream;
        io.reactivex.rxjava3.internal.queue.a aVar = this.queue;
        AtomicThrowable atomicThrowable = this.errors;
        int iAddAndGet = 1;
        while (this.windows.get() != 0) {
            io.reactivex.rxjava3.subjects.k kVar = this.window;
            boolean z10 = this.done;
            if (z10 && atomicThrowable.get() != null) {
                aVar.clear();
                Throwable thTerminate = atomicThrowable.terminate();
                if (kVar != null) {
                    this.window = null;
                    kVar.onError(thTerminate);
                }
                tVar.onError(thTerminate);
                return;
            }
            Object objPoll = aVar.poll();
            boolean z11 = objPoll == null;
            if (z10 && z11) {
                Throwable thTerminate2 = atomicThrowable.terminate();
                if (thTerminate2 == null) {
                    if (kVar != null) {
                        this.window = null;
                        kVar.onComplete();
                    }
                    tVar.onComplete();
                    return;
                }
                if (kVar != null) {
                    this.window = null;
                    kVar.onError(thTerminate2);
                }
                tVar.onError(thTerminate2);
                return;
            }
            if (z11) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else if (objPoll != NEXT_WINDOW) {
                kVar.onNext(objPoll);
            } else {
                if (kVar != null) {
                    this.window = null;
                    kVar.onComplete();
                }
                if (!this.stopWindows.get()) {
                    io.reactivex.rxjava3.subjects.k kVarV = io.reactivex.rxjava3.subjects.k.v(this.capacityHint, this);
                    this.window = kVarV;
                    this.windows.getAndIncrement();
                    C1880n c1880n = new C1880n(kVarV);
                    tVar.onNext(c1880n);
                    if (c1880n.u()) {
                        kVarV.onComplete();
                    }
                }
            }
        }
        aVar.clear();
        this.window = null;
    }

    public void innerComplete() {
        DisposableHelper.dispose(this.upstream);
        this.done = true;
        drain();
    }

    public void innerError(Throwable th) {
        DisposableHelper.dispose(this.upstream);
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.done = true;
            drain();
        }
    }

    public void innerNext() {
        this.queue.offer(NEXT_WINDOW);
        drain();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.stopWindows.get();
    }

    @Override // Nb.t
    public void onComplete() {
        this.boundaryObserver.dispose();
        this.done = true;
        drain();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        this.boundaryObserver.dispose();
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.done = true;
            drain();
        }
    }

    @Override // Nb.t
    public void onNext(T t3) {
        this.queue.offer(t3);
        drain();
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.setOnce(this.upstream, bVar)) {
            innerNext();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.windows.decrementAndGet() == 0) {
            DisposableHelper.dispose(this.upstream);
        }
    }
}
