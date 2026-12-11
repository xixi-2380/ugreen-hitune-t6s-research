package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableOnBackpressureReduce$BackpressureReduceSubscriber<T> extends AbstractBackpressureThrottlingSubscriber<T, T> {
    private static final long serialVersionUID = 821363947659780367L;
    final Ob.c reducer;

    public FlowableOnBackpressureReduce$BackpressureReduceSubscriber(Ae.c cVar, Ob.c cVar2) {
        super(cVar);
        this.reducer = cVar2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.rxjava3.internal.operators.flowable.AbstractBackpressureThrottlingSubscriber, Ae.c
    public void onNext(T t3) {
        Object andSet = this.current.get();
        if (andSet != null) {
            andSet = this.current.getAndSet(null);
        }
        if (andSet == null) {
            this.current.lazySet((R) t3);
        } else {
            try {
                AtomicReference<R> atomicReference = this.current;
                Object objApply = this.reducer.apply(andSet, t3);
                Objects.requireNonNull(objApply, "The reducer returned a null value");
                atomicReference.lazySet((R) objApply);
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                this.upstream.cancel();
                onError(th);
                return;
            }
        }
        drain();
    }
}
