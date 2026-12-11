package io.reactivex.rxjava3.internal.operators.parallel;

import Ae.d;
import Ob.c;
import com.facebook.imagepipeline.nativecode.b;
import io.reactivex.rxjava3.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ParallelReduce$ParallelReduceSubscriber<T, R> extends DeferredScalarSubscriber<T, R> {
    private static final long serialVersionUID = 8200530050639449080L;
    R accumulator;
    boolean done;
    final c reducer;

    public ParallelReduce$ParallelReduceSubscriber(Ae.c cVar, R r3, c cVar2) {
        super(cVar);
        this.accumulator = r3;
        this.reducer = cVar2;
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.DeferredScalarSubscriber, io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription, io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, Ae.d
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.DeferredScalarSubscriber, Ae.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        R r3 = this.accumulator;
        this.accumulator = null;
        complete(r3);
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.DeferredScalarSubscriber, Ae.c
    public void onError(Throwable th) {
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.done = true;
        this.accumulator = null;
        this.downstream.onError(th);
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.DeferredScalarSubscriber, Ae.c
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        try {
            R r3 = (R) this.reducer.apply(this.accumulator, t3);
            Objects.requireNonNull(r3, "The reducer returned a null value");
            this.accumulator = r3;
        } catch (Throwable th) {
            b.j0(th);
            cancel();
            onError(th);
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.DeferredScalarSubscriber, Ae.c
    public void onSubscribe(d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            dVar.request(Long.MAX_VALUE);
        }
    }
}
