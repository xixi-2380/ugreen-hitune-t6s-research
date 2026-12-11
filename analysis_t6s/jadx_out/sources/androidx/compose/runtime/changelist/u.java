package androidx.compose.runtime.changelist;

import androidx.compose.runtime.B0;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.InterfaceC0671d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends C {
    public static final u c = new u(0, 0, 3);

    @Override // androidx.compose.runtime.changelist.C
    public final void a(D d10, InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar) {
        if (b10.f10615n != 0) {
            C0663c.u("Cannot reset when inserting");
            throw null;
        }
        b10.y();
        b10.f10620s = 0;
        b10.f10621t = b10.m() - b10.f10611h;
        b10.f10612i = 0;
        b10.j = 0;
        b10.f10616o = 0;
    }
}
