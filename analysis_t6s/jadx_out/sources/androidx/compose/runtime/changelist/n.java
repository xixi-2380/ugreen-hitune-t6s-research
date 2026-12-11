package androidx.compose.runtime.changelist;

import androidx.compose.runtime.B0;
import androidx.compose.runtime.C0661b;
import androidx.compose.runtime.InterfaceC0671d;
import androidx.compose.runtime.z0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends C {
    public static final n c = new n(0, 2, 1);

    @Override // androidx.compose.runtime.changelist.C
    public final void a(D d10, InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar) {
        z0 z0Var = (z0) d10.e(1);
        C0661b c0661b = (C0661b) d10.e(0);
        b10.d();
        c0661b.getClass();
        b10.t(z0Var, z0Var.a(c0661b));
        b10.j();
    }

    @Override // androidx.compose.runtime.changelist.C
    public final String c(int i3) {
        if (i3 == 0) {
            return "anchor";
        }
        return i3 == 1 ? "from" : super.c(i3);
    }
}
