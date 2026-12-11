package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class MaybeOnErrorNext$OnErrorNextMaybeObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.l, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 2026620218879969836L;
    final Nb.l downstream;
    final Ob.h resumeFunction;

    public MaybeOnErrorNext$OnErrorNextMaybeObserver(Nb.l lVar, Ob.h hVar) {
        this.downstream = lVar;
        this.resumeFunction = hVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // Nb.l
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // Nb.l, Nb.A
    public void onError(Throwable th) {
        try {
            Object objApply = this.resumeFunction.apply(th);
            Objects.requireNonNull(objApply, "The resumeFunction returned a null MaybeSource");
            Nb.m mVar = (Nb.m) objApply;
            DisposableHelper.replace(this, null);
            ((Nb.j) mVar).b(new c(this.downstream, this, 2));
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // Nb.l, Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Nb.l, Nb.A
    public void onSuccess(T t3) {
        this.downstream.onSuccess(t3);
    }
}
