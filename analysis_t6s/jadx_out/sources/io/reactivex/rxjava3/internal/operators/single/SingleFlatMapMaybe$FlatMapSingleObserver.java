package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.l;
import Nb.m;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleFlatMapMaybe$FlatMapSingleObserver<T, R> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements A, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -5843758257109742742L;
    final l downstream;
    final Ob.h mapper;

    public SingleFlatMapMaybe$FlatMapSingleObserver(l lVar, Ob.h hVar) {
        this.downstream = lVar;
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
            Objects.requireNonNull(objApply, "The mapper returned a null MaybeSource");
            m mVar = (m) objApply;
            if (isDisposed()) {
                return;
            }
            ((Nb.j) mVar).b(new io.reactivex.rxjava3.internal.operators.maybe.c(this, this.downstream, 4));
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            onError(th);
        }
    }
}
