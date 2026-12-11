package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C implements Nb.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ae.c f32776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SubscriptionArbiter f32777b;

    public C(Ae.c cVar, SubscriptionArbiter subscriptionArbiter) {
        this.f32776a = cVar;
        this.f32777b = subscriptionArbiter;
    }

    @Override // Ae.c
    public final void onComplete() {
        this.f32776a.onComplete();
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        this.f32776a.onError(th);
    }

    @Override // Ae.c
    public final void onNext(Object obj) {
        this.f32776a.onNext(obj);
    }

    @Override // Ae.c
    public final void onSubscribe(Ae.d dVar) {
        this.f32777b.setSubscription(dVar);
    }
}
