package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableCombineLatest$CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {
    private static final long serialVersionUID = -5082275438355852221L;
    volatile boolean cancelled;
    final Ob.h combiner;
    int completedSources;
    final boolean delayErrors;
    volatile boolean done;
    final Ae.c downstream;
    final AtomicThrowable error;
    final Object[] latest;
    int nonEmptySources;
    boolean outputFused;
    final io.reactivex.rxjava3.operators.h queue;
    final AtomicLong requested;
    final FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] subscribers;

    public FlowableCombineLatest$CombineLatestCoordinator(Ae.c cVar, Ob.h hVar, int i3, int i10, boolean z10) {
        this.downstream = cVar;
        this.combiner = hVar;
        FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] flowableCombineLatest$CombineLatestInnerSubscriberArr = new FlowableCombineLatest$CombineLatestInnerSubscriber[i3];
        for (int i11 = 0; i11 < i3; i11++) {
            flowableCombineLatest$CombineLatestInnerSubscriberArr[i11] = new FlowableCombineLatest$CombineLatestInnerSubscriber<>(this, i11, i10);
        }
        this.subscribers = flowableCombineLatest$CombineLatestInnerSubscriberArr;
        this.latest = new Object[i3];
        this.queue = new io.reactivex.rxjava3.operators.h(i10);
        this.requested = new AtomicLong();
        this.error = new AtomicThrowable();
        this.delayErrors = z10;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, Ae.d
    public void cancel() {
        this.cancelled = true;
        cancelAll();
        drain();
    }

    public void cancelAll() {
        for (FlowableCombineLatest$CombineLatestInnerSubscriber<T> flowableCombineLatest$CombineLatestInnerSubscriber : this.subscribers) {
            flowableCombineLatest$CombineLatestInnerSubscriber.cancel();
        }
    }

    public boolean checkTerminated(boolean z10, boolean z11, Ae.c cVar, io.reactivex.rxjava3.operators.h hVar) {
        if (this.cancelled) {
            cancelAll();
            hVar.clear();
            this.error.tryTerminateAndReport();
            return true;
        }
        if (!z10) {
            return false;
        }
        if (this.delayErrors) {
            if (!z11) {
                return false;
            }
            cancelAll();
            this.error.tryTerminateConsumer(cVar);
            return true;
        }
        Throwable thD = io.reactivex.rxjava3.internal.util.d.d(this.error);
        if (thD != null && thD != io.reactivex.rxjava3.internal.util.d.f33081a) {
            cancelAll();
            hVar.clear();
            cVar.onError(thD);
            return true;
        }
        if (!z11) {
            return false;
        }
        cancelAll();
        cVar.onComplete();
        return true;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.g
    public void clear() {
        this.queue.clear();
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        if (this.outputFused) {
            drainOutput();
        } else {
            drainAsync();
        }
    }

    public void drainAsync() {
        Ae.c cVar = this.downstream;
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        int iAddAndGet = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (j2 != j) {
                boolean z10 = this.done;
                Object objPoll = hVar.poll();
                boolean z11 = objPoll == null;
                if (checkTerminated(z10, z11, cVar, hVar)) {
                    return;
                }
                if (z11) {
                    break;
                }
                try {
                    Object objApply = this.combiner.apply((Object[]) hVar.poll());
                    Objects.requireNonNull(objApply, "The combiner returned a null value");
                    cVar.onNext(objApply);
                    ((FlowableCombineLatest$CombineLatestInnerSubscriber) objPoll).requestOne();
                    j2++;
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    cancelAll();
                    io.reactivex.rxjava3.internal.util.d.a(this.error, th);
                    cVar.onError(io.reactivex.rxjava3.internal.util.d.d(this.error));
                    return;
                }
            }
            if (j2 == j && checkTerminated(this.done, hVar.isEmpty(), cVar, hVar)) {
                return;
            }
            if (j2 != 0 && j != Long.MAX_VALUE) {
                this.requested.addAndGet(-j2);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public void drainOutput() {
        Ae.c cVar = this.downstream;
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            Throwable th = this.error.get();
            if (th != null) {
                hVar.clear();
                cVar.onError(th);
                return;
            }
            boolean z10 = this.done;
            boolean zIsEmpty = hVar.isEmpty();
            if (!zIsEmpty) {
                cVar.onNext(null);
            }
            if (z10 && zIsEmpty) {
                cVar.onComplete();
                return;
            } else {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        hVar.clear();
    }

    public void innerComplete(int i3) {
        int i10;
        synchronized (this) {
            try {
                Object[] objArr = this.latest;
                if (objArr[i3] != null && (i10 = this.completedSources + 1) != objArr.length) {
                    this.completedSources = i10;
                } else {
                    this.done = true;
                    drain();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void innerError(int i3, Throwable th) {
        if (!io.reactivex.rxjava3.internal.util.d.a(this.error, th)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            if (this.delayErrors) {
                innerComplete(i3);
                return;
            }
            cancelAll();
            this.done = true;
            drain();
        }
    }

    public void innerValue(int i3, T t3) {
        boolean z10;
        synchronized (this) {
            try {
                Object[] objArr = this.latest;
                int i10 = this.nonEmptySources;
                if (objArr[i3] == null) {
                    i10++;
                    this.nonEmptySources = i10;
                }
                objArr[i3] = t3;
                if (objArr.length == i10) {
                    this.queue.a(this.subscribers[i3], objArr.clone());
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            this.subscribers[i3].requestOne();
        } else {
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.g
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.g
    public R poll() throws Throwable {
        Object objPoll = this.queue.poll();
        if (objPoll == null) {
            return null;
        }
        R r3 = (R) this.combiner.apply((Object[]) this.queue.poll());
        Objects.requireNonNull(r3, "The combiner returned a null value");
        ((FlowableCombineLatest$CombineLatestInnerSubscriber) objPoll).requestOne();
        return r3;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.c
    public int requestFusion(int i3) {
        if ((i3 & 4) != 0) {
            return 0;
        }
        int i10 = i3 & 2;
        this.outputFused = i10 != 0;
        return i10;
    }

    public void subscribe(Ae.b[] bVarArr, int i3) {
        FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] flowableCombineLatest$CombineLatestInnerSubscriberArr = this.subscribers;
        for (int i10 = 0; i10 < i3 && !this.done && !this.cancelled; i10++) {
            bVarArr[i10].subscribe(flowableCombineLatest$CombineLatestInnerSubscriberArr[i10]);
        }
    }
}
