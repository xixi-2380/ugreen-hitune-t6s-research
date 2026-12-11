package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.z;
import io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleCreate$Emitter<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements z, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -2467358622224974244L;
    final A downstream;

    public SingleCreate$Emitter(A a2) {
        this.downstream = a2;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public void onError(Throwable th) {
        if (tryOnError(th)) {
            return;
        }
        com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
    }

    @Override // Nb.z
    public void onSuccess(T t3) {
        io.reactivex.rxjava3.disposables.b andSet;
        io.reactivex.rxjava3.disposables.b bVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper || (andSet = getAndSet(disposableHelper)) == disposableHelper) {
            return;
        }
        try {
            if (t3 == null) {
                this.downstream.onError(io.reactivex.rxjava3.internal.util.d.b("onSuccess called with a null value."));
            } else {
                this.downstream.onSuccess(t3);
            }
            if (andSet != null) {
                andSet.dispose();
            }
        } catch (Throwable th) {
            if (andSet != null) {
                andSet.dispose();
            }
            throw th;
        }
    }

    public void setCancellable(Ob.f fVar) {
        setDisposable(new CancellableDisposable(fVar));
    }

    @Override // Nb.z
    public void setDisposable(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.set(this, bVar);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return D0.c.l(SingleCreate$Emitter.class.getSimpleName(), "{", super.toString(), "}");
    }

    @Override // Nb.z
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
