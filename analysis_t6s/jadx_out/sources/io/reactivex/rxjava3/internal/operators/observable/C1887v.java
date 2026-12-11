package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1887v implements Nb.t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f32988b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f32990e;

    public /* synthetic */ C1887v(Object obj, int i3) {
        this.f32987a = i3;
        this.f32990e = obj;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        switch (this.f32987a) {
            case 0:
                this.f32988b.dispose();
                break;
            case 1:
                this.f32988b.dispose();
                break;
            default:
                this.f32988b.dispose();
                break;
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        switch (this.f32987a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f32988b.isDisposed();
    }

    @Override // Nb.t
    public final void onComplete() {
        switch (this.f32987a) {
            case 0:
                if (!this.f32989d) {
                    this.f32989d = true;
                    ((Nb.l) this.f32990e).onComplete();
                }
                break;
            case 1:
                Nb.A a2 = (Nb.A) this.f32990e;
                if (!this.f32989d) {
                    this.f32989d = true;
                    a2.onError(new NoSuchElementException());
                }
                break;
            default:
                if (!this.f32989d) {
                    this.f32989d = true;
                    this.f32988b.dispose();
                    ((Nb.t) this.f32990e).onComplete();
                }
                break;
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        switch (this.f32987a) {
            case 0:
                if (!this.f32989d) {
                    this.f32989d = true;
                    ((Nb.l) this.f32990e).onError(th);
                } else {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                }
                break;
            case 1:
                if (!this.f32989d) {
                    this.f32989d = true;
                    ((Nb.A) this.f32990e).onError(th);
                } else {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                }
                break;
            default:
                if (!this.f32989d) {
                    this.f32989d = true;
                    this.f32988b.dispose();
                    ((Nb.t) this.f32990e).onError(th);
                } else {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                }
                break;
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        switch (this.f32987a) {
            case 0:
                if (!this.f32989d) {
                    long j = this.c;
                    if (j != 0) {
                        this.c = j + 1;
                    } else {
                        this.f32989d = true;
                        this.f32988b.dispose();
                        ((Nb.l) this.f32990e).onSuccess(obj);
                    }
                    break;
                }
                break;
            case 1:
                if (!this.f32989d) {
                    long j2 = this.c;
                    if (j2 != 0) {
                        this.c = j2 + 1;
                    } else {
                        this.f32989d = true;
                        this.f32988b.dispose();
                        ((Nb.A) this.f32990e).onSuccess(obj);
                    }
                    break;
                }
                break;
            default:
                if (!this.f32989d) {
                    long j3 = this.c;
                    long j9 = j3 - 1;
                    this.c = j9;
                    if (j3 > 0) {
                        boolean z10 = j9 == 0;
                        ((Nb.t) this.f32990e).onNext(obj);
                        if (z10) {
                            onComplete();
                        }
                    }
                }
                break;
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f32987a) {
            case 0:
                if (DisposableHelper.validate(this.f32988b, bVar)) {
                    this.f32988b = bVar;
                    ((Nb.l) this.f32990e).onSubscribe(this);
                }
                break;
            case 1:
                if (DisposableHelper.validate(this.f32988b, bVar)) {
                    this.f32988b = bVar;
                    ((Nb.A) this.f32990e).onSubscribe(this);
                }
                break;
            default:
                Nb.t tVar = (Nb.t) this.f32990e;
                if (DisposableHelper.validate(this.f32988b, bVar)) {
                    this.f32988b = bVar;
                    if (this.c != 0) {
                        tVar.onSubscribe(this);
                    } else {
                        this.f32989d = true;
                        bVar.dispose();
                        EmptyDisposable.complete(tVar);
                    }
                }
                break;
        }
    }

    public C1887v(Nb.t tVar) {
        this.f32987a = 2;
        this.f32990e = tVar;
        this.c = 1L;
    }
}
