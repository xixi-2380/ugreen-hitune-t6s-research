package androidx.compose.runtime.changelist;

import androidx.compose.runtime.B0;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.InterfaceC0671d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends C {
    public static final j c = new j(0, 0, 3);

    @Override // androidx.compose.runtime.changelist.C
    public final void a(D d10, InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar) {
        while (true) {
            int i3 = b10.f10622u;
            if ((i3 < 0 && b10.f10621t > 0) || i3 == 0) {
                break;
            }
            b10.C();
            int i10 = b10.f10622u;
            if (C0663c.m(b10.p(i10), b10.f10606b)) {
                interfaceC0671d.f();
            }
            b10.i();
        }
        b10.i();
    }
}
