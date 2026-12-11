package io.reactivex.rxjava3.internal.operators.completable;

import Nb.A;
import Nb.InterfaceC0243c;
import Nb.l;
import b3.s;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements InterfaceC0243c, io.reactivex.rxjava3.disposables.b, A, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f32764b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f32765d;

    public /* synthetic */ g(l lVar, Object obj, int i3) {
        this.f32763a = i3;
        this.c = lVar;
        this.f32765d = obj;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        switch (this.f32763a) {
            case 0:
                try {
                    ((h) this.f32765d).f32769e.run();
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                }
                this.f32764b.dispose();
                break;
            case 1:
                io.reactivex.rxjava3.disposables.b bVar = this.f32764b;
                this.f32764b = DisposableHelper.DISPOSED;
                bVar.dispose();
                break;
            case 2:
                io.reactivex.rxjava3.disposables.b bVar2 = this.f32764b;
                this.f32764b = DisposableHelper.DISPOSED;
                bVar2.dispose();
                break;
            default:
                this.f32764b.dispose();
                break;
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        switch (this.f32763a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f32764b.isDisposed();
    }

    @Override // Nb.InterfaceC0243c
    public void onComplete() {
        switch (this.f32763a) {
            case 0:
                InterfaceC0243c interfaceC0243c = (InterfaceC0243c) this.c;
                h hVar = (h) this.f32765d;
                if (this.f32764b != DisposableHelper.DISPOSED) {
                    try {
                        hVar.f32768d.run();
                        interfaceC0243c.onComplete();
                    } catch (Throwable th) {
                        com.facebook.imagepipeline.nativecode.b.j0(th);
                        interfaceC0243c.onError(th);
                        return;
                    }
                    break;
                }
                break;
            case 1:
            default:
                ((l) this.c).onComplete();
                break;
            case 2:
                ((l) this.c).onComplete();
                break;
        }
    }

    @Override // Nb.InterfaceC0243c
    public final void onError(Throwable th) {
        switch (this.f32763a) {
            case 0:
                h hVar = (h) this.f32765d;
                if (this.f32764b != DisposableHelper.DISPOSED) {
                    try {
                        hVar.c.accept(th);
                    } catch (Throwable th2) {
                        com.facebook.imagepipeline.nativecode.b.j0(th2);
                        th = new CompositeException(th, th2);
                    }
                    ((InterfaceC0243c) this.c).onError(th);
                } else {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                }
                break;
            case 1:
                ((l) this.c).onError(th);
                break;
            case 2:
                ((l) this.c).onError(th);
                break;
            default:
                l lVar = (l) this.c;
                try {
                    Object objApply = ((M8.e) this.f32765d).apply(th);
                    Objects.requireNonNull(objApply, "The itemSupplier returned a null value");
                    lVar.onSuccess(objApply);
                } catch (Throwable th3) {
                    com.facebook.imagepipeline.nativecode.b.j0(th3);
                    lVar.onError(new CompositeException(th, th3));
                }
                break;
        }
    }

    @Override // Nb.InterfaceC0243c
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f32763a) {
            case 0:
                InterfaceC0243c interfaceC0243c = (InterfaceC0243c) this.c;
                try {
                    ((h) this.f32765d).f32767b.accept(bVar);
                    if (DisposableHelper.validate(this.f32764b, bVar)) {
                        this.f32764b = bVar;
                        interfaceC0243c.onSubscribe(this);
                    }
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    bVar.dispose();
                    this.f32764b = DisposableHelper.DISPOSED;
                    EmptyDisposable.error(th, interfaceC0243c);
                    return;
                }
                break;
            case 1:
                if (DisposableHelper.validate(this.f32764b, bVar)) {
                    this.f32764b = bVar;
                    ((l) this.c).onSubscribe(this);
                }
                break;
            case 2:
                if (DisposableHelper.validate(this.f32764b, bVar)) {
                    this.f32764b = bVar;
                    ((l) this.c).onSubscribe(this);
                }
                break;
            default:
                if (DisposableHelper.validate(this.f32764b, bVar)) {
                    this.f32764b = bVar;
                    ((l) this.c).onSubscribe(this);
                }
                break;
        }
    }

    @Override // Nb.A
    public void onSuccess(Object obj) {
        switch (this.f32763a) {
            case 1:
                l lVar = (l) this.c;
                try {
                    if (!((s) this.f32765d).test(obj)) {
                        lVar.onComplete();
                    } else {
                        lVar.onSuccess(obj);
                    }
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    lVar.onError(th);
                    return;
                }
                break;
            case 2:
                l lVar2 = (l) this.c;
                try {
                    Object objApply = ((Ob.h) this.f32765d).apply(obj);
                    Objects.requireNonNull(objApply, "The mapper returned a null item");
                    lVar2.onSuccess(objApply);
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    lVar2.onError(th2);
                    return;
                }
                break;
            default:
                ((l) this.c).onSuccess(obj);
                break;
        }
    }

    public g(h hVar, InterfaceC0243c interfaceC0243c) {
        this.f32763a = 0;
        this.f32765d = hVar;
        this.c = interfaceC0243c;
    }
}
