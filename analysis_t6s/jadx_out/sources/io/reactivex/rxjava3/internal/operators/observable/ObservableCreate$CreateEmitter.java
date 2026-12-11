package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableCreate$CreateEmitter<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.p, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -3434801548987643227L;
    final Nb.t observer;

    public ObservableCreate$CreateEmitter(Nb.t tVar) {
        this.observer = tVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // Nb.p, io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // Nb.f
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        try {
            this.observer.onComplete();
        } finally {
            dispose();
        }
    }

    @Override // Nb.f
    public void onError(Throwable th) {
        if (tryOnError(th)) {
            return;
        }
        com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
    }

    @Override // Nb.f
    public void onNext(T t3) {
        if (t3 == null) {
            onError(io.reactivex.rxjava3.internal.util.d.b("onNext called with a null value."));
        } else {
            if (isDisposed()) {
                return;
            }
            this.observer.onNext(t3);
        }
    }

    public Nb.p serialize() {
        return new ObservableCreate$SerializedEmitter(this);
    }

    @Override // Nb.p
    public void setCancellable(Ob.f fVar) {
        setDisposable(new CancellableDisposable(fVar));
    }

    @Override // Nb.p
    public void setDisposable(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.set(this, bVar);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return D0.c.l(ObservableCreate$CreateEmitter.class.getSimpleName(), "{", super.toString(), "}");
    }

    @Override // Nb.p
    public boolean tryOnError(Throwable th) {
        if (th == null) {
            th = io.reactivex.rxjava3.internal.util.d.b("onError called with a null Throwable.");
        }
        if (isDisposed()) {
            return false;
        }
        try {
            this.observer.onError(th);
            return true;
        } finally {
            dispose();
        }
    }
}
