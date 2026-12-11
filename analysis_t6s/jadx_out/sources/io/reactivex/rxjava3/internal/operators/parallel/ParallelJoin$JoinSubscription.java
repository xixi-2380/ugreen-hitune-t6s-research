package io.reactivex.rxjava3.internal.operators.parallel;

import Ae.c;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.operators.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ParallelJoin$JoinSubscription<T> extends ParallelJoin$JoinSubscriptionBase<T> {
    private static final long serialVersionUID = 6312374661811000451L;

    public ParallelJoin$JoinSubscription(c cVar, int i3, int i10) {
        super(cVar, i3, i10);
    }

    @Override // io.reactivex.rxjava3.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }

    public void drainLoop() {
        boolean z10;
        long j;
        boolean z11;
        Object objPoll;
        ParallelJoin$JoinInnerSubscriber<T>[] parallelJoin$JoinInnerSubscriberArr = this.subscribers;
        int length = parallelJoin$JoinInnerSubscriberArr.length;
        c cVar = this.downstream;
        int iAddAndGet = 1;
        do {
            long j2 = this.requested.get();
            long j3 = 0;
            do {
                z10 = false;
                if (j3 == j2) {
                    j = 0;
                    break;
                }
                if (this.cancelled) {
                    cleanup();
                    return;
                }
                Throwable th = this.errors.get();
                if (th != null) {
                    cleanup();
                    cVar.onError(th);
                    return;
                }
                boolean z12 = this.done.get() == 0;
                z11 = true;
                for (ParallelJoin$JoinInnerSubscriber<T> parallelJoin$JoinInnerSubscriber : parallelJoin$JoinInnerSubscriberArr) {
                    j = 0;
                    f fVar = parallelJoin$JoinInnerSubscriber.queue;
                    if (fVar != null && (objPoll = fVar.poll()) != null) {
                        cVar.onNext(objPoll);
                        parallelJoin$JoinInnerSubscriber.requestOne();
                        j3++;
                        if (j3 == j2) {
                            break;
                        } else {
                            z11 = false;
                        }
                    }
                }
                j = 0;
                if (z12 && z11) {
                    cVar.onComplete();
                    return;
                }
            } while (!z11);
            if (j3 == j2) {
                if (this.cancelled) {
                    cleanup();
                    return;
                }
                Throwable th2 = this.errors.get();
                if (th2 != null) {
                    cleanup();
                    cVar.onError(th2);
                    return;
                }
                boolean z13 = this.done.get() == 0;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z10 = true;
                        break;
                    }
                    f fVar2 = parallelJoin$JoinInnerSubscriberArr[i3].queue;
                    if (fVar2 != null && !fVar2.isEmpty()) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (z13 && z10) {
                    cVar.onComplete();
                    return;
                }
            }
            if (j3 != j) {
                com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, j3);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // io.reactivex.rxjava3.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onComplete() {
        this.done.decrementAndGet();
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onError(Throwable th) {
        if (this.errors.compareAndSet(null, th)) {
            cancelAll();
            drain();
        } else if (th != this.errors.get()) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onNext(ParallelJoin$JoinInnerSubscriber<T> parallelJoin$JoinInnerSubscriber, T t3) {
        if (get() == 0 && compareAndSet(0, 1)) {
            if (this.requested.get() != 0) {
                this.downstream.onNext(t3);
                if (this.requested.get() != Long.MAX_VALUE) {
                    this.requested.decrementAndGet();
                }
                parallelJoin$JoinInnerSubscriber.request(1L);
            } else if (!parallelJoin$JoinInnerSubscriber.getQueue().offer(t3)) {
                cancelAll();
                MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Queue full?!");
                if (this.errors.compareAndSet(null, missingBackpressureException)) {
                    this.downstream.onError(missingBackpressureException);
                    return;
                } else {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(missingBackpressureException);
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        } else if (!parallelJoin$JoinInnerSubscriber.getQueue().offer(t3)) {
            cancelAll();
            onError(new MissingBackpressureException("Queue full?!"));
            return;
        } else if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }
}
