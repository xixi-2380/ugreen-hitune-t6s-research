package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableUnsubscribeOn$UnsubscribeSubscriber<T> extends AtomicBoolean implements Nb.i, Ae.d {
    private static final long serialVersionUID = 1015244841293359600L;
    final Ae.c downstream;
    final Nb.x scheduler;
    Ae.d upstream;

    public FlowableUnsubscribeOn$UnsubscribeSubscriber(Ae.c cVar, Nb.x xVar) {
        this.downstream = cVar;
        this.scheduler = xVar;
    }

    @Override // Ae.d
    public void cancel() {
        if (compareAndSet(false, true)) {
            this.scheduler.c(new F(this, 0));
        }
    }

    @Override // Ae.c
    public void onComplete() {
        if (get()) {
            return;
        }
        this.downstream.onComplete();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (get()) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.downstream.onError(th);
        }
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (get()) {
            return;
        }
        this.downstream.onNext(t3);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Ae.d
    public void request(long j) {
        this.upstream.request(j);
    }
}
