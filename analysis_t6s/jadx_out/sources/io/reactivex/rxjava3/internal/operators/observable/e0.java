package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 implements Nb.t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f32920b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f32921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f32922e;

    public /* synthetic */ e0(Nb.t tVar, Ob.i iVar, int i3) {
        this.f32919a = i3;
        this.f32921d = tVar;
        this.f32922e = iVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        switch (this.f32919a) {
            case 0:
                this.f32920b.dispose();
                break;
            case 1:
                this.f32920b.dispose();
                break;
            default:
                this.f32920b.dispose();
                break;
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        switch (this.f32919a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f32920b.isDisposed();
    }

    @Override // Nb.t
    public final void onComplete() {
        switch (this.f32919a) {
            case 0:
                Nb.A a2 = (Nb.A) this.f32921d;
                if (!this.c) {
                    this.c = true;
                    Object obj = this.f32922e;
                    this.f32922e = null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        a2.onError(new NoSuchElementException());
                    } else {
                        a2.onSuccess(obj);
                    }
                    break;
                }
                break;
            case 1:
                if (!this.c) {
                    this.c = true;
                    ((Nb.t) this.f32921d).onComplete();
                }
                break;
            default:
                if (!this.c) {
                    this.c = true;
                    ((Nb.t) this.f32921d).onComplete();
                    break;
                }
                break;
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        switch (this.f32919a) {
            case 0:
                if (!this.c) {
                    this.c = true;
                    ((Nb.A) this.f32921d).onError(th);
                } else {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                }
                break;
            case 1:
                if (!this.c) {
                    this.c = true;
                    ((Nb.t) this.f32921d).onError(th);
                } else {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                }
                break;
            default:
                if (!this.c) {
                    this.c = true;
                    ((Nb.t) this.f32921d).onError(th);
                } else {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                }
                break;
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        switch (this.f32919a) {
            case 0:
                if (!this.c) {
                    if (this.f32922e == null) {
                        this.f32922e = obj;
                    } else {
                        this.c = true;
                        this.f32920b.dispose();
                        ((Nb.A) this.f32921d).onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    }
                    break;
                }
                break;
            case 1:
                Nb.t tVar = (Nb.t) this.f32921d;
                if (!this.c) {
                    tVar.onNext(obj);
                    try {
                        if (((A.n) this.f32922e).test(obj)) {
                            this.c = true;
                            this.f32920b.dispose();
                            tVar.onComplete();
                        }
                    } catch (Throwable th) {
                        com.facebook.imagepipeline.nativecode.b.j0(th);
                        this.f32920b.dispose();
                        onError(th);
                        return;
                    }
                }
                break;
            default:
                Nb.t tVar2 = (Nb.t) this.f32921d;
                if (!this.c) {
                    try {
                        if (!((Ob.i) this.f32922e).test(obj)) {
                            this.c = true;
                            this.f32920b.dispose();
                            tVar2.onComplete();
                        } else {
                            tVar2.onNext(obj);
                        }
                    } catch (Throwable th2) {
                        com.facebook.imagepipeline.nativecode.b.j0(th2);
                        this.f32920b.dispose();
                        onError(th2);
                    }
                    break;
                }
                break;
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f32919a) {
            case 0:
                if (DisposableHelper.validate(this.f32920b, bVar)) {
                    this.f32920b = bVar;
                    ((Nb.A) this.f32921d).onSubscribe(this);
                }
                break;
            case 1:
                if (DisposableHelper.validate(this.f32920b, bVar)) {
                    this.f32920b = bVar;
                    ((Nb.t) this.f32921d).onSubscribe(this);
                }
                break;
            default:
                if (DisposableHelper.validate(this.f32920b, bVar)) {
                    this.f32920b = bVar;
                    ((Nb.t) this.f32921d).onSubscribe(this);
                }
                break;
        }
    }

    public e0(Nb.A a2) {
        this.f32919a = 0;
        this.f32921d = a2;
    }
}
