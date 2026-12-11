package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1879m implements Nb.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SequentialDisposable f32949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nb.t f32950b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1880n f32951d;

    public C1879m(C1880n c1880n, SequentialDisposable sequentialDisposable, Nb.t tVar) {
        this.f32951d = c1880n;
        this.f32949a = sequentialDisposable;
        this.f32950b = tVar;
    }

    @Override // Nb.t
    public final void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        ((Nb.o) this.f32951d.f32955b).subscribe(new b0(this, 1));
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        if (this.c) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.c = true;
            this.f32950b.onError(th);
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        onComplete();
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        this.f32949a.update(bVar);
    }
}
