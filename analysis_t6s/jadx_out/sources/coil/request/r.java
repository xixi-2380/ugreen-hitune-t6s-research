package coil.request;

import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.C;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.InterfaceC2117g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil.i f14436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f14437b;
    public final p205q1.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0960s f14438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC2117g0 f14439e;

    public r(coil.i iVar, j jVar, p205q1.a aVar, AbstractC0960s abstractC0960s, InterfaceC2117g0 interfaceC2117g0) {
        this.f14436a = iVar;
        this.f14437b = jVar;
        this.c = aVar;
        this.f14438d = abstractC0960s;
        this.f14439e = interfaceC2117g0;
    }

    @Override // coil.request.o
    public final void l() {
        p205q1.a aVar = this.c;
        if (aVar.f37355b.isAttachedToWindow()) {
            return;
        }
        s sVarC = coil.util.k.c(aVar.f37355b);
        r rVar = sVarC.f14442d;
        if (rVar != null) {
            AbstractC0960s abstractC0960s = rVar.f14438d;
            rVar.f14439e.a(null);
            p205q1.a aVar2 = rVar.c;
            if (aVar2 != null) {
                abstractC0960s.c(aVar2);
            }
            abstractC0960s.c(rVar);
        }
        sVarC.f14442d = this;
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onDestroy(C c) {
        coil.util.k.c(this.c.f37355b).a();
    }

    @Override // coil.request.o
    public final void start() {
        AbstractC0960s abstractC0960s = this.f14438d;
        abstractC0960s.a(this);
        p205q1.a aVar = this.c;
        if (aVar != null) {
            abstractC0960s.c(aVar);
            abstractC0960s.a(aVar);
        }
        s sVarC = coil.util.k.c(aVar.f37355b);
        r rVar = sVarC.f14442d;
        if (rVar != null) {
            AbstractC0960s abstractC0960s2 = rVar.f14438d;
            rVar.f14439e.a(null);
            p205q1.a aVar2 = rVar.c;
            if (aVar2 != null) {
                abstractC0960s2.c(aVar2);
            }
            abstractC0960s2.c(rVar);
        }
        sVarC.f14442d = this;
    }
}
