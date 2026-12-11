package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableOnBackpressureReduceWith$BackpressureReduceWithSubscriber<T, R> extends AbstractBackpressureThrottlingSubscriber<T, R> {
    private static final long serialVersionUID = 8255923705960622424L;
    final Ob.c reducer;
    final Ob.j supplier;

    public FlowableOnBackpressureReduceWith$BackpressureReduceWithSubscriber(Ae.c cVar, Ob.j jVar, Ob.c cVar2) {
        super(cVar);
        this.reducer = cVar2;
        this.supplier = jVar;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.AbstractBackpressureThrottlingSubscriber, Ae.c
    public void onNext(T t3) {
        R andSet = this.current.get();
        if (andSet != null) {
            andSet = this.current.getAndSet(null);
        }
        try {
            if (andSet == null) {
                AtomicReference<R> atomicReference = this.current;
                Ob.c cVar = this.reducer;
                Object obj = this.supplier.get();
                Objects.requireNonNull(obj, "The supplier returned a null value");
                Object objApply = cVar.apply(obj, t3);
                Objects.requireNonNull(objApply, "The reducer returned a null value");
                atomicReference.lazySet((R) objApply);
            } else {
                AtomicReference<R> atomicReference2 = this.current;
                Object objApply2 = this.reducer.apply(andSet, t3);
                Objects.requireNonNull(objApply2, "The reducer returned a null value");
                atomicReference2.lazySet((R) objApply2);
            }
            drain();
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.upstream.cancel();
            onError(th);
        }
    }
}
