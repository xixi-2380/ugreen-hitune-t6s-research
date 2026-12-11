package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableAmb$AmbInnerSubscriber<T> extends AtomicReference<Ae.d> implements Nb.i, Ae.d {
    private static final long serialVersionUID = -1185974347409665484L;
    final Ae.c downstream;
    final int index;
    final AtomicLong missedRequested = new AtomicLong();
    final AbstractC1855b parent;
    boolean won;

    public FlowableAmb$AmbInnerSubscriber(AbstractC1855b abstractC1855b, int i3, Ae.c cVar) {
        this.index = i3;
        this.downstream = cVar;
    }

    @Override // Ae.d
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // Ae.c
    public void onComplete() {
        if (!this.won) {
            throw null;
        }
        this.downstream.onComplete();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (!this.won) {
            throw null;
        }
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (!this.won) {
            throw null;
        }
        this.downstream.onNext(t3);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        SubscriptionHelper.deferredSetOnce(this, this.missedRequested, dVar);
    }

    @Override // Ae.d
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this, this.missedRequested, j);
    }
}
