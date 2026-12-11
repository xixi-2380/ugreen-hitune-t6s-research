package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableOnErrorReturn$OnErrorReturnSubscriber<T> extends SinglePostCompleteSubscriber<T, T> {
    private static final long serialVersionUID = -3740826063558713822L;
    final Ob.h valueSupplier;

    public FlowableOnErrorReturn$OnErrorReturnSubscriber(Ae.c cVar, Ob.h hVar) {
        super(cVar);
        this.valueSupplier = hVar;
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, Ae.c
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, Ae.c
    public void onError(Throwable th) {
        try {
            Object objApply = this.valueSupplier.apply(th);
            Objects.requireNonNull(objApply, "The valueSupplier returned a null value");
            complete(objApply);
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, Ae.c
    public void onNext(T t3) {
        this.produced++;
        this.downstream.onNext(t3);
    }
}
