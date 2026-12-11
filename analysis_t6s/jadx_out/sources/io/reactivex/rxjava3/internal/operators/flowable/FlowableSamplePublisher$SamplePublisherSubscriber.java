package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class FlowableSamplePublisher$SamplePublisherSubscriber<T> extends AtomicReference<T> implements Nb.i, Ae.d {
    private static final long serialVersionUID = -3517602651313910099L;
    final Ae.c downstream;
    final Ae.b sampler;
    Ae.d upstream;
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<Ae.d> other = new AtomicReference<>();

    public FlowableSamplePublisher$SamplePublisherSubscriber(Ae.c cVar, Ae.b bVar) {
        this.downstream = cVar;
        this.sampler = bVar;
    }

    @Override // Ae.d
    public void cancel() {
        SubscriptionHelper.cancel(this.other);
        this.upstream.cancel();
    }

    public void complete() {
        this.upstream.cancel();
        completion();
    }

    public abstract void completion();

    public void emit() {
        T andSet = getAndSet(null);
        if (andSet != null) {
            if (this.requested.get() != 0) {
                this.downstream.onNext(andSet);
                com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, 1L);
            } else {
                cancel();
                this.downstream.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
            }
        }
    }

    public void error(Throwable th) {
        this.upstream.cancel();
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        completion();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        lazySet(t3);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            if (this.other.get() == null) {
                this.sampler.subscribe(new y(this));
                dVar.request(Long.MAX_VALUE);
            }
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
        }
    }

    public abstract void run();

    public void setOther(Ae.d dVar) {
        SubscriptionHelper.setOnce(this.other, dVar, Long.MAX_VALUE);
    }
}
