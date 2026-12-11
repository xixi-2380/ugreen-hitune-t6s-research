package p113i6;

import Nb.A;
import Nb.p;
import Nb.z;
import io.reactivex.rxjava3.disposables.b;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import p058e3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements A, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f31095a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31096b;
    public final /* synthetic */ Object c;

    public k(Object obj, int i3) {
        this.f31096b = i3;
        this.c = obj;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this.f31095a);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f31095a.get() == DisposableHelper.DISPOSED;
    }

    @Override // Nb.A
    public final void onError(Throwable th) {
        switch (this.f31096b) {
            case 0:
                ((z) this.c).tryOnError(th);
                break;
            default:
                ((p) this.c).tryOnError(th);
                break;
        }
    }

    @Override // Nb.A
    public final void onSubscribe(b bVar) {
        a.D(this.f31095a, bVar, getClass());
    }

    @Override // Nb.A
    public final void onSuccess(Object obj) {
        switch (this.f31096b) {
            case 0:
                ((z) this.c).onSuccess(obj);
                break;
            default:
                p pVar = (p) this.c;
                pVar.onNext(obj);
                pVar.onComplete();
                break;
        }
    }
}
