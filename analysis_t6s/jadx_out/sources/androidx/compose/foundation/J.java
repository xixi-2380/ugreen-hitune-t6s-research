package androidx.compose.foundation;

import androidx.compose.ui.node.InterfaceC0782n;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J extends androidx.compose.ui.o implements androidx.compose.ui.modifier.e, InterfaceC0782n {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8354n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.compose.ui.node.Y f8355o;

    @Override // androidx.compose.ui.node.InterfaceC0782n
    public final void u(androidx.compose.ui.node.Y y6) {
        this.f8355o = y6;
        if (this.f8354n) {
            if (!y6.O0().f11766m) {
                Function1 function1 = this.f11766m ? (Function1) a(I.f8353a) : null;
                if (function1 != null) {
                    function1.invoke(null);
                    return;
                }
                return;
            }
            androidx.compose.ui.node.Y y10 = this.f8355o;
            if (y10 == null || !y10.O0().f11766m) {
                return;
            }
            Function1 function2 = this.f11766m ? (Function1) a(I.f8353a) : null;
            if (function2 != null) {
                function2.invoke(this.f8355o);
            }
        }
    }
}
