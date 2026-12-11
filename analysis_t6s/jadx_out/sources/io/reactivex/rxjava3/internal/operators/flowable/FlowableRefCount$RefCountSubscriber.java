package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableRefCount$RefCountSubscriber<T> extends AtomicBoolean implements Nb.i, Ae.d {
    private static final long serialVersionUID = -7419642935409022375L;
    final FlowableRefCount$RefConnection connection;
    final Ae.c downstream;
    final u parent;
    Ae.d upstream;

    public FlowableRefCount$RefCountSubscriber(Ae.c cVar, u uVar, FlowableRefCount$RefConnection flowableRefCount$RefConnection) {
        this.downstream = cVar;
        this.connection = flowableRefCount$RefConnection;
    }

    @Override // Ae.d
    public void cancel() {
        this.upstream.cancel();
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    @Override // Ae.c
    public void onComplete() {
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (compareAndSet(false, true)) {
            throw null;
        }
        com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        this.downstream.onNext(t3);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Ae.d
    public void request(long j) {
        this.upstream.request(j);
    }
}
