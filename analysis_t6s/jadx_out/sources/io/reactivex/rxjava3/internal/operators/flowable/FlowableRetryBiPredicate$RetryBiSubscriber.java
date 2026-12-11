package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableRetryBiPredicate$RetryBiSubscriber<T> extends AtomicInteger implements Nb.i {
    private static final long serialVersionUID = -7098360935104053232L;
    final Ae.c downstream;
    final Ob.d predicate;
    long produced;
    int retries;

    /* JADX INFO: renamed from: sa, reason: collision with root package name */
    final SubscriptionArbiter f32785sa;
    final Ae.b source;

    public FlowableRetryBiPredicate$RetryBiSubscriber(Ae.c cVar, Ob.d dVar, SubscriptionArbiter subscriptionArbiter, Ae.b bVar) {
        this.downstream = cVar;
        this.f32785sa = subscriptionArbiter;
        this.source = bVar;
        this.predicate = dVar;
    }

    @Override // Ae.c
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        try {
            Ob.d dVar = this.predicate;
            int i3 = this.retries + 1;
            this.retries = i3;
            Integer numValueOf = Integer.valueOf(i3);
            ((w2.c) dVar).getClass();
            if (numValueOf.equals(th)) {
                subscribeNext();
            } else {
                this.downstream.onError(th);
            }
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // Ae.c
    public void onNext(T t3) {
        this.produced++;
        this.downstream.onNext(t3);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        this.f32785sa.setSubscription(dVar);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.f32785sa.isCancelled()) {
                long j = this.produced;
                if (j != 0) {
                    this.produced = 0L;
                    this.f32785sa.produced(j);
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
