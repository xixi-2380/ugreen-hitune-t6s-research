package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableCreate$SerializedEmitter<T> extends AtomicInteger implements Nb.p {
    private static final long serialVersionUID = 4883307006032401862L;
    volatile boolean done;
    final Nb.p emitter;
    final AtomicThrowable errors = new AtomicThrowable();
    final io.reactivex.rxjava3.operators.h queue = new io.reactivex.rxjava3.operators.h(16);

    public ObservableCreate$SerializedEmitter(Nb.p pVar) {
        this.emitter = pVar;
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        Nb.p pVar = this.emitter;
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        AtomicThrowable atomicThrowable = this.errors;
        int iAddAndGet = 1;
        while (!pVar.isDisposed()) {
            if (atomicThrowable.get() != null) {
                hVar.clear();
                atomicThrowable.tryTerminateConsumer(pVar);
                return;
            }
            boolean z10 = this.done;
            Object objPoll = hVar.poll();
            boolean z11 = objPoll == null;
            if (z10 && z11) {
                pVar.onComplete();
                return;
            } else if (z11) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                pVar.onNext(objPoll);
            }
        }
        hVar.clear();
    }

    @Override // Nb.p, io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.emitter.isDisposed();
    }

    @Override // Nb.f
    public void onComplete() {
        if (this.done || this.emitter.isDisposed()) {
            return;
        }
        this.done = true;
        drain();
    }

    @Override // Nb.f
    public void onError(Throwable th) {
        if (tryOnError(th)) {
            return;
        }
        com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
    }

    @Override // Nb.f
    public void onNext(T t3) {
        if (this.done || this.emitter.isDisposed()) {
            return;
        }
        if (t3 == null) {
            onError(io.reactivex.rxjava3.internal.util.d.b("onNext called with a null value."));
            return;
        }
        if (get() == 0 && compareAndSet(0, 1)) {
            this.emitter.onNext(t3);
            if (decrementAndGet() == 0) {
                return;
            }
        } else {
            io.reactivex.rxjava3.operators.h hVar = this.queue;
            synchronized (hVar) {
                hVar.offer(t3);
            }
            if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }

    @Override // Nb.p
    public void setCancellable(Ob.f fVar) {
        this.emitter.setCancellable(fVar);
    }

    @Override // Nb.p
    public void setDisposable(io.reactivex.rxjava3.disposables.b bVar) {
        this.emitter.setDisposable(bVar);
    }

    @Override // java.util.concurrent.atomic.AtomicInteger
    public String toString() {
        return this.emitter.toString();
    }

    @Override // Nb.p
    public boolean tryOnError(Throwable th) {
        if (!this.done && !this.emitter.isDisposed()) {
            if (th == null) {
                th = io.reactivex.rxjava3.internal.util.d.b("onError called with a null Throwable.");
            }
            if (this.errors.tryAddThrowable(th)) {
                this.done = true;
                drain();
                return true;
            }
        }
        return false;
    }

    public Nb.p serialize() {
        return this;
    }
}
