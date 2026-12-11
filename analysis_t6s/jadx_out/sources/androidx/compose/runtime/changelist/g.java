package androidx.compose.runtime.changelist;

import androidx.compose.runtime.B0;
import androidx.compose.runtime.InterfaceC0671d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends C {
    public static final g c = new g(0, 1, 1);

    @Override // androidx.compose.runtime.changelist.C
    public final void a(D d10, InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar) {
        for (Object obj : (Object[]) d10.e(0)) {
            interfaceC0671d.e(obj);
        }
    }

    @Override // androidx.compose.runtime.changelist.C
    public final String c(int i3) {
        return i3 == 0 ? "nodes" : super.c(i3);
    }
}
