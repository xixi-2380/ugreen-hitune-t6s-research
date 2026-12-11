package io.reactivex.rxjava3.internal.observers;

import Nb.t;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class LambdaObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -7251123623727029452L;
    final Ob.a onComplete;
    final Ob.g onError;
    final Ob.g onNext;
    final Ob.g onSubscribe;

    public LambdaObserver(Ob.g gVar, Ob.g gVar2, Ob.a aVar, Ob.g gVar3) {
        this.onNext = gVar;
        this.onError = gVar2;
        this.onComplete = aVar;
        this.onSubscribe = gVar3;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != io.reactivex.rxjava3.internal.functions.c.f32734e;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // Nb.t
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        }
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        if (isDisposed()) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            com.ugreen.unisdk.h6magic.custom.ota.a.V(new CompositeException(th, th2));
        }
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (isDisposed()) {
            return;
        }
        try {
            this.onNext.accept(t3);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            get().dispose();
            onError(th);
        }
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                bVar.dispose();
                onError(th);
            }
        }
    }
}
