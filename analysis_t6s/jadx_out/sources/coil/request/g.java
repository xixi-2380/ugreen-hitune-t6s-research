package coil.request;

import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.B;
import androidx.p011lifecycle.InterfaceC0949g;
import androidx.p011lifecycle.Lifecycle$State;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC0960s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f14361b = new g();
    public static final f c = new f();

    @Override // androidx.p011lifecycle.AbstractC0960s
    public final void a(B b10) {
        if (!(b10 instanceof InterfaceC0949g)) {
            throw new IllegalArgumentException((b10 + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        InterfaceC0949g interfaceC0949g = (InterfaceC0949g) b10;
        f fVar = c;
        interfaceC0949g.a(fVar);
        interfaceC0949g.onStart(fVar);
        interfaceC0949g.c(fVar);
    }

    @Override // androidx.p011lifecycle.AbstractC0960s
    public final Lifecycle$State b() {
        return Lifecycle$State.RESUMED;
    }

    public final String toString() {
        return "coil.request.GlobalLifecycle";
    }

    @Override // androidx.p011lifecycle.AbstractC0960s
    public final void c(B b10) {
    }
}
