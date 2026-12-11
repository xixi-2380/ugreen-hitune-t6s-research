package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableSkipLast$SkipLastObserver<T> extends ArrayDeque<T> implements Nb.t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -3807491841935125653L;
    final Nb.t downstream;
    final int skip;
    io.reactivex.rxjava3.disposables.b upstream;

    public ObservableSkipLast$SkipLastObserver(Nb.t tVar, int i3) {
        super(i3);
        this.downstream = tVar;
        this.skip = i3;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.upstream.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // Nb.t
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (this.skip == size()) {
            this.downstream.onNext(poll());
        }
        offer(t3);
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
