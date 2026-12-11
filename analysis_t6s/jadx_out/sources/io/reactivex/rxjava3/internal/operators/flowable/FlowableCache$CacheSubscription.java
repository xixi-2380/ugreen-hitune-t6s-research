package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableCache$CacheSubscription<T> extends AtomicInteger implements Ae.d {
    private static final long serialVersionUID = 6770240836423125754L;
    final Ae.c downstream;
    long index;
    AbstractC1856c node;
    int offset;
    final AbstractC1857d parent;
    final AtomicLong requested;

    public FlowableCache$CacheSubscription(Ae.c cVar, AbstractC1857d abstractC1857d) {
        this.downstream = cVar;
        throw null;
    }

    @Override // Ae.d
    public void cancel() {
        if (this.requested.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            throw null;
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.e(this.requested, j);
            throw null;
        }
    }
}
