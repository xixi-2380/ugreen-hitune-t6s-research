package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1885t implements Nb.t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.t f32978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32979b;
    public io.reactivex.rxjava3.disposables.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f32980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32981e;

    public C1885t(Nb.t tVar, boolean z10) {
        this.f32978a = tVar;
        this.f32979b = z10;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.c.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // Nb.t
    public final void onComplete() {
        if (this.f32981e) {
            return;
        }
        this.f32981e = true;
        boolean z10 = this.f32979b;
        Nb.t tVar = this.f32978a;
        if (z10) {
            tVar.onError(new NoSuchElementException());
        } else {
            tVar.onComplete();
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        if (this.f32981e) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.f32981e = true;
            this.f32978a.onError(th);
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        if (this.f32981e) {
            return;
        }
        long j = this.f32980d;
        if (j != 0) {
            this.f32980d = j + 1;
            return;
        }
        this.f32981e = true;
        this.c.dispose();
        Nb.t tVar = this.f32978a;
        tVar.onNext(obj);
        tVar.onComplete();
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.c, bVar)) {
            this.c = bVar;
            this.f32978a.onSubscribe(this);
        }
    }
}
