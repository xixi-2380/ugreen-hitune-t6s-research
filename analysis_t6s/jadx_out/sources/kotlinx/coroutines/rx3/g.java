package kotlinx.coroutines.rx3;

import Nb.t;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.channels.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f35359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f35360b;

    public g(p pVar, AtomicReference atomicReference) {
        this.f35359a = pVar;
        this.f35360b = atomicReference;
    }

    @Override // Nb.t
    public final void onComplete() {
        this.f35359a.q(null);
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        this.f35359a.q(th);
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        try {
            l.h(this.f35359a, obj);
        } catch (InterruptedException unused) {
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        AtomicReference atomicReference;
        do {
            atomicReference = this.f35360b;
            if (atomicReference.compareAndSet(null, bVar)) {
                return;
            }
        } while (atomicReference.get() == null);
        bVar.dispose();
    }
}
