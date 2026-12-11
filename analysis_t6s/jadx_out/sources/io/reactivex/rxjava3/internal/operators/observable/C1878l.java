package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1878l implements Nb.t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.t f32942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32943b;
    public final TimeUnit c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nb.w f32944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f32945e;

    public C1878l(Nb.t tVar, long j, TimeUnit timeUnit, Nb.w wVar) {
        this.f32942a = tVar;
        this.f32943b = j;
        this.c = timeUnit;
        this.f32944d = wVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f32945e.dispose();
        this.f32944d.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32944d.isDisposed();
    }

    @Override // Nb.t
    public final void onComplete() {
        this.f32944d.b(new n0(this, 2), this.f32943b, this.c);
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        this.f32944d.b(new f0(1, this, th), 0L, this.c);
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        this.f32944d.b(new f0(2, this, obj), this.f32943b, this.c);
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.f32945e, bVar)) {
            this.f32945e = bVar;
            this.f32942a.onSubscribe(this);
        }
    }
}
