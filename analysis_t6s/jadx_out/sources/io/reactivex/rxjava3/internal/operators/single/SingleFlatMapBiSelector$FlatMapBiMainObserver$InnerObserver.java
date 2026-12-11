package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleFlatMapBiSelector$FlatMapBiMainObserver$InnerObserver<T, U, R> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements A {
    private static final long serialVersionUID = -2897979525538174559L;
    final A downstream;
    final Ob.c resultSelector;
    T value;

    public SingleFlatMapBiSelector$FlatMapBiMainObserver$InnerObserver(A a2, Ob.c cVar) {
        this.downstream = a2;
        this.resultSelector = cVar;
    }

    @Override // Nb.A
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // Nb.A
    public void onSuccess(U u3) {
        T t3 = this.value;
        this.value = null;
        try {
            Object objApply = this.resultSelector.apply(t3, u3);
            Objects.requireNonNull(objApply, "The resultSelector returned a null value");
            this.downstream.onSuccess(objApply);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.downstream.onError(th);
        }
    }
}
