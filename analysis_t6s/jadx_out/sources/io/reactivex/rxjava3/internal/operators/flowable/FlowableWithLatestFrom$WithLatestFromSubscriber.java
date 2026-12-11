package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableWithLatestFrom$WithLatestFromSubscriber<T, U, R> extends AtomicReference<U> implements io.reactivex.rxjava3.operators.a, Ae.d {
    private static final long serialVersionUID = -312246233408980075L;
    final Ob.c combiner;
    final Ae.c downstream;
    final AtomicReference<Ae.d> upstream = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<Ae.d> other = new AtomicReference<>();

    public FlowableWithLatestFrom$WithLatestFromSubscriber(Ae.c cVar, Ob.c cVar2) {
        this.downstream = cVar;
        this.combiner = cVar2;
    }

    @Override // Ae.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        SubscriptionHelper.cancel(this.other);
    }

    @Override // Ae.c
    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onComplete();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (tryOnNext(t3)) {
            return;
        }
        this.upstream.get().request(1L);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dVar);
    }

    public void otherError(Throwable th) {
        SubscriptionHelper.cancel(this.upstream);
        this.downstream.onError(th);
    }

    @Override // Ae.d
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }

    public boolean setOther(Ae.d dVar) {
        return SubscriptionHelper.setOnce(this.other, dVar);
    }

    @Override // io.reactivex.rxjava3.operators.a
    public boolean tryOnNext(T t3) {
        U u3 = get();
        if (u3 != null) {
            try {
                Object objApply = this.combiner.apply(t3, u3);
                Objects.requireNonNull(objApply, "The combiner returned a null value");
                this.downstream.onNext(objApply);
                return true;
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                cancel();
                this.downstream.onError(th);
            }
        }
        return false;
    }
}
