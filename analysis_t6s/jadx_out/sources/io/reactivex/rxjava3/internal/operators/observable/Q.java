package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Q implements Nb.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.t f32883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E8.h f32884b;
    public final SequentialDisposable c = new SequentialDisposable();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32886e;

    public Q(Nb.t tVar, E8.h hVar) {
        this.f32883a = tVar;
        this.f32884b = hVar;
    }

    @Override // Nb.t
    public final void onComplete() {
        if (this.f32886e) {
            return;
        }
        this.f32886e = true;
        this.f32885d = true;
        this.f32883a.onComplete();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        boolean z10 = this.f32885d;
        Nb.t tVar = this.f32883a;
        if (z10) {
            if (this.f32886e) {
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                return;
            } else {
                tVar.onError(th);
                return;
            }
        }
        this.f32885d = true;
        try {
            ((Nb.r) this.f32884b.apply(th)).subscribe(this);
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            tVar.onError(new CompositeException(th, th2));
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        if (this.f32886e) {
            return;
        }
        this.f32883a.onNext(obj);
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        this.c.replace(bVar);
    }
}
