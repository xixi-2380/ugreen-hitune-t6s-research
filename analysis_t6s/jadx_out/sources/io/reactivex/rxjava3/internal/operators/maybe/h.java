package io.reactivex.rxjava3.internal.operators.maybe;

import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements Nb.l, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0243c f32838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f32839b;

    public h(InterfaceC0243c interfaceC0243c) {
        this.f32838a = interfaceC0243c;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f32839b.dispose();
        this.f32839b = DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32839b.isDisposed();
    }

    @Override // Nb.l
    public final void onComplete() {
        this.f32839b = DisposableHelper.DISPOSED;
        this.f32838a.onComplete();
    }

    @Override // Nb.l, Nb.A
    public final void onError(Throwable th) {
        this.f32839b = DisposableHelper.DISPOSED;
        this.f32838a.onError(th);
    }

    @Override // Nb.l, Nb.A
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.f32839b, bVar)) {
            this.f32839b = bVar;
            this.f32838a.onSubscribe(this);
        }
    }

    @Override // Nb.l, Nb.A
    public final void onSuccess(Object obj) {
        this.f32839b = DisposableHelper.DISPOSED;
        this.f32838a.onComplete();
    }
}
