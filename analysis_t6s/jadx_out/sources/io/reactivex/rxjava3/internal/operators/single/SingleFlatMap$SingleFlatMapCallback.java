package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.C;
import Nb.y;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleFlatMap$SingleFlatMapCallback<T, R> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements A, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 3258103020495908596L;
    final A downstream;
    final Ob.h mapper;

    public SingleFlatMap$SingleFlatMapCallback(A a2, Ob.h hVar) {
        this.downstream = a2;
        this.mapper = hVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // Nb.A
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Nb.A
    public void onSuccess(T t3) {
        try {
            Object objApply = this.mapper.apply(t3);
            Objects.requireNonNull(objApply, "The single returned by the mapper is null");
            C c = (C) objApply;
            if (isDisposed()) {
                return;
            }
            ((y) c).e(new io.reactivex.rxjava3.internal.observers.g(this, this.downstream, 2));
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.downstream.onError(th);
        }
    }
}
