package io.reactivex.rxjava3.subjects;

import Nb.t;
import io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class AsyncSubject$AsyncDisposable<T> extends DeferredScalarDisposable<T> {
    private static final long serialVersionUID = 5629876084736248016L;
    final a parent;

    public AsyncSubject$AsyncDisposable(t tVar, a aVar) {
        super(tVar);
    }

    @Override // io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable, io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (tryDispose()) {
            throw null;
        }
    }

    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        if (isDisposed()) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.downstream.onError(th);
        }
    }
}
