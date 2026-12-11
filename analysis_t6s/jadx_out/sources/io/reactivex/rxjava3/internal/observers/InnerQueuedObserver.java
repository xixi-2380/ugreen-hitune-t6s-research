package io.reactivex.rxjava3.internal.observers;

import Nb.t;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import io.reactivex.rxjava3.operators.h;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class InnerQueuedObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -5417183359794346637L;
    volatile boolean done;
    int fusionMode;
    final f parent;
    final int prefetch;
    io.reactivex.rxjava3.operators.g queue;

    public InnerQueuedObserver(f fVar, int i3) {
        this.parent = fVar;
        this.prefetch = i3;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public boolean isDone() {
        return this.done;
    }

    @Override // Nb.t
    public void onComplete() {
        this.parent.innerComplete(this);
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        this.parent.innerError(this, th);
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t3);
        } else {
            this.parent.drain();
        }
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            if (bVar instanceof io.reactivex.rxjava3.operators.b) {
                io.reactivex.rxjava3.operators.b bVar2 = (io.reactivex.rxjava3.operators.b) bVar;
                int iRequestFusion = bVar2.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = bVar2;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = bVar2;
                    return;
                }
            }
            int i3 = -this.prefetch;
            this.queue = i3 < 0 ? new h(-i3) : new SpscArrayQueue(i3);
        }
    }

    public io.reactivex.rxjava3.operators.g queue() {
        return this.queue;
    }

    public void setDone() {
        this.done = true;
    }
}
