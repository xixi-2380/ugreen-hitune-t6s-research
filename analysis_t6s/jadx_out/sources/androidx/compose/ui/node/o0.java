package androidx.compose.ui.node;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.InterfaceC0671d;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o0 implements InterfaceC0671d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f11740b = new ArrayList();
    public Object c;

    public o0(B b10) {
        this.f11739a = b10;
        this.c = b10;
    }

    @Override // androidx.compose.runtime.InterfaceC0671d
    public final void a(int i3, int i10, int i11) {
        ((B) this.c).E(i3, i10, i11);
    }

    @Override // androidx.compose.runtime.InterfaceC0671d
    public final void b(int i3, int i10) {
        ((B) this.c).J(i3, i10);
    }

    @Override // androidx.compose.runtime.InterfaceC0671d
    public final /* bridge */ /* synthetic */ void c(int i3, Object obj) {
    }

    @Override // androidx.compose.runtime.InterfaceC0671d
    public final void d(int i3, Object obj) {
        ((B) this.c).u(i3, (B) obj);
    }

    @Override // androidx.compose.runtime.InterfaceC0671d
    public final void e(Object obj) {
        this.f11740b.add(this.c);
        this.c = obj;
    }

    @Override // androidx.compose.runtime.InterfaceC0671d
    public final void f() {
        ArrayList arrayList = this.f11740b;
        if (arrayList.isEmpty()) {
            C0663c.U("empty stack");
            throw null;
        }
        this.c = arrayList.remove(arrayList.size() - 1);
    }

    public final void g() {
        this.f11740b.clear();
        this.c = this.f11739a;
        ((B) this.f11739a).I();
    }

    @Override // androidx.compose.runtime.InterfaceC0671d
    public final Object getCurrent() {
        return this.c;
    }

    public final void h() {
        f0 f0Var = ((B) this.f11739a).j;
        if (f0Var != null) {
            ((androidx.compose.ui.platform.r) f0Var).u();
        }
    }
}
