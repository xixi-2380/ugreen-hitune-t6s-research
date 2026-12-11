package p098h6;

import H4.j;
import Nb.o;
import Nb.x;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble3.exceptions.BleException;
import com.swmansion.rnscreens.Y;
import e6.b;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import p019b6.c;
import p019b6.g;
import p045d6.InterfaceC1747c;
import p045d6.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements InterfaceC1747c, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f30801b;
    public d c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Future f30803e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y f30802d = new Y(11);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f30804f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BleException f30805g = null;

    public e(String str, i iVar, ExecutorService executorService, x xVar) {
        this.f30800a = str;
        this.f30801b = iVar;
        this.f30803e = executorService.submit(new j(6, this, xVar, str));
    }

    @Override // p045d6.InterfaceC1747c
    public final void a() {
        this.c.dispose();
        this.c = null;
        d(new BleDisconnectedException(this.f30800a, -1));
    }

    @Override // p098h6.a
    public final synchronized o b(c cVar) {
        if (this.f30804f) {
            return new C1869c(new p095h3.c(2, this, cVar), 1);
        }
        return o.f(this.f30805g);
    }

    @Override // p045d6.InterfaceC1747c
    public final void c() {
        o oVar = this.f30801b.f30052b;
        d dVar = new d(this, 0);
        oVar.subscribe(dVar);
        this.c = dVar;
    }

    public final synchronized void d(BleException bleException) {
        if (this.f30805g != null) {
            return;
        }
        g.e(3, bleException, "Connection operations queue to be terminated (%s)", b.c(this.f30800a));
        this.f30804f = false;
        this.f30805g = bleException;
        this.f30803e.cancel(true);
    }
}
