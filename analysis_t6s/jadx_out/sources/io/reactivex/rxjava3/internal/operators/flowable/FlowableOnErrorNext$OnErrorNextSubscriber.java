package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableOnErrorNext$OnErrorNextSubscriber<T> extends SubscriptionArbiter implements Nb.i {
    private static final long serialVersionUID = 4063763155303814625L;
    boolean done;
    final Ae.c downstream;
    final Ob.h nextSupplier;
    boolean once;
    long produced;

    public FlowableOnErrorNext$OnErrorNextSubscriber(Ae.c cVar, Ob.h hVar) {
        super(false);
        this.downstream = cVar;
        this.nextSupplier = hVar;
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        this.once = true;
        this.downstream.onComplete();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.once) {
            if (this.done) {
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                return;
            } else {
                this.downstream.onError(th);
                return;
            }
        }
        this.once = true;
        try {
            Object objApply = this.nextSupplier.apply(th);
            Objects.requireNonNull(objApply, "The nextSupplier returned a null Publisher");
            Ae.b bVar = (Ae.b) objApply;
            long j = this.produced;
            if (j != 0) {
                produced(j);
            }
            bVar.subscribe(this);
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        if (!this.once) {
            this.produced++;
        }
        this.downstream.onNext(t3);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        setSubscription(dVar);
    }
}
