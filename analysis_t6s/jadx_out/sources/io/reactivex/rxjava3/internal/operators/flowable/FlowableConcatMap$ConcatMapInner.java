package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableConcatMap$ConcatMapInner<R> extends SubscriptionArbiter implements Nb.i {
    private static final long serialVersionUID = 897683679971470653L;
    final InterfaceC1858e parent;
    long produced;

    public FlowableConcatMap$ConcatMapInner(InterfaceC1858e interfaceC1858e) {
        super(false);
        this.parent = interfaceC1858e;
    }

    @Override // Ae.c
    public void onComplete() {
        long j = this.produced;
        if (j != 0) {
            this.produced = 0L;
            produced(j);
        }
        this.parent.innerComplete();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        long j = this.produced;
        if (j != 0) {
            this.produced = 0L;
            produced(j);
        }
        this.parent.innerError(th);
    }

    @Override // Ae.c
    public void onNext(R r3) {
        this.produced++;
        this.parent.innerNext(r3);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        setSubscription(dVar);
    }
}
