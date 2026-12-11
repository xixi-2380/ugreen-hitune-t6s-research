package O8;

import Nb.t;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f3910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f3911b;

    public c(t tVar) {
        this.f3910a = tVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f3911b.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f3911b.isDisposed();
    }

    @Override // Nb.t
    public final void onComplete() {
        this.f3910a.onComplete();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        t tVar = this.f3910a;
        try {
            tVar.onError((Throwable) p210q8.e.f37436b.apply(th));
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            tVar.onError(new CompositeException(th, th2));
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        this.f3910a.onNext(obj);
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.f3911b, bVar)) {
            this.f3911b = bVar;
            this.f3910a.onSubscribe(this);
        }
    }
}
