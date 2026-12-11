package io.reactivex.rxjava3.internal.observers;

import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class EmptyCompletableObserver extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements InterfaceC0243c, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -7545121636549663526L;

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return false;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // Nb.InterfaceC0243c
    public void onComplete() {
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // Nb.InterfaceC0243c
    public void onError(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        com.ugreen.unisdk.h6magic.custom.ota.a.V(new OnErrorNotImplementedException(th));
    }

    @Override // Nb.InterfaceC0243c
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }
}
