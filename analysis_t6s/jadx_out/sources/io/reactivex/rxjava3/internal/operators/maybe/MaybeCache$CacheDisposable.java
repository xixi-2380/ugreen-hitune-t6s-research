package io.reactivex.rxjava3.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class MaybeCache$CacheDisposable<T> extends AtomicReference<a> implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -5791853038359966195L;
    final Nb.l downstream;

    public MaybeCache$CacheDisposable(Nb.l lVar, a aVar) {
        super(aVar);
        this.downstream = lVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (getAndSet(null) != null) {
            throw new ClassCastException();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return get() == null;
    }
}
