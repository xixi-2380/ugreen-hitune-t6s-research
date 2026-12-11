package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.C;
import Nb.y;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleResumeNext$ResumeMainSingleObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements A, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -5314538511045349925L;
    final A downstream;
    final Ob.h nextFunction;

    public SingleResumeNext$ResumeMainSingleObserver(A a2, Ob.h hVar) {
        this.downstream = a2;
        this.nextFunction = hVar;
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
        try {
            Object objApply = this.nextFunction.apply(th);
            Objects.requireNonNull(objApply, "The nextFunction returned a null SingleSource.");
            ((y) ((C) objApply)).e(new io.reactivex.rxjava3.internal.observers.g(this, this.downstream, 0));
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Nb.A
    public void onSuccess(T t3) {
        this.downstream.onSuccess(t3);
    }
}
