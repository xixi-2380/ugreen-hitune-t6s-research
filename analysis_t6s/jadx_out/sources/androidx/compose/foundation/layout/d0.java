package androidx.compose.foundation.layout;

import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f8701a = new a0(LayoutOrientation.Horizontal, AbstractC0460k.f8723a, null, 0, SizeMode.Wrap, new C0473y(androidx.compose.ui.b.f11024i));

    public static final androidx.compose.ui.layout.H a(InterfaceC0457h interfaceC0457h, androidx.compose.ui.h hVar, InterfaceC0683j interfaceC0683j) {
        androidx.compose.ui.layout.H h10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-837807694);
        if (kotlin.jvm.internal.h.b(interfaceC0457h, AbstractC0460k.f8723a) && hVar.equals(androidx.compose.ui.b.f11024i)) {
            h10 = f8701a;
        } else {
            c0691n.U(511388516);
            boolean zF = c0691n.f(interfaceC0457h) | c0691n.f(hVar);
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                a0 a0Var = new a0(LayoutOrientation.Horizontal, interfaceC0457h, null, interfaceC0457h.a(), SizeMode.Wrap, new C0473y(hVar));
                c0691n.d0(a0Var);
                objJ = a0Var;
            }
            c0691n.q(false);
            h10 = (androidx.compose.ui.layout.H) objJ;
        }
        c0691n.q(false);
        return h10;
    }
}
