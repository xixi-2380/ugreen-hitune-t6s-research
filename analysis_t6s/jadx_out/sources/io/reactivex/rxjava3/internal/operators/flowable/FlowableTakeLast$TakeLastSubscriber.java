package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableTakeLast$TakeLastSubscriber<T> extends ArrayDeque<T> implements Nb.i, Ae.d {
    private static final long serialVersionUID = 7240042530241604978L;
    volatile boolean cancelled;
    final int count;
    volatile boolean done;
    final Ae.c downstream;
    Ae.d upstream;
    final AtomicLong requested = new AtomicLong();
    final AtomicInteger wip = new AtomicInteger();

    public FlowableTakeLast$TakeLastSubscriber(Ae.c cVar, int i3) {
        this.downstream = cVar;
        this.count = i3;
    }

    @Override // Ae.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
    }

    public void drain() {
        if (this.wip.getAndIncrement() == 0) {
            Ae.c cVar = this.downstream;
            long jW = this.requested.get();
            while (!this.cancelled) {
                if (this.done) {
                    long j = 0;
                    while (j != jW) {
                        if (this.cancelled) {
                            return;
                        }
                        T tPoll = poll();
                        if (tPoll == null) {
                            cVar.onComplete();
                            return;
                        } else {
                            cVar.onNext(tPoll);
                            j++;
                        }
                    }
                    if (isEmpty()) {
                        cVar.onComplete();
                        return;
                    } else if (j != 0) {
                        jW = com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, j);
                    }
                }
                if (this.wip.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // Ae.c
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.count == size()) {
            poll();
        }
        offer(t3);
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
