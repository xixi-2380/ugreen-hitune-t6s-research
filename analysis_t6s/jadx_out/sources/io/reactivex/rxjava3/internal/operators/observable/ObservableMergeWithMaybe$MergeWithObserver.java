package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableMergeWithMaybe$MergeWithObserver<T> extends AtomicInteger implements Nb.t, io.reactivex.rxjava3.disposables.b {
    static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
    static final int OTHER_STATE_HAS_VALUE = 1;
    private static final long serialVersionUID = -4592979584110982903L;
    volatile boolean disposed;
    final Nb.t downstream;
    volatile boolean mainDone;
    volatile int otherState;
    volatile io.reactivex.rxjava3.operators.f queue;
    T singleItem;
    final AtomicReference<io.reactivex.rxjava3.disposables.b> mainDisposable = new AtomicReference<>();
    final OtherObserver<T> otherObserver = new OtherObserver<>(this);
    final AtomicThrowable errors = new AtomicThrowable();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class OtherObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.l {
        private static final long serialVersionUID = -2935427570954647017L;
        final ObservableMergeWithMaybe$MergeWithObserver<T> parent;

        public OtherObserver(ObservableMergeWithMaybe$MergeWithObserver<T> observableMergeWithMaybe$MergeWithObserver) {
            this.parent = observableMergeWithMaybe$MergeWithObserver;
        }

        @Override // Nb.l
        public void onComplete() {
            this.parent.otherComplete();
        }

        @Override // Nb.l, Nb.A
        public void onError(Throwable th) {
            this.parent.otherError(th);
        }

        @Override // Nb.l, Nb.A
        public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // Nb.l, Nb.A
        public void onSuccess(T t3) {
            this.parent.otherSuccess(t3);
        }
    }

    public ObservableMergeWithMaybe$MergeWithObserver(Nb.t tVar) {
        this.downstream = tVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.disposed = true;
        DisposableHelper.dispose(this.mainDisposable);
        DisposableHelper.dispose(this.otherObserver);
        this.errors.tryTerminateAndReport();
        if (getAndIncrement() == 0) {
            this.queue = null;
            this.singleItem = null;
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        Nb.t tVar = this.downstream;
        int iAddAndGet = 1;
        while (!this.disposed) {
            if (this.errors.get() != null) {
                this.singleItem = null;
                this.queue = null;
                this.errors.tryTerminateConsumer(tVar);
                return;
            }
            int i3 = this.otherState;
            if (i3 == 1) {
                T t3 = this.singleItem;
                this.singleItem = null;
                this.otherState = 2;
                tVar.onNext(t3);
                i3 = 2;
            }
            boolean z10 = this.mainDone;
            io.reactivex.rxjava3.operators.f fVar = this.queue;
            Object objPoll = fVar != null ? fVar.poll() : null;
            boolean z11 = objPoll == null;
            if (z10 && z11 && i3 == 2) {
                this.queue = null;
                tVar.onComplete();
                return;
            } else if (z11) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                tVar.onNext(objPoll);
            }
        }
        this.singleItem = null;
        this.queue = null;
    }

    public io.reactivex.rxjava3.operators.f getOrCreateQueue() {
        io.reactivex.rxjava3.operators.f fVar = this.queue;
        if (fVar != null) {
            return fVar;
        }
        io.reactivex.rxjava3.operators.h hVar = new io.reactivex.rxjava3.operators.h(Nb.g.f3826a);
        this.queue = hVar;
        return hVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.mainDisposable.get());
    }

    @Override // Nb.t
    public void onComplete() {
        this.mainDone = true;
        drain();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            DisposableHelper.dispose(this.otherObserver);
            drain();
        }
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (compareAndSet(0, 1)) {
            this.downstream.onNext(t3);
            if (decrementAndGet() == 0) {
                return;
            }
        } else {
            getOrCreateQueue().offer(t3);
            if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this.mainDisposable, bVar);
    }

    public void otherComplete() {
        this.otherState = 2;
        drain();
    }

    public void otherError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            DisposableHelper.dispose(this.mainDisposable);
            drain();
        }
    }

    public void otherSuccess(T t3) {
        if (compareAndSet(0, 1)) {
            this.downstream.onNext(t3);
            this.otherState = 2;
        } else {
            this.singleItem = t3;
            this.otherState = 1;
            if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }
}
