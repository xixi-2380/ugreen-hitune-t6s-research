package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableCombineLatest$LatestCoordinator<T, R> extends AtomicInteger implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 8567835998786448817L;
    int active;
    volatile boolean cancelled;
    final Ob.h combiner;
    int complete;
    final boolean delayError;
    volatile boolean done;
    final Nb.t downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    Object[] latest;
    final ObservableCombineLatest$CombinerObserver<T, R>[] observers;
    final io.reactivex.rxjava3.operators.h queue;

    public ObservableCombineLatest$LatestCoordinator(Nb.t tVar, Ob.h hVar, int i3, int i10, boolean z10) {
        this.downstream = tVar;
        this.combiner = hVar;
        this.delayError = z10;
        this.latest = new Object[i3];
        ObservableCombineLatest$CombinerObserver<T, R>[] observableCombineLatest$CombinerObserverArr = new ObservableCombineLatest$CombinerObserver[i3];
        for (int i11 = 0; i11 < i3; i11++) {
            observableCombineLatest$CombinerObserverArr[i11] = new ObservableCombineLatest$CombinerObserver<>(this, i11);
        }
        this.observers = observableCombineLatest$CombinerObserverArr;
        this.queue = new io.reactivex.rxjava3.operators.h(i10);
    }

    public void cancelSources() {
        for (ObservableCombineLatest$CombinerObserver<T, R> observableCombineLatest$CombinerObserver : this.observers) {
            observableCombineLatest$CombinerObserver.dispose();
        }
    }

    public void clear(io.reactivex.rxjava3.operators.h hVar) {
        synchronized (this) {
            this.latest = null;
        }
        hVar.clear();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        cancelSources();
        drain();
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        Nb.t tVar = this.downstream;
        boolean z10 = this.delayError;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (!z10 && this.errors.get() != null) {
                cancelSources();
                clear(hVar);
                this.errors.tryTerminateConsumer(tVar);
                return;
            }
            boolean z11 = this.done;
            Object[] objArr = (Object[]) hVar.poll();
            boolean z12 = objArr == null;
            if (z11 && z12) {
                clear(hVar);
                this.errors.tryTerminateConsumer(tVar);
                return;
            }
            if (z12) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                try {
                    Object objApply = this.combiner.apply(objArr);
                    Objects.requireNonNull(objApply, "The combiner returned a null value");
                    tVar.onNext(objApply);
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    this.errors.tryAddThrowableOrReport(th);
                    cancelSources();
                    clear(hVar);
                    this.errors.tryTerminateConsumer(tVar);
                    return;
                }
            }
        }
        clear(hVar);
        this.errors.tryTerminateAndReport();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001b A[Catch: all -> 0x0007, TryCatch #0 {all -> 0x0007, blocks: (B:3:0x0001, B:5:0x0005, B:9:0x0009, B:14:0x0013, B:17:0x001d, B:16:0x001b), top: B:24:0x0001 }] */
    public void innerComplete(int i3) {
        synchronized (this) {
            try {
                Object[] objArr = this.latest;
                if (objArr == null) {
                    return;
                }
                boolean z10 = objArr[i3] == null;
                if (z10) {
                    this.done = true;
                } else {
                    int i10 = this.complete + 1;
                    this.complete = i10;
                    if (i10 == objArr.length) {
                        this.done = true;
                    }
                }
                if (z10) {
                    cancelSources();
                }
                drain();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0027 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:7:0x000e, B:9:0x0012, B:13:0x0016, B:18:0x001f, B:21:0x0029, B:20:0x0027), top: B:29:0x000e }] */
    public void innerError(int i3, Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            boolean z10 = true;
            if (this.delayError) {
                synchronized (this) {
                    try {
                        Object[] objArr = this.latest;
                        if (objArr == null) {
                            return;
                        }
                        boolean z11 = objArr[i3] == null;
                        if (z11) {
                            this.done = true;
                        } else {
                            int i10 = this.complete + 1;
                            this.complete = i10;
                            if (i10 == objArr.length) {
                                this.done = true;
                            }
                        }
                        z10 = z11;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z10) {
                cancelSources();
            }
            drain();
        }
    }

    public void innerNext(int i3, T t3) {
        boolean z10;
        synchronized (this) {
            try {
                Object[] objArr = this.latest;
                if (objArr == null) {
                    return;
                }
                Object obj = objArr[i3];
                int i10 = this.active;
                if (obj == null) {
                    i10++;
                    this.active = i10;
                }
                objArr[i3] = t3;
                if (i10 == objArr.length) {
                    this.queue.offer(objArr.clone());
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    drain();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    public void subscribe(Nb.r[] rVarArr) {
        ObservableCombineLatest$CombinerObserver<T, R>[] observableCombineLatest$CombinerObserverArr = this.observers;
        int length = observableCombineLatest$CombinerObserverArr.length;
        this.downstream.onSubscribe(this);
        for (int i3 = 0; i3 < length && !this.done && !this.cancelled; i3++) {
            rVarArr[i3].subscribe(observableCombineLatest$CombinerObserverArr[i3]);
        }
    }
}
