package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.InnerQueuedObserver;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableConcatMapEager$ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements Nb.t, io.reactivex.rxjava3.disposables.b, io.reactivex.rxjava3.internal.observers.f {
    private static final long serialVersionUID = 8080567949447303262L;
    int activeCount;
    volatile boolean cancelled;
    InnerQueuedObserver<R> current;
    volatile boolean done;
    final Nb.t downstream;
    final ErrorMode errorMode;
    final Ob.h mapper;
    final int maxConcurrency;
    final int prefetch;
    io.reactivex.rxjava3.operators.g queue;
    int sourceMode;
    io.reactivex.rxjava3.disposables.b upstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final ArrayDeque<InnerQueuedObserver<R>> observers = new ArrayDeque<>();

    public ObservableConcatMapEager$ConcatMapEagerMainObserver(Nb.t tVar, Ob.h hVar, int i3, int i10, ErrorMode errorMode) {
        this.downstream = tVar;
        this.mapper = hVar;
        this.maxConcurrency = i3;
        this.prefetch = i10;
        this.errorMode = errorMode;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
        this.errors.tryTerminateAndReport();
        drainAndDispose();
    }

    public void disposeAll() {
        InnerQueuedObserver<R> innerQueuedObserver = this.current;
        if (innerQueuedObserver != null) {
            innerQueuedObserver.dispose();
        }
        while (true) {
            InnerQueuedObserver<R> innerQueuedObserverPoll = this.observers.poll();
            if (innerQueuedObserverPoll == null) {
                return;
            } else {
                innerQueuedObserverPoll.dispose();
            }
        }
    }

    @Override // io.reactivex.rxjava3.internal.observers.f
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        io.reactivex.rxjava3.operators.g gVar = this.queue;
        ArrayDeque<InnerQueuedObserver<R>> arrayDeque = this.observers;
        Nb.t tVar = this.downstream;
        ErrorMode errorMode = this.errorMode;
        int iAddAndGet = 1;
        while (true) {
            int i3 = this.activeCount;
            while (i3 != this.maxConcurrency) {
                if (this.cancelled) {
                    gVar.clear();
                    disposeAll();
                    return;
                }
                if (errorMode == ErrorMode.IMMEDIATE && this.errors.get() != null) {
                    gVar.clear();
                    disposeAll();
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                try {
                    Object objPoll = gVar.poll();
                    if (objPoll == null) {
                        break;
                    }
                    Object objApply = this.mapper.apply(objPoll);
                    Objects.requireNonNull(objApply, "The mapper returned a null ObservableSource");
                    Nb.r rVar = (Nb.r) objApply;
                    InnerQueuedObserver<R> innerQueuedObserver = new InnerQueuedObserver<>(this, this.prefetch);
                    arrayDeque.offer(innerQueuedObserver);
                    rVar.subscribe(innerQueuedObserver);
                    i3++;
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    this.upstream.dispose();
                    gVar.clear();
                    disposeAll();
                    this.errors.tryAddThrowableOrReport(th);
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
            }
            this.activeCount = i3;
            if (this.cancelled) {
                gVar.clear();
                disposeAll();
                return;
            }
            if (errorMode == ErrorMode.IMMEDIATE && this.errors.get() != null) {
                gVar.clear();
                disposeAll();
                this.errors.tryTerminateConsumer(this.downstream);
                return;
            }
            InnerQueuedObserver<R> innerQueuedObserver2 = this.current;
            if (innerQueuedObserver2 == null) {
                if (errorMode == ErrorMode.BOUNDARY && this.errors.get() != null) {
                    gVar.clear();
                    disposeAll();
                    this.errors.tryTerminateConsumer(tVar);
                    return;
                }
                boolean z10 = this.done;
                InnerQueuedObserver<R> innerQueuedObserverPoll = arrayDeque.poll();
                boolean z11 = innerQueuedObserverPoll == null;
                if (z10 && z11) {
                    if (this.errors.get() == null) {
                        tVar.onComplete();
                        return;
                    }
                    gVar.clear();
                    disposeAll();
                    this.errors.tryTerminateConsumer(tVar);
                    return;
                }
                if (!z11) {
                    this.current = innerQueuedObserverPoll;
                }
                innerQueuedObserver2 = innerQueuedObserverPoll;
            }
            if (innerQueuedObserver2 != null) {
                io.reactivex.rxjava3.operators.g gVarQueue = innerQueuedObserver2.queue();
                while (true) {
                    if (this.cancelled) {
                        gVar.clear();
                        disposeAll();
                        return;
                    }
                    boolean zIsDone = innerQueuedObserver2.isDone();
                    if (errorMode == ErrorMode.IMMEDIATE && this.errors.get() != null) {
                        gVar.clear();
                        disposeAll();
                        this.errors.tryTerminateConsumer(tVar);
                        return;
                    }
                    try {
                        Object objPoll2 = gVarQueue.poll();
                        boolean z12 = objPoll2 == null;
                        if (zIsDone && z12) {
                            this.current = null;
                            this.activeCount--;
                        } else if (!z12) {
                            tVar.onNext(objPoll2);
                        }
                    } catch (Throwable th2) {
                        com.facebook.imagepipeline.nativecode.b.j0(th2);
                        this.errors.tryAddThrowableOrReport(th2);
                        this.current = null;
                        this.activeCount--;
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public void drainAndDispose() {
        if (getAndIncrement() == 0) {
            do {
                this.queue.clear();
                disposeAll();
            } while (decrementAndGet() != 0);
        }
    }

    @Override // io.reactivex.rxjava3.internal.observers.f
    public void innerComplete(InnerQueuedObserver<R> innerQueuedObserver) {
        innerQueuedObserver.setDone();
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.observers.f
    public void innerError(InnerQueuedObserver<R> innerQueuedObserver, Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (this.errorMode == ErrorMode.IMMEDIATE) {
                this.upstream.dispose();
            }
            innerQueuedObserver.setDone();
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.internal.observers.f
    public void innerNext(InnerQueuedObserver<R> innerQueuedObserver, R r3) {
        innerQueuedObserver.queue().offer(r3);
        drain();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // Nb.t
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.done = true;
            drain();
        }
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (this.sourceMode == 0) {
            this.queue.offer(t3);
        }
        drain();
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            if (bVar instanceof io.reactivex.rxjava3.operators.b) {
                io.reactivex.rxjava3.operators.b bVar2 = (io.reactivex.rxjava3.operators.b) bVar;
                int iRequestFusion = bVar2.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = bVar2;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = bVar2;
                    this.downstream.onSubscribe(this);
                    return;
                }
            }
            this.queue = new io.reactivex.rxjava3.operators.h(this.prefetch);
            this.downstream.onSubscribe(this);
        }
    }
}
