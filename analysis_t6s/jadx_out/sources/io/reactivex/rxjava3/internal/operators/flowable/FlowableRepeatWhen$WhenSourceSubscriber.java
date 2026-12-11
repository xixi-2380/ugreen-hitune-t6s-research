package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class FlowableRepeatWhen$WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements Nb.i {
    private static final long serialVersionUID = -5604623027276966720L;
    protected final Ae.c downstream;
    protected final io.reactivex.rxjava3.processors.c processor;
    private long produced;
    protected final Ae.d receiver;

    public FlowableRepeatWhen$WhenSourceSubscriber(Ae.c cVar, io.reactivex.rxjava3.processors.c cVar2, Ae.d dVar) {
        super(false);
        this.downstream = cVar;
        this.processor = cVar2;
        this.receiver = dVar;
    }

    public final void again(U u3) {
        setSubscription(EmptySubscription.INSTANCE);
        long j = this.produced;
        if (j != 0) {
            this.produced = 0L;
            produced(j);
        }
        this.receiver.request(1L);
        this.processor.onNext(u3);
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter, Ae.d
    public final void cancel() {
        super.cancel();
        this.receiver.cancel();
    }

    public abstract /* synthetic */ void onComplete();

    public abstract /* synthetic */ void onError(Throwable th);

    @Override // Ae.c
    public final void onNext(T t3) {
        this.produced++;
        this.downstream.onNext(t3);
    }

    @Override // Ae.c
    public final void onSubscribe(Ae.d dVar) {
        setSubscription(dVar);
    }
}
