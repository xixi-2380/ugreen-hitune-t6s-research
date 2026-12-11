package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends Nb.o implements Nb.t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableWindowBoundarySelector$WindowBoundaryMainObserver f32962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.reactivex.rxjava3.subjects.k f32963b;
    public final AtomicReference c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f32964d = new AtomicBoolean();

    public p0(ObservableWindowBoundarySelector$WindowBoundaryMainObserver observableWindowBoundarySelector$WindowBoundaryMainObserver, io.reactivex.rxjava3.subjects.k kVar) {
        this.f32962a = observableWindowBoundarySelector$WindowBoundaryMainObserver;
        this.f32963b = kVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this.c);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.c.get() == DisposableHelper.DISPOSED;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        this.f32963b.subscribe(tVar);
        this.f32964d.set(true);
    }

    @Override // Nb.t
    public final void onComplete() {
        this.f32962a.close(this);
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        if (isDisposed()) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.f32962a.closeError(th);
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        if (DisposableHelper.dispose(this.c)) {
            this.f32962a.close(this);
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this.c, bVar);
    }
}
