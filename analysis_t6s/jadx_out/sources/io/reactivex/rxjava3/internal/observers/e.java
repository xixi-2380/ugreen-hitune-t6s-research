package io.reactivex.rxjava3.internal.observers;

import Nb.t;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f32747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ob.g f32748b;
    public final Ob.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f32749d;

    public e(t tVar, Ob.g gVar, Ob.a aVar) {
        this.f32747a = tVar;
        this.f32748b = gVar;
        this.c = aVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        io.reactivex.rxjava3.disposables.b bVar = this.f32749d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f32749d = disposableHelper;
            try {
                this.c.run();
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            }
            bVar.dispose();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32749d.isDisposed();
    }

    @Override // Nb.t
    public final void onComplete() {
        io.reactivex.rxjava3.disposables.b bVar = this.f32749d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f32749d = disposableHelper;
            this.f32747a.onComplete();
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        io.reactivex.rxjava3.disposables.b bVar = this.f32749d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.f32749d = disposableHelper;
            this.f32747a.onError(th);
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        this.f32747a.onNext(obj);
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        t tVar = this.f32747a;
        try {
            this.f32748b.accept(bVar);
            if (DisposableHelper.validate(this.f32749d, bVar)) {
                this.f32749d = bVar;
                tVar.onSubscribe(this);
            }
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            bVar.dispose();
            this.f32749d = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th, tVar);
        }
    }
}
