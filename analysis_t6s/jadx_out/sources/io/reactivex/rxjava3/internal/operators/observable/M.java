package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class M implements Nb.t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.A f32872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f32873b;
    public Object c;

    public M(Nb.A a2) {
        this.f32872a = a2;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f32873b.dispose();
        this.f32873b = DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32873b == DisposableHelper.DISPOSED;
    }

    @Override // Nb.t
    public final void onComplete() {
        this.f32873b = DisposableHelper.DISPOSED;
        Object obj = this.c;
        Nb.A a2 = this.f32872a;
        if (obj == null) {
            a2.onSuccess(0);
        } else {
            this.c = null;
            a2.onSuccess(obj);
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        this.f32873b = DisposableHelper.DISPOSED;
        this.c = null;
        this.f32872a.onError(th);
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        this.c = obj;
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.f32873b, bVar)) {
            this.f32873b = bVar;
            this.f32872a.onSubscribe(this);
        }
    }
}
