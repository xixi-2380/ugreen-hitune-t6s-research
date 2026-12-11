package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableRepeat$RepeatSubscriber<T> extends AtomicInteger implements Nb.i {
    private static final long serialVersionUID = -7098360935104053232L;
    final Ae.c downstream;
    long produced;
    long remaining;

    /* JADX INFO: renamed from: sa, reason: collision with root package name */
    final SubscriptionArbiter f32783sa;
    final Ae.b source;

    public FlowableRepeat$RepeatSubscriber(Ae.c cVar, long j, SubscriptionArbiter subscriptionArbiter, Ae.b bVar) {
        this.downstream = cVar;
        this.f32783sa = subscriptionArbiter;
        this.source = bVar;
        this.remaining = j;
    }

    @Override // Ae.c
    public void onComplete() {
        long j = this.remaining;
        if (j != Long.MAX_VALUE) {
            this.remaining = j - 1;
        }
        if (j != 0) {
            subscribeNext();
        } else {
            this.downstream.onComplete();
        }
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        this.produced++;
        this.downstream.onNext(t3);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        this.f32783sa.setSubscription(dVar);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.f32783sa.isCancelled()) {
                long j = this.produced;
                if (j != 0) {
                    this.produced = 0L;
                    this.f32783sa.produced(j);
                }
                this.source.subscribe(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }
}
