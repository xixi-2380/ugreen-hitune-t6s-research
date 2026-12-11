package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleCache$CacheDisposable<T> extends AtomicBoolean implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 7514387411091976596L;
    final A downstream;
    final a parent;

    public SingleCache$CacheDisposable(A a2, a aVar) {
        this.downstream = a2;
        this.parent = aVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (compareAndSet(false, true)) {
            this.parent.j(this);
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return get();
    }
}
