package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableFlatMap$InnerObserver<T, U> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.t {
    private static final long serialVersionUID = -4606175640614850599L;
    volatile boolean done;
    int fusionMode;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    final long f32877id;
    final ObservableFlatMap$MergeObserver<T, U> parent;
    volatile io.reactivex.rxjava3.operators.g queue;

    public ObservableFlatMap$InnerObserver(ObservableFlatMap$MergeObserver<T, U> observableFlatMap$MergeObserver, long j) {
        this.f32877id = j;
        this.parent = observableFlatMap$MergeObserver;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // Nb.t
    public void onComplete() {
        this.done = true;
        this.parent.drain();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        if (this.parent.errors.tryAddThrowableOrReport(th)) {
            ObservableFlatMap$MergeObserver<T, U> observableFlatMap$MergeObserver = this.parent;
            if (!observableFlatMap$MergeObserver.delayErrors) {
                observableFlatMap$MergeObserver.disposeAll();
            }
            this.done = true;
            this.parent.drain();
        }
    }

    @Override // Nb.t
    public void onNext(U u3) {
        if (this.fusionMode == 0) {
            this.parent.tryEmit(u3, this);
        } else {
            this.parent.drain();
        }
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar) && (bVar instanceof io.reactivex.rxjava3.operators.b)) {
            io.reactivex.rxjava3.operators.b bVar2 = (io.reactivex.rxjava3.operators.b) bVar;
            int iRequestFusion = bVar2.requestFusion(7);
            if (iRequestFusion == 1) {
                this.fusionMode = iRequestFusion;
                this.queue = bVar2;
                this.done = true;
                this.parent.drain();
                return;
            }
            if (iRequestFusion == 2) {
                this.fusionMode = iRequestFusion;
                this.queue = bVar2;
            }
        }
    }
}
