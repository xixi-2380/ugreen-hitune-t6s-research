package androidx.compose.animation;

import androidx.compose.animation.core.AbstractC0375c;
import androidx.compose.animation.core.InterfaceC0394w;
import androidx.compose.animation.core.Z;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.Q0;
import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class K {
    public static final Q0 a(long j, InterfaceC0394w interfaceC0394w, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-451899108);
        androidx.compose.ui.graphics.colorspace.c cVarF = C0737u.f(j);
        c0691n.U(1157296644);
        boolean zF = c0691n.f(cVarF);
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = (Z) r.f8295a.invoke(C0737u.f(j));
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        Q0 q0C = AbstractC0375c.c(new C0737u(j), (Z) objJ, interfaceC0394w, null, "ColorAnimation", c0691n, 576, 8);
        c0691n.q(false);
        return q0C;
    }
}
