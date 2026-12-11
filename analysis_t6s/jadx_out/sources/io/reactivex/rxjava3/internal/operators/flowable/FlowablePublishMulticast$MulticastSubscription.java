package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowablePublishMulticast$MulticastSubscription<T> extends AtomicLong implements Ae.d {
    private static final long serialVersionUID = 8664815189257569791L;
    final Ae.c downstream;
    long emitted;
    final s parent;

    public FlowablePublishMulticast$MulticastSubscription(Ae.c cVar, s sVar) {
        this.downstream = cVar;
    }

    @Override // Ae.d
    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            throw null;
        }
    }

    public boolean isCancelled() {
        return get() == Long.MIN_VALUE;
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.e(this, j);
            throw null;
        }
    }
}
