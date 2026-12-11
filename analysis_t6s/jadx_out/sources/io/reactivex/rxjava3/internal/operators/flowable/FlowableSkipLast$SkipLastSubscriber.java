package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableSkipLast$SkipLastSubscriber<T> extends ArrayDeque<T> implements Nb.i, Ae.d {
    private static final long serialVersionUID = -3807491841935125653L;
    final Ae.c downstream;
    final int skip;
    Ae.d upstream;

    public FlowableSkipLast$SkipLastSubscriber(Ae.c cVar, int i3) {
        super(i3);
        this.downstream = cVar;
        this.skip = i3;
    }

    @Override // Ae.d
    public void cancel() {
        this.upstream.cancel();
    }

    @Override // Ae.c
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.skip == size()) {
            this.downstream.onNext(poll());
        } else {
            this.upstream.request(1L);
        }
        offer(t3);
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
