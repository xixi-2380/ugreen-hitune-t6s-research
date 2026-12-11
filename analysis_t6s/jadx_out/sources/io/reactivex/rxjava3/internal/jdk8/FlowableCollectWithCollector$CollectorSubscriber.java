package io.reactivex.rxjava3.internal.jdk8;

import Ae.c;
import Ae.d;
import Nb.i;
import com.facebook.imagepipeline.nativecode.b;
import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableCollectWithCollector$CollectorSubscriber<T, A, R> extends DeferredScalarSubscription<R> implements i {
    private static final long serialVersionUID = -229544830565448758L;
    final BiConsumer<A, T> accumulator;
    A container;
    boolean done;
    final Function<A, R> finisher;
    d upstream;

    public FlowableCollectWithCollector$CollectorSubscriber(c cVar, A a2, BiConsumer<A, T> biConsumer, Function<A, R> function) {
        super(cVar);
        this.container = a2;
        this.accumulator = biConsumer;
        this.finisher = function;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription, io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, Ae.d
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        this.upstream = SubscriptionHelper.CANCELLED;
        A a2 = this.container;
        this.container = null;
        try {
            R rApply = this.finisher.apply(a2);
            Objects.requireNonNull(rApply, "The finisher returned a null value");
            complete(rApply);
        } catch (Throwable th) {
            b.j0(th);
            this.downstream.onError(th);
        }
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.done = true;
        this.upstream = SubscriptionHelper.CANCELLED;
        this.container = null;
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        try {
            this.accumulator.accept(this.container, t3);
        } catch (Throwable th) {
            b.j0(th);
            this.upstream.cancel();
            onError(th);
        }
    }

    @Override // Ae.c
    public void onSubscribe(d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            dVar.request(Long.MAX_VALUE);
        }
    }
}
