package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableMergeWithMaybe$MergeWithObserver<T> extends AtomicInteger implements Nb.i, Ae.d {
    static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
    static final int OTHER_STATE_HAS_VALUE = 1;
    private static final long serialVersionUID = -4592979584110982903L;
    volatile boolean cancelled;
    int consumed;
    final Ae.c downstream;
    long emitted;
    final int limit;
    volatile boolean mainDone;
    volatile int otherState;
    final int prefetch;
    volatile io.reactivex.rxjava3.operators.f queue;
    T singleItem;
    final AtomicReference<Ae.d> mainSubscription = new AtomicReference<>();
    final OtherObserver<T> otherObserver = new OtherObserver<>(this);
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicLong requested = new AtomicLong();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class OtherObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.l {
        private static final long serialVersionUID = -2935427570954647017L;
        final FlowableMergeWithMaybe$MergeWithObserver<T> parent;

        public OtherObserver(FlowableMergeWithMaybe$MergeWithObserver<T> flowableMergeWithMaybe$MergeWithObserver) {
            this.parent = flowableMergeWithMaybe$MergeWithObserver;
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

    public FlowableMergeWithMaybe$MergeWithObserver(Ae.c cVar) {
        this.downstream = cVar;
        int i3 = Nb.g.f3826a;
        this.prefetch = i3;
        this.limit = i3 - (i3 >> 2);
    }

    @Override // Ae.d
    public void cancel() {
        this.cancelled = true;
        SubscriptionHelper.cancel(this.mainSubscription);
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
        Ae.c cVar = this.downstream;
        long j = this.emitted;
        int i3 = this.consumed;
        int i10 = this.limit;
        int i11 = 1;
        int iAddAndGet = 1;
        while (true) {
            long j2 = this.requested.get();
            while (j != j2) {
                if (this.cancelled) {
                    this.singleItem = null;
                    this.queue = null;
                    return;
                }
                if (this.errors.get() != null) {
                    this.singleItem = null;
                    this.queue = null;
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                int i12 = this.otherState;
                if (i12 == i11) {
                    T t3 = this.singleItem;
                    this.singleItem = null;
                    this.otherState = 2;
                    cVar.onNext(t3);
                    j++;
                } else {
                    boolean z10 = this.mainDone;
                    io.reactivex.rxjava3.operators.f fVar = this.queue;
                    Object objPoll = fVar != null ? fVar.poll() : null;
                    boolean z11 = objPoll == null;
                    if (z10 && z11 && i12 == 2) {
                        this.queue = null;
                        cVar.onComplete();
                        return;
                    } else {
                        if (z11) {
                            break;
                        }
                        cVar.onNext(objPoll);
                        j++;
                        i3++;
                        if (i3 == i10) {
                            this.mainSubscription.get().request(i10);
                            i3 = 0;
                        }
                        i11 = 1;
                    }
                }
            }
            if (j == j2) {
                if (this.cancelled) {
                    this.singleItem = null;
                    this.queue = null;
                    return;
                }
                if (this.errors.get() != null) {
                    this.singleItem = null;
                    this.queue = null;
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                boolean z12 = this.mainDone;
                io.reactivex.rxjava3.operators.f fVar2 = this.queue;
                boolean z13 = fVar2 == null || fVar2.isEmpty();
                if (z12 && z13 && this.otherState == 2) {
                    this.queue = null;
                    cVar.onComplete();
                    return;
                }
            }
            this.emitted = j;
            this.consumed = i3;
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                i11 = 1;
            }
        }
    }

    public io.reactivex.rxjava3.operators.f getOrCreateQueue() {
        io.reactivex.rxjava3.operators.f fVar = this.queue;
        if (fVar != null) {
            return fVar;
        }
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(Nb.g.f3826a);
        this.queue = spscArrayQueue;
        return spscArrayQueue;
    }

    @Override // Ae.c
    public void onComplete() {
        this.mainDone = true;
        drain();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            DisposableHelper.dispose(this.otherObserver);
            drain();
        }
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (compareAndSet(0, 1)) {
            long j = this.emitted;
            if (this.requested.get() != j) {
                io.reactivex.rxjava3.operators.f fVar = this.queue;
                if (fVar == null || fVar.isEmpty()) {
                    this.emitted = j + 1;
                    this.downstream.onNext(t3);
                    int i3 = this.consumed + 1;
                    if (i3 == this.limit) {
                        this.consumed = 0;
                        this.mainSubscription.get().request(i3);
                    } else {
                        this.consumed = i3;
                    }
                } else {
                    fVar.offer(t3);
                }
            } else {
                getOrCreateQueue().offer(t3);
            }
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

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        SubscriptionHelper.setOnce(this.mainSubscription, dVar, this.prefetch);
    }

    public void otherComplete() {
        this.otherState = 2;
        drain();
    }

    public void otherError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            SubscriptionHelper.cancel(this.mainSubscription);
            drain();
        }
    }

    public void otherSuccess(T t3) {
        if (compareAndSet(0, 1)) {
            long j = this.emitted;
            if (this.requested.get() != j) {
                this.emitted = j + 1;
                this.downstream.onNext(t3);
                this.otherState = 2;
            } else {
                this.singleItem = t3;
                this.otherState = 1;
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        } else {
            this.singleItem = t3;
            this.otherState = 1;
            if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }

    @Override // Ae.d
    public void request(long j) {
        com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
        drain();
    }
}
