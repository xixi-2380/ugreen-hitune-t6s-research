package p100h8;

import Nb.p;
import Nb.t;
import Ob.f;
import io.reactivex.rxjava3.disposables.b;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements t, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f30815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f30816b;
    public b c;

    public c(p pVar, z zVar) {
        this.f30815a = pVar;
        this.f30816b = zVar;
        pVar.setCancellable(this);
    }

    @Override // Ob.f
    public final void cancel() {
        b bVar = this.c;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f30816b.l0();
    }

    @Override // Nb.t
    public final void onComplete() {
        b bVar = this.c;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f30816b.l0();
        this.f30815a.onComplete();
    }

    @Override // Nb.t
    public final void onError(Throwable e10) {
        h.g(e10, "e");
        b bVar = this.c;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f30816b.l0();
        this.f30815a.tryOnError(e10);
    }

    @Override // Nb.t
    public final void onNext(Object t3) {
        h.g(t3, "t");
        this.f30815a.onNext(t3);
    }

    @Override // Nb.t
    public final void onSubscribe(b d10) {
        h.g(d10, "d");
        this.c = d10;
    }
}
