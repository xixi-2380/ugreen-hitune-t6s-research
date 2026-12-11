package com.jakewharton.rxrelay3;

import Nb.t;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class PublishRelay$PublishDisposable<T> extends AtomicBoolean implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 3562861878281475070L;
    final t downstream;
    final c parent;

    public PublishRelay$PublishDisposable(t tVar, c cVar) {
        this.downstream = tVar;
        this.parent = cVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (compareAndSet(false, true)) {
            this.parent.x(this);
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return get();
    }

    public void onNext(T t3) {
        if (get()) {
            return;
        }
        this.downstream.onNext(t3);
    }
}
