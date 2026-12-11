package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableOnBackpressureDrop$BackpressureDropSubscriber<T> extends AtomicLong implements Nb.i, Ae.d {
    private static final long serialVersionUID = -6246093802440953054L;
    boolean done;
    final Ae.c downstream;
    final Ob.g onDrop;
    Ae.d upstream;

    public FlowableOnBackpressureDrop$BackpressureDropSubscriber(Ae.c cVar, Ob.g gVar) {
        this.downstream = cVar;
        this.onDrop = gVar;
    }

    @Override // Ae.d
    public void cancel() {
        this.upstream.cancel();
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        this.downstream.onComplete();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.done = true;
            this.downstream.onError(th);
        }
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        if (get() != 0) {
            this.downstream.onNext(t3);
            com.ugreen.unisdk.h6magic.custom.ota.a.W(this, 1L);
            return;
        }
        try {
            this.onDrop.accept(t3);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            cancel();
            onError(th);
        }
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            dVar.request(Long.MAX_VALUE);
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this, j);
        }
    }
}
