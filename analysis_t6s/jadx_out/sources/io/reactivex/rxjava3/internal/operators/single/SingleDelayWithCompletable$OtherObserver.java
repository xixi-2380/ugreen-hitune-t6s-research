package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.C;
import Nb.InterfaceC0243c;
import Nb.y;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleDelayWithCompletable$OtherObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements InterfaceC0243c, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -8565274649390031272L;
    final A downstream;
    final C source;

    public SingleDelayWithCompletable$OtherObserver(A a2, C c) {
        this.downstream = a2;
        this.source = c;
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
        ((y) this.source).e(new io.reactivex.rxjava3.internal.observers.g(this, this.downstream, 0));
    }

    @Override // Nb.InterfaceC0243c
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Nb.InterfaceC0243c
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }
}
