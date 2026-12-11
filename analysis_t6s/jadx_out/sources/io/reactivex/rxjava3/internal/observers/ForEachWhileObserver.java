package io.reactivex.rxjava3.internal.observers;

import Nb.t;
import Ob.i;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ForEachWhileObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final Ob.a onComplete;
    final Ob.g onError;
    final i onNext;

    public ForEachWhileObserver(i iVar, Ob.g gVar, Ob.a aVar) {
        this.onNext = iVar;
        this.onError = gVar;
        this.onComplete = aVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // Nb.t
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        }
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.done = true;
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            com.ugreen.unisdk.h6magic.custom.ota.a.V(new CompositeException(th, th2));
        }
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        try {
            if (this.onNext.test(t3)) {
                return;
            }
            dispose();
            onComplete();
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            dispose();
            onError(th);
        }
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }
}
