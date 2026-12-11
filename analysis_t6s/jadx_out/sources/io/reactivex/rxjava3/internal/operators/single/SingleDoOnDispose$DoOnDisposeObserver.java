package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleDoOnDispose$DoOnDisposeObserver<T> extends AtomicReference<Ob.a> implements A, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -8583764624474935784L;
    final A downstream;
    io.reactivex.rxjava3.disposables.b upstream;

    public SingleDoOnDispose$DoOnDisposeObserver(A a2, Ob.a aVar) {
        this.downstream = a2;
        lazySet(aVar);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        Ob.a andSet = getAndSet(null);
        if (andSet != null) {
            try {
                andSet.run();
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            }
            this.upstream.dispose();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // Nb.A
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Nb.A
    public void onSuccess(T t3) {
        this.downstream.onSuccess(t3);
    }
}
