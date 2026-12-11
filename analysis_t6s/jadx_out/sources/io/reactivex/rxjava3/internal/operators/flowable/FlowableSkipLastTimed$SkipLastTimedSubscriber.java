package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableSkipLastTimed$SkipLastTimedSubscriber<T> extends AtomicInteger implements Nb.i, Ae.d {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    final Ae.c downstream;
    Throwable error;
    final io.reactivex.rxjava3.operators.h queue;
    final AtomicLong requested = new AtomicLong();
    final Nb.x scheduler;
    final long time;
    final TimeUnit unit;
    Ae.d upstream;

    public FlowableSkipLastTimed$SkipLastTimedSubscriber(Ae.c cVar, long j, TimeUnit timeUnit, Nb.x xVar, int i3, boolean z10) {
        this.downstream = cVar;
        this.time = j;
        this.unit = timeUnit;
        this.scheduler = xVar;
        this.queue = new io.reactivex.rxjava3.operators.h(i3);
        this.delayError = z10;
    }

    @Override // Ae.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public boolean checkTerminated(boolean z10, boolean z11, Ae.c cVar, boolean z12) {
        if (this.cancelled) {
            this.queue.clear();
            return true;
        }
        if (!z10) {
            return false;
        }
        if (z12) {
            if (!z11) {
                return false;
            }
            Throwable th = this.error;
            if (th != null) {
                cVar.onError(th);
            } else {
                cVar.onComplete();
            }
            return true;
        }
        Throwable th2 = this.error;
        if (th2 != null) {
            this.queue.clear();
            cVar.onError(th2);
            return true;
        }
        if (!z11) {
            return false;
        }
        cVar.onComplete();
        return true;
    }

    public void drain() {
        long j;
        if (getAndIncrement() != 0) {
            return;
        }
        Ae.c cVar = this.downstream;
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        boolean z10 = this.delayError;
        TimeUnit timeUnit = this.unit;
        Nb.x xVar = this.scheduler;
        long j2 = this.time;
        int iAddAndGet = 1;
        do {
            long j3 = this.requested.get();
            long j9 = 0;
            while (true) {
                if (j9 == j3) {
                    j = 0;
                    break;
                }
                boolean z11 = this.done;
                Long l3 = (Long) hVar.peek();
                boolean z12 = l3 == null;
                xVar.getClass();
                boolean z13 = (z12 || l3.longValue() <= Nb.x.a(timeUnit) - j2) ? z12 : true;
                j = 0;
                if (checkTerminated(z11, z13, cVar, z10)) {
                    return;
                }
                if (z13) {
                    break;
                }
                hVar.poll();
                cVar.onNext(hVar.poll());
                j9++;
            }
            if (j9 != j) {
                com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, j9);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // Ae.c
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onNext(T t3) {
        Nb.x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        this.queue.a(Long.valueOf(Nb.x.a(timeUnit)), t3);
        drain();
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            dVar.request(Long.MAX_VALUE);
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
