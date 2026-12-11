package kotlinx.coroutines.rx3;

import Nb.l;
import Nb.t;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends kotlinx.coroutines.channels.c implements t, l {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35365l = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_subscription$volatile");
    private volatile /* synthetic */ Object _subscription$volatile;

    @Override // kotlinx.coroutines.channels.c
    public final void G() {
        io.reactivex.rxjava3.disposables.b bVar = (io.reactivex.rxjava3.disposables.b) f35365l.getAndSet(this, null);
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // Nb.t
    public final void onComplete() {
        m(null, false);
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        m(th, false);
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        f35365l.set(this, bVar);
    }

    @Override // Nb.l, Nb.A
    public final void onSuccess(Object obj) {
        g(obj);
        m(null, false);
    }
}
