package io.reactivex.rxjava3.internal.observers;

import Nb.t;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class DisposableAutoReleaseObserver<T> extends AbstractDisposableAutoRelease implements t {
    private static final long serialVersionUID = 8924480688481408726L;
    final Ob.g onNext;

    public DisposableAutoReleaseObserver(io.reactivex.rxjava3.disposables.c cVar, Ob.g gVar, Ob.g gVar2, Ob.a aVar) {
        super(cVar, gVar2, aVar);
        this.onNext = gVar;
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (get() != DisposableHelper.DISPOSED) {
            try {
                this.onNext.accept(t3);
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                get().dispose();
                onError(th);
            }
        }
    }
}
