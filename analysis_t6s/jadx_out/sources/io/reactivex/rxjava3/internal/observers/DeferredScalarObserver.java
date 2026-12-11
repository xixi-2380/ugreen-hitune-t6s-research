package io.reactivex.rxjava3.internal.observers;

import Nb.t;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class DeferredScalarObserver<T, R> extends DeferredScalarDisposable<R> implements t {
    private static final long serialVersionUID = -266195175408988651L;
    protected io.reactivex.rxjava3.disposables.b upstream;

    public DeferredScalarObserver(t tVar) {
        super(tVar);
    }

    @Override // io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable, io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.b
    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    @Override // Nb.t
    public void onComplete() {
        T t3 = this.value;
        if (t3 == null) {
            complete();
        } else {
            this.value = null;
            complete(t3);
        }
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        this.value = null;
        error(th);
    }

    @Override // Nb.t
    public abstract /* synthetic */ void onNext(Object obj);

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
