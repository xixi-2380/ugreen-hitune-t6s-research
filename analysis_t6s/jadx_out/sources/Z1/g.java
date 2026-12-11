package Z1;

import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.B;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.P;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements f, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f6450a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0960s f6451b;

    public g(AbstractC0960s abstractC0960s) {
        this.f6451b = abstractC0960s;
        abstractC0960s.a(this);
    }

    @Override // Z1.f
    public final void e(h hVar) {
        this.f6450a.remove(hVar);
    }

    @Override // Z1.f
    public final void f(h hVar) {
        this.f6450a.add(hVar);
        AbstractC0960s abstractC0960s = this.f6451b;
        if (abstractC0960s.b() == Lifecycle$State.DESTROYED) {
            hVar.onDestroy();
        } else if (abstractC0960s.b().isAtLeast(Lifecycle$State.STARTED)) {
            hVar.onStart();
        } else {
            hVar.onStop();
        }
    }

    @P(Lifecycle$Event.ON_DESTROY)
    public void onDestroy(C c) {
        Iterator it = p071f2.n.e(this.f6450a).iterator();
        while (it.hasNext()) {
            ((h) it.next()).onDestroy();
        }
        c.getLifecycle().c(this);
    }

    @P(Lifecycle$Event.ON_START)
    public void onStart(C c) {
        Iterator it = p071f2.n.e(this.f6450a).iterator();
        while (it.hasNext()) {
            ((h) it.next()).onStart();
        }
    }

    @P(Lifecycle$Event.ON_STOP)
    public void onStop(C c) {
        Iterator it = p071f2.n.e(this.f6450a).iterator();
        while (it.hasNext()) {
            ((h) it.next()).onStop();
        }
    }
}
