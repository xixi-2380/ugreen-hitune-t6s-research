package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableFlatMap$MergeObserver<T, U> extends AtomicInteger implements io.reactivex.rxjava3.disposables.b, Nb.t {
    private static final long serialVersionUID = -2117620485640801370L;
    final int bufferSize;
    final boolean delayErrors;
    volatile boolean disposed;
    volatile boolean done;
    final Nb.t downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    int lastIndex;
    final Ob.h mapper;
    final int maxConcurrency;
    final AtomicReference<ObservableFlatMap$InnerObserver<?, ?>[]> observers;
    volatile io.reactivex.rxjava3.operators.f queue;
    Queue<Nb.r> sources;
    long uniqueId;
    io.reactivex.rxjava3.disposables.b upstream;
    int wip;
    static final ObservableFlatMap$InnerObserver<?, ?>[] EMPTY = new ObservableFlatMap$InnerObserver[0];
    static final ObservableFlatMap$InnerObserver<?, ?>[] CANCELLED = new ObservableFlatMap$InnerObserver[0];

    public ObservableFlatMap$MergeObserver(Nb.t tVar, Ob.h hVar, boolean z10, int i3, int i10) {
        this.downstream = tVar;
        this.mapper = hVar;
        this.delayErrors = z10;
        this.maxConcurrency = i3;
        this.bufferSize = i10;
        if (i3 != Integer.MAX_VALUE) {
            this.sources = new ArrayDeque(i3);
        }
        this.observers = new AtomicReference<>(EMPTY);
    }

    public boolean addInner(ObservableFlatMap$InnerObserver<T, U> observableFlatMap$InnerObserver) {
        while (true) {
            ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr = this.observers.get();
            if (observableFlatMap$InnerObserverArr == CANCELLED) {
                observableFlatMap$InnerObserver.dispose();
                return false;
            }
            int length = observableFlatMap$InnerObserverArr.length;
            ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr2 = new ObservableFlatMap$InnerObserver[length + 1];
            System.arraycopy(observableFlatMap$InnerObserverArr, 0, observableFlatMap$InnerObserverArr2, 0, length);
            observableFlatMap$InnerObserverArr2[length] = observableFlatMap$InnerObserver;
            AtomicReference<ObservableFlatMap$InnerObserver<?, ?>[]> atomicReference = this.observers;
            while (!atomicReference.compareAndSet(observableFlatMap$InnerObserverArr, (ObservableFlatMap$InnerObserver<?, ?>[]) observableFlatMap$InnerObserverArr2)) {
                if (atomicReference.get() != observableFlatMap$InnerObserverArr) {
                }
            }
            return true;
        }
    }

    public boolean checkTerminate() {
        if (this.disposed) {
            return true;
        }
        Throwable th = this.errors.get();
        if (this.delayErrors || th == null) {
            return false;
        }
        disposeAll();
        this.errors.tryTerminateConsumer(this.downstream);
        return true;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.disposed = true;
        if (disposeAll()) {
            this.errors.tryTerminateAndReport();
        }
    }

    public boolean disposeAll() {
        this.upstream.dispose();
        AtomicReference<ObservableFlatMap$InnerObserver<?, ?>[]> atomicReference = this.observers;
        ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr = CANCELLED;
        ObservableFlatMap$InnerObserver<?, ?>[] andSet = atomicReference.getAndSet(observableFlatMap$InnerObserverArr);
        if (andSet == observableFlatMap$InnerObserverArr) {
            return false;
        }
        for (ObservableFlatMap$InnerObserver<?, ?> observableFlatMap$InnerObserver : andSet) {
            observableFlatMap$InnerObserver.dispose();
        }
        return true;
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c6 A[PHI: r4
  0x00c6: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:57:0x00ac, B:66:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public void drainLoop() {
        int size;
        boolean z10;
        Nb.t tVar = this.downstream;
        int iAddAndGet = 1;
        while (!checkTerminate()) {
            io.reactivex.rxjava3.operators.f fVar = this.queue;
            int i3 = 0;
            if (fVar != null) {
                while (!checkTerminate()) {
                    Object objPoll = fVar.poll();
                    if (objPoll != null) {
                        tVar.onNext(objPoll);
                        i3++;
                    }
                }
                return;
            }
            if (i3 == 0) {
                boolean z11 = this.done;
                io.reactivex.rxjava3.operators.f fVar2 = this.queue;
                ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr = this.observers.get();
                int length = observableFlatMap$InnerObserverArr.length;
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        size = this.sources.size();
                    }
                } else {
                    size = 0;
                }
                if (z11 && ((fVar2 == null || fVar2.isEmpty()) && length == 0 && size == 0)) {
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                if (length != 0) {
                    int iMin = Math.min(length - 1, this.lastIndex);
                    for (int i10 = 0; i10 < length; i10++) {
                        if (checkTerminate()) {
                            return;
                        }
                        ObservableFlatMap$InnerObserver<T, U> observableFlatMap$InnerObserver = observableFlatMap$InnerObserverArr[iMin];
                        io.reactivex.rxjava3.operators.g gVar = observableFlatMap$InnerObserver.queue;
                        if (gVar != null) {
                            do {
                                try {
                                    Object objPoll2 = gVar.poll();
                                    if (objPoll2 == null) {
                                        z10 = observableFlatMap$InnerObserver.done;
                                        io.reactivex.rxjava3.operators.g gVar2 = observableFlatMap$InnerObserver.queue;
                                        if (z10 && (gVar2 == null || gVar2.isEmpty())) {
                                            removeInner(observableFlatMap$InnerObserver);
                                            i3++;
                                        }
                                        iMin++;
                                        if (iMin == length) {
                                            iMin = 0;
                                        }
                                    } else {
                                        tVar.onNext(objPoll2);
                                    }
                                } catch (Throwable th) {
                                    com.facebook.imagepipeline.nativecode.b.j0(th);
                                    observableFlatMap$InnerObserver.dispose();
                                    this.errors.tryAddThrowableOrReport(th);
                                    if (checkTerminate()) {
                                        return;
                                    }
                                    removeInner(observableFlatMap$InnerObserver);
                                    i3++;
                                    iMin++;
                                    if (iMin == length) {
                                    }
                                }
                            } while (!checkTerminate());
                            return;
                        }
                        z10 = observableFlatMap$InnerObserver.done;
                        io.reactivex.rxjava3.operators.g gVar3 = observableFlatMap$InnerObserver.queue;
                        if (z10) {
                            removeInner(observableFlatMap$InnerObserver);
                            i3++;
                        }
                        iMin++;
                        if (iMin == length) {
                            iMin = 0;
                        }
                    }
                    this.lastIndex = iMin;
                }
                if (i3 == 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                    subscribeMore(i3);
                }
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                subscribeMore(i3);
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.disposed;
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
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else if (this.errors.tryAddThrowableOrReport(th)) {
            this.done = true;
            drain();
        }
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        try {
            Object objApply = this.mapper.apply(t3);
            Objects.requireNonNull(objApply, "The mapper returned a null ObservableSource");
            Nb.r rVar = (Nb.r) objApply;
            if (this.maxConcurrency != Integer.MAX_VALUE) {
                synchronized (this) {
                    try {
                        int i3 = this.wip;
                        if (i3 == this.maxConcurrency) {
                            this.sources.offer(rVar);
                            return;
                        }
                        this.wip = i3 + 1;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            subscribeInner(rVar);
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            this.upstream.dispose();
            onError(th2);
        }
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void removeInner(ObservableFlatMap$InnerObserver<T, U> observableFlatMap$InnerObserver) {
        ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr;
        while (true) {
            ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr2 = this.observers.get();
            int length = observableFlatMap$InnerObserverArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (observableFlatMap$InnerObserverArr2[i3] == observableFlatMap$InnerObserver) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                observableFlatMap$InnerObserverArr = EMPTY;
            } else {
                ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr3 = new ObservableFlatMap$InnerObserver[length - 1];
                System.arraycopy(observableFlatMap$InnerObserverArr2, 0, observableFlatMap$InnerObserverArr3, 0, i3);
                System.arraycopy(observableFlatMap$InnerObserverArr2, i3 + 1, observableFlatMap$InnerObserverArr3, i3, (length - i3) - 1);
                observableFlatMap$InnerObserverArr = observableFlatMap$InnerObserverArr3;
            }
            AtomicReference<ObservableFlatMap$InnerObserver<?, ?>[]> atomicReference = this.observers;
            while (!atomicReference.compareAndSet(observableFlatMap$InnerObserverArr2, observableFlatMap$InnerObserverArr)) {
                if (atomicReference.get() != observableFlatMap$InnerObserverArr2) {
                }
            }
            return;
        }
    }

    public void subscribeInner(Nb.r rVar) {
        boolean z10;
        while (rVar instanceof Ob.j) {
            if (!tryEmitScalar((Ob.j) rVar) || this.maxConcurrency == Integer.MAX_VALUE) {
                return;
            }
            synchronized (this) {
                try {
                    rVar = this.sources.poll();
                    if (rVar == null) {
                        z10 = true;
                        this.wip--;
                    } else {
                        z10 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z10) {
                drain();
                return;
            }
        }
        long j = this.uniqueId;
        this.uniqueId = 1 + j;
        ObservableFlatMap$InnerObserver<T, U> observableFlatMap$InnerObserver = new ObservableFlatMap$InnerObserver<>(this, j);
        if (addInner(observableFlatMap$InnerObserver)) {
            rVar.subscribe(observableFlatMap$InnerObserver);
        }
    }

    public void subscribeMore(int i3) {
        while (true) {
            int i10 = i3 - 1;
            if (i3 == 0) {
                return;
            }
            synchronized (this) {
                try {
                    Nb.r rVarPoll = this.sources.poll();
                    if (rVarPoll == null) {
                        this.wip--;
                    } else {
                        subscribeInner(rVarPoll);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i3 = i10;
        }
    }

    public void tryEmit(U u3, ObservableFlatMap$InnerObserver<T, U> observableFlatMap$InnerObserver) {
        if (get() == 0 && compareAndSet(0, 1)) {
            this.downstream.onNext(u3);
            if (decrementAndGet() == 0) {
                return;
            }
        } else {
            io.reactivex.rxjava3.operators.g hVar = observableFlatMap$InnerObserver.queue;
            if (hVar == null) {
                hVar = new io.reactivex.rxjava3.operators.h(this.bufferSize);
                observableFlatMap$InnerObserver.queue = hVar;
            }
            hVar.offer(u3);
            if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (decrementAndGet() == 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean tryEmitScalar(Ob.j r5) {
        /*
            r4 = this;
            r0 = 1
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L4b
            if (r5 != 0) goto L8
            goto L20
        L8:
            int r1 = r4.get()
            r2 = 0
            if (r1 != 0) goto L21
            boolean r1 = r4.compareAndSet(r2, r0)
            if (r1 == 0) goto L21
            Nb.t r1 = r4.downstream
            r1.onNext(r5)
            int r5 = r4.decrementAndGet()
            if (r5 != 0) goto L47
        L20:
            return r0
        L21:
            io.reactivex.rxjava3.operators.f r1 = r4.queue
            if (r1 != 0) goto L3d
            int r1 = r4.maxConcurrency
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r3) goto L34
            io.reactivex.rxjava3.operators.h r1 = new io.reactivex.rxjava3.operators.h
            int r3 = r4.bufferSize
            r1.<init>(r3)
            goto L3b
        L34:
            io.reactivex.rxjava3.operators.SpscArrayQueue r1 = new io.reactivex.rxjava3.operators.SpscArrayQueue
            int r3 = r4.maxConcurrency
            r1.<init>(r3)
        L3b:
            r4.queue = r1
        L3d:
            r1.offer(r5)
            int r5 = r4.getAndIncrement()
            if (r5 == 0) goto L47
            return r2
        L47:
            r4.drainLoop()
            return r0
        L4b:
            r5 = move-exception
            com.facebook.imagepipeline.nativecode.b.j0(r5)
            io.reactivex.rxjava3.internal.util.AtomicThrowable r1 = r4.errors
            r1.tryAddThrowableOrReport(r5)
            r4.drain()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.observable.ObservableFlatMap$MergeObserver.tryEmitScalar(Ob.j):boolean");
    }
}
