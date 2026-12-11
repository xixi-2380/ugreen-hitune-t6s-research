package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableFlatMapMaybe$FlatMapMaybeSubscriber<T, R> extends AtomicInteger implements Nb.i, Ae.d {
    private static final long serialVersionUID = 8600231336733376951L;
    volatile boolean cancelled;
    final boolean delayErrors;
    final Ae.c downstream;
    final Ob.h mapper;
    final int maxConcurrency;
    Ae.d upstream;
    final AtomicLong requested = new AtomicLong();
    final io.reactivex.rxjava3.disposables.a set = new io.reactivex.rxjava3.disposables.a();
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicInteger active = new AtomicInteger(1);
    final AtomicReference<io.reactivex.rxjava3.operators.h> queue = new AtomicReference<>();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class InnerObserver extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.l, io.reactivex.rxjava3.disposables.b {
        private static final long serialVersionUID = -502562646270949838L;

        public InnerObserver() {
        }

        @Override // io.reactivex.rxjava3.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.rxjava3.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // Nb.l
        public void onComplete() {
            FlowableFlatMapMaybe$FlatMapMaybeSubscriber.this.innerComplete(this);
        }

        @Override // Nb.l, Nb.A
        public void onError(Throwable th) {
            FlowableFlatMapMaybe$FlatMapMaybeSubscriber.this.innerError(this, th);
        }

        @Override // Nb.l, Nb.A
        public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // Nb.l, Nb.A
        public void onSuccess(R r3) {
            FlowableFlatMapMaybe$FlatMapMaybeSubscriber.this.innerSuccess(this, r3);
        }
    }

    public FlowableFlatMapMaybe$FlatMapMaybeSubscriber(Ae.c cVar, Ob.h hVar, boolean z10, int i3) {
        this.downstream = cVar;
        this.mapper = hVar;
        this.delayErrors = z10;
        this.maxConcurrency = i3;
    }

    public static boolean checkTerminate(boolean z10, io.reactivex.rxjava3.operators.h hVar) {
        if (z10) {
            return hVar == null || hVar.isEmpty();
        }
        return false;
    }

    @Override // Ae.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        this.set.dispose();
        this.errors.tryTerminateAndReport();
    }

    public void clear() {
        io.reactivex.rxjava3.operators.h hVar = this.queue.get();
        if (hVar != null) {
            hVar.clear();
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        Ae.c cVar = this.downstream;
        AtomicInteger atomicInteger = this.active;
        AtomicReference<io.reactivex.rxjava3.operators.h> atomicReference = this.queue;
        int iAddAndGet = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (true) {
                if (j2 == j) {
                    break;
                }
                if (this.cancelled) {
                    clear();
                    return;
                }
                if (!this.delayErrors && this.errors.get() != null) {
                    clear();
                    this.errors.tryTerminateConsumer(cVar);
                    return;
                }
                boolean z10 = atomicInteger.get() == 0;
                io.reactivex.rxjava3.operators.h hVar = atomicReference.get();
                Object objPoll = hVar != null ? hVar.poll() : null;
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    this.errors.tryTerminateConsumer(cVar);
                    return;
                } else {
                    if (z11) {
                        break;
                    }
                    cVar.onNext(objPoll);
                    j2++;
                }
            }
            if (j2 == j) {
                if (this.cancelled) {
                    clear();
                    return;
                }
                if (!this.delayErrors && this.errors.get() != null) {
                    clear();
                    this.errors.tryTerminateConsumer(cVar);
                    return;
                }
                boolean z12 = atomicInteger.get() == 0;
                io.reactivex.rxjava3.operators.h hVar2 = atomicReference.get();
                boolean z13 = hVar2 == null || hVar2.isEmpty();
                if (z12 && z13) {
                    this.errors.tryTerminateConsumer(cVar);
                    return;
                }
            }
            if (j2 != 0) {
                com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, j2);
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.upstream.request(j2);
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public io.reactivex.rxjava3.operators.h getOrCreateQueue() {
        io.reactivex.rxjava3.operators.h hVar = this.queue.get();
        if (hVar != null) {
            return hVar;
        }
        io.reactivex.rxjava3.operators.h hVar2 = new io.reactivex.rxjava3.operators.h(Nb.g.f3826a);
        AtomicReference<io.reactivex.rxjava3.operators.h> atomicReference = this.queue;
        while (!atomicReference.compareAndSet(null, hVar2)) {
            if (atomicReference.get() != null) {
                return this.queue.get();
            }
        }
        return hVar2;
    }

    public void innerComplete(FlowableFlatMapMaybe$FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver) {
        this.set.c(innerObserver);
        if (get() == 0) {
            if (compareAndSet(0, 1)) {
                if (checkTerminate(this.active.decrementAndGet() == 0, this.queue.get())) {
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.upstream.request(1L);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
                drainLoop();
                return;
            }
        }
        this.active.decrementAndGet();
        if (this.maxConcurrency != Integer.MAX_VALUE) {
            this.upstream.request(1L);
        }
        drain();
    }

    public void innerError(FlowableFlatMapMaybe$FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver, Throwable th) {
        this.set.c(innerObserver);
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (!this.delayErrors) {
                this.upstream.cancel();
                this.set.dispose();
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.upstream.request(1L);
            }
            this.active.decrementAndGet();
            drain();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x007e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void innerSuccess(FlowableFlatMapMaybe$FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver, R r3) {
        io.reactivex.rxjava3.operators.h orCreateQueue;
        this.set.c(innerObserver);
        if (get() == 0) {
            if (compareAndSet(0, 1)) {
                boolean z10 = this.active.decrementAndGet() == 0;
                if (this.requested.get() != 0) {
                    this.downstream.onNext(r3);
                    if (checkTerminate(z10, this.queue.get())) {
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    } else {
                        com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, 1L);
                        if (this.maxConcurrency != Integer.MAX_VALUE) {
                            this.upstream.request(1L);
                        }
                    }
                } else {
                    io.reactivex.rxjava3.operators.h orCreateQueue2 = getOrCreateQueue();
                    synchronized (orCreateQueue2) {
                        orCreateQueue2.offer(r3);
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                orCreateQueue = getOrCreateQueue();
                synchronized (orCreateQueue) {
                    orCreateQueue.offer(r3);
                }
                this.active.decrementAndGet();
                if (getAndIncrement() != 0) {
                    return;
                }
            }
        } else {
            orCreateQueue = getOrCreateQueue();
            synchronized (orCreateQueue) {
                orCreateQueue.offer(r3);
                this.active.decrementAndGet();
                if (getAndIncrement() != 0) {
                    return;
                }
            }
        }
        drainLoop();
    }

    @Override // Ae.c
    public void onComplete() {
        this.active.decrementAndGet();
        drain();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.active.decrementAndGet();
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (!this.delayErrors) {
                this.set.dispose();
            }
            drain();
        }
    }

    @Override // Ae.c
    public void onNext(T t3) {
        try {
            Object objApply = this.mapper.apply(t3);
            Objects.requireNonNull(objApply, "The mapper returned a null MaybeSource");
            Nb.m mVar = (Nb.m) objApply;
            this.active.getAndIncrement();
            InnerObserver innerObserver = new InnerObserver();
            if (this.cancelled || !this.set.b(innerObserver)) {
                return;
            }
            ((Nb.j) mVar).b(innerObserver);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.upstream.cancel();
            onError(th);
        }
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            int i3 = this.maxConcurrency;
            if (i3 == Integer.MAX_VALUE) {
                dVar.request(Long.MAX_VALUE);
            } else {
                dVar.request(i3);
            }
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
            drain();
        }
    }
}
