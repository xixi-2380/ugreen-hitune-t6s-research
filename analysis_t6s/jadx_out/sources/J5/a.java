package J5;

import N7.k;
import android.app.Application;
import androidx.core.view.InterfaceC0897u;
import androidx.core.view.r;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.C0961t;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p011lifecycle.Lifecycle$State;
import kotlinx.coroutines.InterfaceC2117g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements InterfaceC0966y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2908b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i3, Object obj, Object obj2) {
        this.f2907a = i3;
        this.f2908b = obj;
        this.c = obj2;
    }

    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
        switch (this.f2907a) {
            case 0:
                e eVar = (e) this.f2908b;
                B6.a aVar = (B6.a) this.c;
                eVar.getClass();
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    ((Application) eVar.f2916b).unregisterReceiver(aVar);
                    return;
                }
                return;
            case 1:
                r rVar = (r) this.f2908b;
                InterfaceC0897u interfaceC0897u = (InterfaceC0897u) this.c;
                rVar.getClass();
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    rVar.b(interfaceC0897u);
                    return;
                }
                return;
            default:
                C0961t c0961t = (C0961t) this.f2908b;
                InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) this.c;
                k kVar = c0961t.c;
                if (c.getLifecycle().b() == Lifecycle$State.DESTROYED) {
                    interfaceC2117g0.a(null);
                    c0961t.a();
                    return;
                } else if (c.getLifecycle().b().compareTo(c0961t.f13222b) < 0) {
                    kVar.f3773a = true;
                    return;
                } else {
                    if (kVar.f3773a) {
                        if (kVar.f3774b) {
                            throw new IllegalStateException("Cannot resume a finished dispatcher");
                        }
                        kVar.f3773a = false;
                        kVar.a();
                        return;
                    }
                    return;
                }
        }
    }
}
