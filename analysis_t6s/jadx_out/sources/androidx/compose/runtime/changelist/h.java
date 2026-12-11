package androidx.compose.runtime.changelist;

import androidx.compose.runtime.B0;
import androidx.compose.runtime.InterfaceC0671d;
import androidx.compose.runtime.InterfaceC0693o;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends C {
    public static final h c = new h(0, 2, 1);

    @Override // androidx.compose.runtime.changelist.C
    public final void a(D d10, InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar) {
        ((Function1) d10.e(0)).invoke((InterfaceC0693o) d10.e(1));
    }

    @Override // androidx.compose.runtime.changelist.C
    public final String c(int i3) {
        if (i3 == 0) {
            return "anchor";
        }
        return i3 == 1 ? "composition" : super.c(i3);
    }
}
