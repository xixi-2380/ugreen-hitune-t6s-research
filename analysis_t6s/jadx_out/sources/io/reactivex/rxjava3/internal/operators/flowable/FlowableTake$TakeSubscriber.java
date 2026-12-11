package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableTake$TakeSubscriber<T> extends AtomicLong implements Nb.i, Ae.d {
    private static final long serialVersionUID = 2288246011222124525L;
    final Ae.c downstream;
    long remaining;
    Ae.d upstream;

    public FlowableTake$TakeSubscriber(Ae.c cVar, long j) {
        this.downstream = cVar;
        this.remaining = j;
        lazySet(j);
    }

    @Override // Ae.d
    public void cancel() {
        this.upstream.cancel();
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.remaining > 0) {
            this.remaining = 0L;
            this.downstream.onComplete();
        }
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.remaining <= 0) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.remaining = 0L;
            this.downstream.onError(th);
        }
    }

    @Override // Ae.c
    public void onNext(T t3) {
        long j = this.remaining;
        if (j > 0) {
            long j2 = j - 1;
            this.remaining = j2;
            this.downstream.onNext(t3);
            if (j2 == 0) {
                this.upstream.cancel();
                this.downstream.onComplete();
            }
        }
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            if (this.remaining == 0) {
                dVar.cancel();
                EmptySubscription.complete(this.downstream);
            } else {
                this.upstream = dVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    @Override // Ae.d
    public void request(long j) {
        long j2;
        long jMin;
        if (SubscriptionHelper.validate(j)) {
            do {
                j2 = get();
                if (j2 == 0) {
                    return;
                } else {
                    jMin = Math.min(j2, j);
                }
            } while (!compareAndSet(j2, j2 - jMin));
            this.upstream.request(jMin);
        }
    }
}
