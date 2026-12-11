package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ReplayProcessor$ReplaySubscription<T> extends AtomicInteger implements Ae.d {
    private static final long serialVersionUID = 466549804534799122L;
    volatile boolean cancelled;
    final Ae.c downstream;
    long emitted;
    Object index;
    final AtomicLong requested = new AtomicLong();
    final f state;

    public ReplayProcessor$ReplaySubscription(Ae.c cVar, f fVar) {
        this.downstream = cVar;
    }

    @Override // Ae.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        throw null;
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
            throw null;
        }
    }
}
