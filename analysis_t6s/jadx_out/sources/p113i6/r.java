package p113i6;

import Nb.p;
import Nb.t;
import Ob.f;
import com.ugreen.aiaudio.vendor.joygem.s;
import io.reactivex.rxjava3.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements t, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f31109a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f31110b;
    public final s c;

    public r(p pVar, s sVar) {
        this.f31110b = pVar;
        this.c = sVar;
        pVar.setCancellable(this);
    }

    @Override // Ob.f
    public final synchronized void cancel() {
        this.f31109a.set(true);
    }

    @Override // Nb.t
    public final void onComplete() {
        this.c.b();
        this.f31110b.onComplete();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        this.c.b();
        this.f31110b.tryOnError(th);
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        this.f31110b.onNext(obj);
    }

    @Override // Nb.t
    public final void onSubscribe(b bVar) {
    }
}
