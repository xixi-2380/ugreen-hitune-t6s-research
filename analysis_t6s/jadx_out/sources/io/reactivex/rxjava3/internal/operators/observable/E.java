package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class E extends Nb.o implements Ob.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.c f32857a;

    public E(com.facebook.imagepipeline.cache.c cVar) {
        this.f32857a = cVar;
    }

    @Override // Ob.j
    public final Object get() {
        Object objCall = this.f32857a.call();
        if (objCall == null) {
            throw io.reactivex.rxjava3.internal.util.d.b("The Callable returned a null value.");
        }
        Throwable th = io.reactivex.rxjava3.internal.util.d.f33081a;
        return objCall;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(tVar);
        tVar.onSubscribe(deferredScalarDisposable);
        if (deferredScalarDisposable.isDisposed()) {
            return;
        }
        try {
            Object objCall = this.f32857a.call();
            if (objCall == null) {
                throw io.reactivex.rxjava3.internal.util.d.b("Callable returned a null value.");
            }
            Throwable th = io.reactivex.rxjava3.internal.util.d.f33081a;
            deferredScalarDisposable.complete(objCall);
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            if (deferredScalarDisposable.isDisposed()) {
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th2);
            } else {
                tVar.onError(th2);
            }
        }
    }
}
