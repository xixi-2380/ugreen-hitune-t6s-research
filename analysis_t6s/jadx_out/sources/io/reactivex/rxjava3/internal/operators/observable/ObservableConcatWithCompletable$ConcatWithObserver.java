package io.reactivex.rxjava3.internal.operators.observable;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableConcatWithCompletable$ConcatWithObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.t, InterfaceC0243c, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -1953724749712440952L;
    final Nb.t downstream;
    boolean inCompletable;
    Nb.e other;

    public ObservableConcatWithCompletable$ConcatWithObserver(Nb.t tVar, Nb.e eVar) {
        this.downstream = tVar;
        this.other = eVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // Nb.t
    public void onComplete() {
        if (this.inCompletable) {
            this.downstream.onComplete();
            return;
        }
        this.inCompletable = true;
        DisposableHelper.replace(this, null);
        Nb.e eVar = this.other;
        this.other = null;
        ((AbstractC0241a) eVar).g(this);
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Nb.t
    public void onNext(T t3) {
        this.downstream.onNext(t3);
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (!DisposableHelper.setOnce(this, bVar) || this.inCompletable) {
            return;
        }
        this.downstream.onSubscribe(this);
    }
}
