package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class PublishProcessor$PublishSubscription<T> extends AtomicLong implements Ae.d {
    private static final long serialVersionUID = 3562861878281475070L;
    final Ae.c downstream;
    final e parent;

    public PublishProcessor$PublishSubscription(Ae.c cVar, e eVar) {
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

    public boolean isFull() {
        return get() == 0;
    }

    public void onComplete() {
        if (get() != Long.MIN_VALUE) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (get() != Long.MIN_VALUE) {
            this.downstream.onError(th);
        } else {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        }
    }

    public void onNext(T t3) {
        long j = get();
        if (j == Long.MIN_VALUE) {
            return;
        }
        if (j != 0) {
            this.downstream.onNext(t3);
            com.ugreen.unisdk.h6magic.custom.ota.a.X(this, 1L);
        } else {
            cancel();
            this.downstream.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.e(this, j);
        }
    }
}
