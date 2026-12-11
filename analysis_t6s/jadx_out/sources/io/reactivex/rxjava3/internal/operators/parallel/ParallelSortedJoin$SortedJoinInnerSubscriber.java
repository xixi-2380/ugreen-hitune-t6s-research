package io.reactivex.rxjava3.internal.operators.parallel;

import Ae.d;
import Nb.i;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ParallelSortedJoin$SortedJoinInnerSubscriber<T> extends AtomicReference<d> implements i {
    private static final long serialVersionUID = 6751017204873808094L;
    final int index;
    final ParallelSortedJoin$SortedJoinSubscription<T> parent;

    public ParallelSortedJoin$SortedJoinInnerSubscriber(ParallelSortedJoin$SortedJoinSubscription<T> parallelSortedJoin$SortedJoinSubscription, int i3) {
        this.parent = parallelSortedJoin$SortedJoinSubscription;
        this.index = i3;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.parent.innerError(th);
    }

    @Override // Ae.c
    public void onSubscribe(d dVar) {
        SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
    }

    @Override // Ae.c
    public void onNext(List<T> list) {
        this.parent.innerNext(list, this.index);
    }

    @Override // Ae.c
    public void onComplete() {
    }
}
