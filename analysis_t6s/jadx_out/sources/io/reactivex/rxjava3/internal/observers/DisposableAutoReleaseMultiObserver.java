package io.reactivex.rxjava3.internal.observers;

import Nb.A;
import Nb.InterfaceC0243c;
import Nb.l;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class DisposableAutoReleaseMultiObserver<T> extends AbstractDisposableAutoRelease implements A, l, InterfaceC0243c {
    private static final long serialVersionUID = 8924480688481408726L;
    final Ob.g onSuccess;

    public DisposableAutoReleaseMultiObserver(io.reactivex.rxjava3.disposables.c cVar, Ob.g gVar, Ob.g gVar2, Ob.a aVar) {
        super(cVar, gVar2, aVar);
        this.onSuccess = gVar;
    }

    @Override // Nb.A
    public void onSuccess(T t3) {
        io.reactivex.rxjava3.disposables.b bVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            lazySet(disposableHelper);
            try {
                this.onSuccess.accept(t3);
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            }
        }
        removeSelf();
    }
}
