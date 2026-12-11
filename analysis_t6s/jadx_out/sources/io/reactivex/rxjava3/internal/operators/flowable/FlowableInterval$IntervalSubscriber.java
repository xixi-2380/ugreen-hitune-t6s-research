package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableInterval$IntervalSubscriber extends AtomicLong implements Ae.d, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;
    long count;
    final Ae.c downstream;
    final AtomicReference<io.reactivex.rxjava3.disposables.b> resource = new AtomicReference<>();

    public FlowableInterval$IntervalSubscriber(Ae.c cVar) {
        this.downstream = cVar;
    }

    @Override // Ae.d
    public void cancel() {
        DisposableHelper.dispose(this.resource);
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this, j);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.resource.get() != DisposableHelper.DISPOSED) {
            if (get() == 0) {
                this.downstream.onError(new MissingBackpressureException(D0.c.n(new StringBuilder("Can't deliver value "), " due to lack of requests", this.count)));
                DisposableHelper.dispose(this.resource);
                return;
            }
            Ae.c cVar = this.downstream;
            long j = this.count;
            this.count = j + 1;
            cVar.onNext(Long.valueOf(j));
            com.ugreen.unisdk.h6magic.custom.ota.a.W(this, 1L);
        }
    }

    public void setResource(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this.resource, bVar);
    }
}
