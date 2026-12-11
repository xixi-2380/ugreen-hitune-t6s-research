package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableCombineLatest$CombineLatestInnerSubscriber<T> extends AtomicReference<Ae.d> implements Nb.i {
    private static final long serialVersionUID = -8730235182291002949L;
    final int index;
    final int limit;
    final FlowableCombineLatest$CombineLatestCoordinator<T, ?> parent;
    final int prefetch;
    int produced;

    public FlowableCombineLatest$CombineLatestInnerSubscriber(FlowableCombineLatest$CombineLatestCoordinator<T, ?> flowableCombineLatest$CombineLatestCoordinator, int i3, int i10) {
        this.parent = flowableCombineLatest$CombineLatestCoordinator;
        this.index = i3;
        this.prefetch = i10;
        this.limit = i10 - (i10 >> 2);
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // Ae.c
    public void onComplete() {
        this.parent.innerComplete(this.index);
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.parent.innerError(this.index, th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        this.parent.innerValue(this.index, t3);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        SubscriptionHelper.setOnce(this, dVar, this.prefetch);
    }

    public void requestOne() {
        int i3 = this.produced + 1;
        if (i3 != this.limit) {
            this.produced = i3;
        } else {
            this.produced = 0;
            get().request(i3);
        }
    }
}
