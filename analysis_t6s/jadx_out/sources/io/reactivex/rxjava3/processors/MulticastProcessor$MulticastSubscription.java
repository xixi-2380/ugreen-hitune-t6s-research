package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class MulticastProcessor$MulticastSubscription<T> extends AtomicLong implements Ae.d {
    private static final long serialVersionUID = -363282618957264509L;
    final Ae.c downstream;
    long emitted;
    final d parent;

    public MulticastProcessor$MulticastSubscription(Ae.c cVar, d dVar) {
        this.downstream = cVar;
    }

    @Override // Ae.d
    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            throw null;
        }
    }

    public void onComplete() {
        if (get() != Long.MIN_VALUE) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (get() != Long.MIN_VALUE) {
            this.downstream.onError(th);
        }
    }

    public void onNext(T t3) {
        if (get() != Long.MIN_VALUE) {
            this.emitted++;
            this.downstream.onNext(t3);
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            long jE = com.ugreen.unisdk.h6magic.custom.ota.a.e(this, j);
            if (jE != Long.MIN_VALUE && jE != Long.MAX_VALUE) {
                throw null;
            }
        }
    }
}
