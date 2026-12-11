package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class M implements InterfaceC0513f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N f9410a;

    public M(N n6) {
        this.f9410a = n6;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC0513f
    public final boolean b(long j) {
        androidx.compose.foundation.text.I i3;
        N n6 = this.f9410a;
        if (n6.j().f12344a.f12237a.length() == 0 || (i3 = n6.f9413d) == null || i3.d() == null) {
            return false;
        }
        N.b(n6, n6.j(), j, false, false, C0523p.f9465d, false);
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC0513f
    public final boolean c(long j, InterfaceC0524q interfaceC0524q) {
        androidx.compose.foundation.text.I i3;
        N n6 = this.f9410a;
        if (n6.j().f12344a.f12237a.length() == 0 || (i3 = n6.f9413d) == null || i3.d() == null) {
            return false;
        }
        androidx.compose.ui.focus.p pVar = n6.f9418i;
        if (pVar != null) {
            pVar.a();
        }
        n6.k = j;
        n6.f9423p = -1;
        n6.g(true);
        N.b(n6, n6.j(), n6.k, true, false, interfaceC0524q, false);
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC0513f
    public final boolean d(long j, InterfaceC0524q interfaceC0524q) {
        androidx.compose.foundation.text.I i3;
        N n6 = this.f9410a;
        if (n6.j().f12344a.f12237a.length() == 0 || (i3 = n6.f9413d) == null || i3.d() == null) {
            return false;
        }
        N n8 = this.f9410a;
        N.b(n8, n8.j(), j, false, false, interfaceC0524q, false);
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC0513f
    public final void a() {
    }
}
