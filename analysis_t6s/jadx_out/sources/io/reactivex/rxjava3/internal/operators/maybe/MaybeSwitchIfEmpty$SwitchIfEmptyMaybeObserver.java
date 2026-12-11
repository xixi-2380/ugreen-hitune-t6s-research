package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class MaybeSwitchIfEmpty$SwitchIfEmptyMaybeObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.l, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -2223459372976438024L;
    final Nb.l downstream;
    final Nb.m other;

    public MaybeSwitchIfEmpty$SwitchIfEmptyMaybeObserver(Nb.l lVar, Nb.m mVar) {
        this.downstream = lVar;
        this.other = mVar;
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
        io.reactivex.rxjava3.disposables.b bVar = get();
        if (bVar == DisposableHelper.DISPOSED || !compareAndSet(bVar, null)) {
            return;
        }
        ((Nb.j) this.other).b(new c(this.downstream, this, 3));
    }

    @Override // Nb.l, Nb.A
    public void onError(Throwable th) {
        this.downstream.onError(th);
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
