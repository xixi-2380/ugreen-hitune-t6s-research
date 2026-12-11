package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1883q implements Nb.t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.t f32965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ob.g f32966b;
    public final Ob.g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ob.a f32967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f32968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32969f;

    public C1883q(Nb.t tVar, Ob.g gVar, Ob.g gVar2, Ob.a aVar) {
        this.f32965a = tVar;
        this.f32966b = gVar;
        this.c = gVar2;
        this.f32967d = aVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f32968e.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32968e.isDisposed();
    }

    @Override // Nb.t
    public final void onComplete() {
        if (this.f32969f) {
            return;
        }
        try {
            this.f32967d.run();
            this.f32969f = true;
            this.f32965a.onComplete();
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            onError(th);
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        if (this.f32969f) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.f32969f = true;
        try {
            this.c.accept(th);
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            th = new CompositeException(th, th2);
        }
        this.f32965a.onError(th);
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        if (this.f32969f) {
            return;
        }
        try {
            this.f32966b.accept(obj);
            this.f32965a.onNext(obj);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.f32968e.dispose();
            onError(th);
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.f32968e, bVar)) {
            this.f32968e = bVar;
            this.f32965a.onSubscribe(this);
        }
    }
}
