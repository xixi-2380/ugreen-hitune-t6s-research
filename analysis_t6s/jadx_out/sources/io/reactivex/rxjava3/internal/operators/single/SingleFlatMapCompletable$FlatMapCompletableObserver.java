package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleFlatMapCompletable$FlatMapCompletableObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements A, InterfaceC0243c, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -2177128922851101253L;
    final InterfaceC0243c downstream;
    final Ob.h mapper;

    public SingleFlatMapCompletable$FlatMapCompletableObserver(InterfaceC0243c interfaceC0243c, Ob.h hVar) {
        this.downstream = interfaceC0243c;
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

    @Override // Nb.InterfaceC0243c
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // Nb.A
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.replace(this, bVar);
    }

    @Override // Nb.A
    public void onSuccess(T t3) {
        try {
            Object objApply = this.mapper.apply(t3);
            Objects.requireNonNull(objApply, "The mapper returned a null CompletableSource");
            Nb.e eVar = (Nb.e) objApply;
            if (isDisposed()) {
                return;
            }
            ((AbstractC0241a) eVar).g(this);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            onError(th);
        }
    }
}
