package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableWithLatestFrom$WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements Nb.t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -312246233408980075L;
    final Ob.c combiner;
    final Nb.t downstream;
    final AtomicReference<io.reactivex.rxjava3.disposables.b> upstream = new AtomicReference<>();
    final AtomicReference<io.reactivex.rxjava3.disposables.b> other = new AtomicReference<>();

    public ObservableWithLatestFrom$WithLatestFromObserver(Nb.t tVar, Ob.c cVar) {
        this.downstream = tVar;
        this.combiner = cVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this.other);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    @Override // Nb.t
    public void onComplete() {
        DisposableHelper.dispose(this.other);
        this.downstream.onComplete();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        DisposableHelper.dispose(this.other);
        this.downstream.onError(th);
    }

    @Override // Nb.t
    public void onNext(T t3) {
        U u3 = get();
        if (u3 != null) {
            try {
                Object objApply = this.combiner.apply(t3, u3);
                Objects.requireNonNull(objApply, "The combiner returned a null value");
                this.downstream.onNext(objApply);
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                dispose();
                this.downstream.onError(th);
            }
        }
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this.upstream, bVar);
    }

    public void otherError(Throwable th) {
        DisposableHelper.dispose(this.upstream);
        this.downstream.onError(th);
    }

    public boolean setOther(io.reactivex.rxjava3.disposables.b bVar) {
        return DisposableHelper.setOnce(this.other, bVar);
    }
}
