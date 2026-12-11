package J5;

import androidx.p011lifecycle.AbstractC0950h;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.B;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.C0945c;
import androidx.p011lifecycle.C0947e;
import androidx.p011lifecycle.InterfaceC0949g;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p012savedstate.f;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements InterfaceC0966y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2909a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2910b;
    public final Object c;

    public b(InterfaceC0949g defaultLifecycleObserver, InterfaceC0966y interfaceC0966y) {
        h.g(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f2910b = defaultLifecycleObserver;
        this.c = interfaceC0966y;
    }

    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
        switch (this.f2909a) {
            case 0:
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    ((e) this.c).d();
                    ((AbstractC0960s) this.f2910b).c(this);
                    return;
                }
                return;
            case 1:
                InterfaceC0949g interfaceC0949g = (InterfaceC0949g) this.f2910b;
                switch (AbstractC0950h.f13208a[lifecycle$Event.ordinal()]) {
                    case 1:
                        interfaceC0949g.a(c);
                        break;
                    case 2:
                        interfaceC0949g.onStart(c);
                        break;
                    case 3:
                        interfaceC0949g.c(c);
                        break;
                    case 4:
                        interfaceC0949g.d(c);
                        break;
                    case 5:
                        interfaceC0949g.onStop(c);
                        break;
                    case 6:
                        interfaceC0949g.onDestroy(c);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                InterfaceC0966y interfaceC0966y = (InterfaceC0966y) this.c;
                if (interfaceC0966y != null) {
                    interfaceC0966y.onStateChanged(c, lifecycle$Event);
                    return;
                }
                return;
            case 2:
                if (lifecycle$Event == Lifecycle$Event.ON_START) {
                    ((AbstractC0960s) this.f2910b).c(this);
                    ((f) this.c).d();
                    return;
                }
                return;
            default:
                HashMap map = ((C0945c) this.c).f13191a;
                List list = (List) map.get(lifecycle$Event);
                Object obj = this.f2910b;
                C0945c.a(list, c, lifecycle$Event, obj);
                C0945c.a((List) map.get(Lifecycle$Event.ON_ANY), c, lifecycle$Event, obj);
                return;
        }
    }

    public b(B b10) {
        this.f2910b = b10;
        C0947e c0947e = C0947e.c;
        Class<?> cls = b10.getClass();
        C0945c c0945c = (C0945c) c0947e.f13198a.get(cls);
        this.c = c0945c == null ? c0947e.a(cls, null) : c0945c;
    }

    public b(AbstractC0960s abstractC0960s, f fVar) {
        this.f2910b = abstractC0960s;
        this.c = fVar;
    }

    public b(e eVar, AbstractC0960s abstractC0960s) {
        this.c = eVar;
        this.f2910b = abstractC0960s;
    }
}
