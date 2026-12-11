package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableGroupBy$State<T, K> extends BasicIntQueueSubscription<T> implements Ae.b {
    static final int ABANDONED = 2;
    static final int ABANDONED_HAS_SUBSCRIBER = 3;
    static final int FRESH = 0;
    static final int HAS_SUBSCRIBER = 1;
    private static final long serialVersionUID = -3852313036005250360L;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final K key;
    boolean outputFused;
    final FlowableGroupBy$GroupBySubscriber<?, K, T> parent;
    int produced;
    final io.reactivex.rxjava3.operators.h queue;
    final AtomicLong requested = new AtomicLong();
    final AtomicBoolean cancelled = new AtomicBoolean();
    final AtomicReference<Ae.c> actual = new AtomicReference<>();
    final AtomicInteger once = new AtomicInteger();
    final AtomicBoolean evictOnce = new AtomicBoolean();

    public FlowableGroupBy$State(int i3, FlowableGroupBy$GroupBySubscriber<?, K, T> flowableGroupBy$GroupBySubscriber, K k, boolean z10) {
        this.queue = new io.reactivex.rxjava3.operators.h(i3);
        this.parent = flowableGroupBy$GroupBySubscriber;
        this.key = k;
        this.delayError = z10;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, Ae.d
    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            cancelParent();
            drain();
        }
    }

    public void cancelParent() {
        if ((this.once.get() & 2) == 0 && this.evictOnce.compareAndSet(false, true)) {
            this.parent.cancel(this.key);
        }
    }

    public boolean checkTerminated(boolean z10, boolean z11, Ae.c cVar, boolean z12, long j, boolean z13) {
        if (this.cancelled.get()) {
            cleanupQueue(j, z13);
            return true;
        }
        if (!z10) {
            return false;
        }
        if (z12) {
            if (!z11) {
                return false;
            }
            this.cancelled.lazySet(true);
            Throwable th = this.error;
            if (th != null) {
                cVar.onError(th);
            } else {
                cVar.onComplete();
                replenishParent(j, z13);
            }
            return true;
        }
        Throwable th2 = this.error;
        if (th2 != null) {
            this.queue.clear();
            this.cancelled.lazySet(true);
            cVar.onError(th2);
            return true;
        }
        if (!z11) {
            return false;
        }
        this.cancelled.lazySet(true);
        cVar.onComplete();
        replenishParent(j, z13);
        return true;
    }

    public void cleanupQueue(long j, boolean z10) {
        while (this.queue.poll() != null) {
            j++;
        }
        replenishParent(j, z10);
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.g
    public void clear() {
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        while (hVar.poll() != null) {
            this.produced++;
        }
        tryReplenish();
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        if (this.outputFused) {
            drainFused();
        } else {
            drainNormal();
        }
    }

    public void drainFused() {
        Throwable th;
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        Ae.c cVar = this.actual.get();
        int iAddAndGet = 1;
        while (true) {
            if (cVar != null) {
                if (this.cancelled.get()) {
                    return;
                }
                boolean z10 = this.done;
                if (z10 && !this.delayError && (th = this.error) != null) {
                    hVar.clear();
                    cVar.onError(th);
                    return;
                }
                cVar.onNext(null);
                if (z10) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        cVar.onError(th2);
                        return;
                    } else {
                        cVar.onComplete();
                        return;
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (cVar == null) {
                cVar = this.actual.get();
            }
        }
    }

    public void drainNormal() {
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        boolean z10 = this.delayError;
        Ae.c cVar = this.actual.get();
        AtomicBoolean atomicBoolean = this.cancelled;
        Ae.c cVar2 = cVar;
        int iAddAndGet = 1;
        while (true) {
            if (atomicBoolean.get()) {
                cleanupQueue(0L, false);
            } else if (cVar2 != null) {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    if (j2 != j) {
                        boolean z11 = this.done;
                        Object objPoll = hVar.poll();
                        boolean z12 = objPoll == null;
                        if (checkTerminated(z11, z12, cVar2, z10, j2, !z12)) {
                            continue;
                        } else if (!z12) {
                            cVar2.onNext(objPoll);
                            j2++;
                        }
                    }
                    if (j2 != j || !checkTerminated(this.done, hVar.isEmpty(), cVar2, z10, j2, false)) {
                        if (j2 != 0) {
                            com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, j2);
                            requestParent(j2);
                        }
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (cVar2 == null) {
                cVar2 = this.actual.get();
            }
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.g
    public boolean isEmpty() {
        if (this.queue.isEmpty()) {
            tryReplenish();
            return true;
        }
        tryReplenish();
        return false;
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    public void onNext(T t3) {
        this.queue.offer(t3);
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.g
    public T poll() {
        T t3 = (T) this.queue.poll();
        if (t3 != null) {
            this.produced++;
            return t3;
        }
        tryReplenish();
        return null;
    }

    public void replenishParent(long j, boolean z10) {
        if (z10) {
            j++;
        }
        if (j != 0) {
            requestParent(j);
        }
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
        return 0;
    }

    public void requestParent(long j) {
        if ((this.once.get() & 2) == 0) {
            this.parent.requestGroup(j);
        }
    }

    @Override // Ae.b
    public void subscribe(Ae.c cVar) {
        int i3;
        do {
            i3 = this.once.get();
            if ((i3 & 1) != 0) {
                EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), cVar);
                return;
            }
        } while (!this.once.compareAndSet(i3, i3 | 1));
        cVar.onSubscribe(this);
        this.actual.lazySet(cVar);
        if (this.cancelled.get()) {
            this.actual.lazySet(null);
        } else {
            drain();
        }
    }

    public boolean tryAbandon() {
        return this.once.get() == 0 && this.once.compareAndSet(0, 2);
    }

    public boolean tryComplete() {
        boolean zCompareAndSet = this.evictOnce.compareAndSet(false, true);
        this.done = true;
        drain();
        return zCompareAndSet;
    }

    public void tryReplenish() {
        int i3 = this.produced;
        if (i3 != 0) {
            this.produced = 0;
            requestParent(i3);
        }
    }
}
