package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends AbstractC1854a {
    public final p206q2.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f32821d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Nb.g gVar) {
        super(gVar);
        p206q2.a aVar = io.reactivex.rxjava3.internal.functions.c.f32735f;
        this.c = aVar;
        this.f32821d = 3L;
    }

    @Override // Nb.g
    public final void c(Nb.i iVar) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        iVar.onSubscribe(subscriptionArbiter);
        new FlowableRetryPredicate$RetrySubscriber(iVar, this.f32821d, this.c, subscriptionArbiter, this.f32800b).subscribeNext();
    }
}
