package io.reactivex.rxjava3.internal.operators.completable;

import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class CompletableDoFinally$DoFinallyObserver extends AtomicInteger implements InterfaceC0243c, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 4109457741734051389L;
    final InterfaceC0243c downstream;
    final Ob.a onFinally;
    io.reactivex.rxjava3.disposables.b upstream;

    public CompletableDoFinally$DoFinallyObserver(InterfaceC0243c interfaceC0243c, Ob.a aVar) {
        this.downstream = interfaceC0243c;
        this.onFinally = aVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.upstream.dispose();
        runFinally();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // Nb.InterfaceC0243c
    public void onComplete() {
        this.downstream.onComplete();
        runFinally();
    }

    @Override // Nb.InterfaceC0243c
    public void onError(Throwable th) {
        this.downstream.onError(th);
        runFinally();
    }

    @Override // Nb.InterfaceC0243c
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    public void runFinally() {
        if (compareAndSet(0, 1)) {
            try {
                this.onFinally.run();
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            }
        }
    }
}
