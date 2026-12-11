package io.reactivex.rxjava3.internal.operators.completable;

import Nb.InterfaceC0242b;
import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class CompletableCreate$Emitter extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements InterfaceC0242b, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -2467358622224974244L;
    final InterfaceC0243c downstream;

    public CompletableCreate$Emitter(InterfaceC0243c interfaceC0243c) {
        this.downstream = interfaceC0243c;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // Nb.InterfaceC0242b, io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // Nb.InterfaceC0242b
    public void onComplete() {
        io.reactivex.rxjava3.disposables.b andSet;
        io.reactivex.rxjava3.disposables.b bVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper || (andSet = getAndSet(disposableHelper)) == disposableHelper) {
            return;
        }
        try {
            this.downstream.onComplete();
        } finally {
            if (andSet != null) {
                andSet.dispose();
            }
        }
    }

    @Override // Nb.InterfaceC0242b
    public void onError(Throwable th) {
        if (tryOnError(th)) {
            return;
        }
        com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
    }

    @Override // Nb.InterfaceC0242b
    public void setCancellable(Ob.f fVar) {
        setDisposable(new CancellableDisposable(fVar));
    }

    public void setDisposable(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.set(this, bVar);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return D0.c.l(CompletableCreate$Emitter.class.getSimpleName(), "{", super.toString(), "}");
    }

    @Override // Nb.InterfaceC0242b
    public boolean tryOnError(Throwable th) {
        io.reactivex.rxjava3.disposables.b andSet;
        if (th == null) {
            th = io.reactivex.rxjava3.internal.util.d.b("onError called with a null Throwable.");
        }
        io.reactivex.rxjava3.disposables.b bVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper || (andSet = getAndSet(disposableHelper)) == disposableHelper) {
            return false;
        }
        try {
            this.downstream.onError(th);
        } finally {
            if (andSet != null) {
                andSet.dispose();
            }
        }
    }
}
