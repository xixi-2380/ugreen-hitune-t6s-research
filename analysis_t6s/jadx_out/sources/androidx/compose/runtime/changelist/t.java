package androidx.compose.runtime.changelist;

import androidx.compose.runtime.B0;
import androidx.compose.runtime.InterfaceC0671d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends C {
    public static final t c = new t(2, 0, 2);

    @Override // androidx.compose.runtime.changelist.C
    public final void a(D d10, InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar) {
        interfaceC0671d.b(d10.d(0), d10.d(1));
    }

    @Override // androidx.compose.runtime.changelist.C
    public final String b(int i3) {
        if (i3 == 0) {
            return "removeIndex";
        }
        return i3 == 1 ? "count" : super.b(i3);
    }
}
