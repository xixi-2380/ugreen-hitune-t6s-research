package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableMapNotification$MapNotificationSubscriber<T, R> extends SinglePostCompleteSubscriber<T, R> {
    private static final long serialVersionUID = 2757120512858778108L;
    final Ob.j onCompleteSupplier;
    final Ob.h onErrorMapper;
    final Ob.h onNextMapper;

    public FlowableMapNotification$MapNotificationSubscriber(Ae.c cVar, Ob.h hVar, Ob.h hVar2, Ob.j jVar) {
        super(cVar);
        this.onNextMapper = hVar;
        this.onErrorMapper = hVar2;
        this.onCompleteSupplier = jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, Ae.c
    public void onComplete() {
        try {
            Object obj = this.onCompleteSupplier.get();
            Objects.requireNonNull(obj, "The onComplete publisher returned is null");
            complete(obj);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.downstream.onError(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, Ae.c
    public void onError(Throwable th) {
        try {
            Object objApply = this.onErrorMapper.apply(th);
            Objects.requireNonNull(objApply, "The onError publisher returned is null");
            complete(objApply);
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, Ae.c
    public void onNext(T t3) {
        try {
            Object objApply = this.onNextMapper.apply(t3);
            Objects.requireNonNull(objApply, "The onNext publisher returned is null");
            this.produced++;
            this.downstream.onNext(objApply);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.downstream.onError(th);
        }
    }
}
