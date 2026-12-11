package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableCache$CacheDisposable<T> extends AtomicInteger implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 6770240836423125754L;
    volatile boolean disposed;
    final Nb.t downstream;
    long index;
    AbstractC1871e node;
    int offset;
    final AbstractC1872f parent;

    public ObservableCache$CacheDisposable(Nb.t tVar, AbstractC1872f abstractC1872f) {
        this.downstream = tVar;
        throw null;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        throw null;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.disposed;
    }
}
