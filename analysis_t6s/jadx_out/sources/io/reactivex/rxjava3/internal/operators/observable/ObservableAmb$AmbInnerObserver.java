package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableAmb$AmbInnerObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.t {
    private static final long serialVersionUID = -1185974347409665484L;
    final Nb.t downstream;
    final int index;
    final C1868b parent;
    boolean won;

    public ObservableAmb$AmbInnerObserver(C1868b c1868b, int i3, Nb.t tVar) {
        this.parent = c1868b;
        this.index = i3;
        this.downstream = tVar;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // Nb.t
    public void onComplete() {
        if (this.won) {
            this.downstream.onComplete();
        } else if (this.parent.a(this.index)) {
            this.won = true;
            this.downstream.onComplete();
        }
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        if (this.won) {
            this.downstream.onError(th);
        } else if (!this.parent.a(this.index)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.won = true;
            this.downstream.onError(th);
        }
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (this.won) {
            this.downstream.onNext(t3);
        } else if (!this.parent.a(this.index)) {
            get().dispose();
        } else {
            this.won = true;
            this.downstream.onNext(t3);
        }
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }
}
