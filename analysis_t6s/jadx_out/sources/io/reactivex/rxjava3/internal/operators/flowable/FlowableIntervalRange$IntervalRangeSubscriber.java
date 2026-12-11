package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableIntervalRange$IntervalRangeSubscriber extends AtomicLong implements Ae.d, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;
    long count;
    final Ae.c downstream;
    final long end;
    final AtomicReference<io.reactivex.rxjava3.disposables.b> resource = new AtomicReference<>();

    public FlowableIntervalRange$IntervalRangeSubscriber(Ae.c cVar, long j, long j2) {
        this.downstream = cVar;
        this.count = j;
        this.end = j2;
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
        io.reactivex.rxjava3.disposables.b bVar = this.resource.get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            long j = get();
            if (j == 0) {
                this.downstream.onError(new MissingBackpressureException(D0.c.n(new StringBuilder("Can't deliver value "), " due to lack of requests", this.count)));
                DisposableHelper.dispose(this.resource);
                return;
            }
            long j2 = this.count;
            this.downstream.onNext(Long.valueOf(j2));
            if (j2 == this.end) {
                if (this.resource.get() != disposableHelper) {
                    this.downstream.onComplete();
                }
                DisposableHelper.dispose(this.resource);
            } else {
                this.count = j2 + 1;
                if (j != Long.MAX_VALUE) {
                    decrementAndGet();
                }
            }
        }
    }

    public void setResource(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this.resource, bVar);
    }
}
