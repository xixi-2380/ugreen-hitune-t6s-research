package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableSwitchMap$SwitchMapObserver<T, R> extends AtomicInteger implements Nb.t, io.reactivex.rxjava3.disposables.b {
    static final ObservableSwitchMap$SwitchMapInnerObserver<Object, Object> CANCELLED;
    private static final long serialVersionUID = -3491074160481096299L;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final Nb.t downstream;
    final Ob.h mapper;
    volatile long unique;
    io.reactivex.rxjava3.disposables.b upstream;
    final AtomicReference<ObservableSwitchMap$SwitchMapInnerObserver<T, R>> active = new AtomicReference<>();
    final AtomicThrowable errors = new AtomicThrowable();

    static {
        ObservableSwitchMap$SwitchMapInnerObserver<Object, Object> observableSwitchMap$SwitchMapInnerObserver = new ObservableSwitchMap$SwitchMapInnerObserver<>(null, -1L, 1);
        CANCELLED = observableSwitchMap$SwitchMapInnerObserver;
        observableSwitchMap$SwitchMapInnerObserver.cancel();
    }

    public ObservableSwitchMap$SwitchMapObserver(Nb.t tVar, Ob.h hVar, int i3, boolean z10) {
        this.downstream = tVar;
        this.mapper = hVar;
        this.bufferSize = i3;
        this.delayErrors = z10;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
        disposeInner();
        this.errors.tryTerminateAndReport();
    }

    public void disposeInner() {
        ObservableSwitchMap$SwitchMapInnerObserver<T, R> andSet = this.active.getAndSet((ObservableSwitchMap$SwitchMapInnerObserver<T, R>) CANCELLED);
        if (andSet != null) {
            andSet.cancel();
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0010 A[SYNTHETIC] */
    public void drain() {
        io.reactivex.rxjava3.operators.g gVar;
        Object objPoll;
        if (getAndIncrement() != 0) {
            return;
        }
        Nb.t tVar = this.downstream;
        AtomicReference<ObservableSwitchMap$SwitchMapInnerObserver<T, R>> atomicReference = this.active;
        boolean z10 = this.delayErrors;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (this.done) {
                boolean z11 = atomicReference.get() == null;
                if (z10) {
                    if (z11) {
                        Throwable th = this.errors.get();
                        if (th != null) {
                            tVar.onError(th);
                            return;
                        } else {
                            tVar.onComplete();
                            return;
                        }
                    }
                } else if (this.errors.get() != null) {
                    this.errors.tryTerminateConsumer(tVar);
                    return;
                } else if (z11) {
                    tVar.onComplete();
                    return;
                }
            }
            ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver = atomicReference.get();
            if (observableSwitchMap$SwitchMapInnerObserver != null && (gVar = observableSwitchMap$SwitchMapInnerObserver.queue) != null) {
                boolean z12 = false;
                while (!this.cancelled) {
                    if (observableSwitchMap$SwitchMapInnerObserver == atomicReference.get()) {
                        if (!z10 && this.errors.get() != null) {
                            this.errors.tryTerminateConsumer(tVar);
                            return;
                        }
                        boolean z13 = observableSwitchMap$SwitchMapInnerObserver.done;
                        try {
                            objPoll = gVar.poll();
                        } catch (Throwable th2) {
                            com.facebook.imagepipeline.nativecode.b.j0(th2);
                            this.errors.tryAddThrowableOrReport(th2);
                            while (!atomicReference.compareAndSet(observableSwitchMap$SwitchMapInnerObserver, null) && atomicReference.get() == observableSwitchMap$SwitchMapInnerObserver) {
                            }
                            if (z10) {
                                observableSwitchMap$SwitchMapInnerObserver.cancel();
                            } else {
                                disposeInner();
                                this.upstream.dispose();
                                this.done = true;
                            }
                            z12 = true;
                            objPoll = null;
                        }
                        boolean z14 = objPoll == null;
                        if (z13 && z14) {
                            while (!atomicReference.compareAndSet(observableSwitchMap$SwitchMapInnerObserver, null) && atomicReference.get() == observableSwitchMap$SwitchMapInnerObserver) {
                            }
                        } else if (!z14) {
                            tVar.onNext(objPoll);
                        }
                        if (z12) {
                            continue;
                        }
                    }
                    z12 = true;
                    if (z12) {
                        continue;
                    }
                }
                return;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public void innerError(ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver, Throwable th) {
        if (observableSwitchMap$SwitchMapInnerObserver.index != this.unique || !this.errors.tryAddThrowable(th)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        if (!this.delayErrors) {
            this.upstream.dispose();
            this.done = true;
        }
        observableSwitchMap$SwitchMapInnerObserver.done = true;
        drain();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // Nb.t
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        drain();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        if (this.done || !this.errors.tryAddThrowable(th)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        if (!this.delayErrors) {
            disposeInner();
        }
        this.done = true;
        drain();
    }

    @Override // Nb.t
    public void onNext(T t3) {
        long j = this.unique + 1;
        this.unique = j;
        ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver = this.active.get();
        if (observableSwitchMap$SwitchMapInnerObserver != null) {
            observableSwitchMap$SwitchMapInnerObserver.cancel();
        }
        try {
            Object objApply = this.mapper.apply(t3);
            Objects.requireNonNull(objApply, "The ObservableSource returned is null");
            Nb.r rVar = (Nb.r) objApply;
            ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver2 = new ObservableSwitchMap$SwitchMapInnerObserver<>(this, j, this.bufferSize);
            while (true) {
                ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver3 = this.active.get();
                if (observableSwitchMap$SwitchMapInnerObserver3 == CANCELLED) {
                    return;
                }
                AtomicReference<ObservableSwitchMap$SwitchMapInnerObserver<T, R>> atomicReference = this.active;
                do {
                    if (atomicReference.compareAndSet(observableSwitchMap$SwitchMapInnerObserver3, observableSwitchMap$SwitchMapInnerObserver2)) {
                        rVar.subscribe(observableSwitchMap$SwitchMapInnerObserver2);
                        return;
                    }
                } while (atomicReference.get() == observableSwitchMap$SwitchMapInnerObserver3);
            }
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.upstream.dispose();
            onError(th);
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
