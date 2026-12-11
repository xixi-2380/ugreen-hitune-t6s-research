package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableTakeLastTimed$TakeLastTimedSubscriber<T> extends AtomicInteger implements Nb.i, Ae.d {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final long count;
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

    public FlowableTakeLastTimed$TakeLastTimedSubscriber(Ae.c cVar, long j, long j2, TimeUnit timeUnit, Nb.x xVar, int i3, boolean z10) {
        this.downstream = cVar;
        this.count = j;
        this.time = j2;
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

    public boolean checkTerminated(boolean z10, Ae.c cVar, boolean z11) {
        if (this.cancelled) {
            this.queue.clear();
            return true;
        }
        if (z11) {
            if (!z10) {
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
        if (!z10) {
            return false;
        }
        cVar.onComplete();
        return true;
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        Ae.c cVar = this.downstream;
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        boolean z10 = this.delayError;
        int iAddAndGet = 1;
        do {
            if (this.done) {
                if (checkTerminated(hVar.isEmpty(), cVar, z10)) {
                    return;
                }
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    if (checkTerminated(hVar.peek() == null, cVar, z10)) {
                        return;
                    }
                    if (j == j2) {
                        if (j2 == 0) {
                            break;
                        }
                        com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, j2);
                        break;
                    } else {
                        hVar.poll();
                        cVar.onNext(hVar.poll());
                        j2++;
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // Ae.c
    public void onComplete() {
        Nb.x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        trim(Nb.x.a(timeUnit), this.queue);
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.delayError) {
            Nb.x xVar = this.scheduler;
            TimeUnit timeUnit = this.unit;
            xVar.getClass();
            trim(Nb.x.a(timeUnit), this.queue);
        }
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onNext(T t3) {
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        Nb.x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        long jA = Nb.x.a(timeUnit);
        hVar.a(Long.valueOf(jA), t3);
        trim(jA, hVar);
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

    public void trim(long j, io.reactivex.rxjava3.operators.h hVar) {
        long j2;
        long j3;
        long j9 = this.time;
        long j10 = this.count;
        boolean z10 = j10 == Long.MAX_VALUE;
        while (!hVar.isEmpty()) {
            if (((Long) hVar.peek()).longValue() >= j - j9) {
                if (z10) {
                    return;
                }
                AtomicLong atomicLong = hVar.f33094h;
                long j11 = atomicLong.get();
                while (true) {
                    j2 = hVar.f33088a.get();
                    j3 = atomicLong.get();
                    if (j11 == j3) {
                        break;
                    } else {
                        j11 = j3;
                    }
                }
                if ((((int) (j2 - j3)) >> 1) <= j10) {
                    return;
                }
            }
            hVar.poll();
            hVar.poll();
        }
    }
}
