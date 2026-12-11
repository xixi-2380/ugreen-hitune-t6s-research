package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowablePublish$InnerSubscription<T> extends AtomicLong implements Ae.d {
    private static final long serialVersionUID = 2845000326761540265L;
    final Ae.c downstream;
    long emitted;
    final FlowablePublish$PublishConnection<T> parent;

    public FlowablePublish$InnerSubscription(Ae.c cVar, FlowablePublish$PublishConnection<T> flowablePublish$PublishConnection) {
        this.downstream = cVar;
        this.parent = flowablePublish$PublishConnection;
    }

    @Override // Ae.d
    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.parent.remove(this);
            this.parent.drain();
        }
    }

    public boolean isCancelled() {
        return get() == Long.MIN_VALUE;
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.e(this, j);
            this.parent.drain();
        }
    }
}
