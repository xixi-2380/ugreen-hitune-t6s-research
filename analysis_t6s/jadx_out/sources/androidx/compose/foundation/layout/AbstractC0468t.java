package androidx.compose.foundation.layout;

import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0468t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f8775a = new a0(LayoutOrientation.Vertical, null, AbstractC0460k.c, 0, SizeMode.Wrap, new C0472x(androidx.compose.ui.b.f11025l));

    public static final androidx.compose.ui.layout.H a(InterfaceC0459j interfaceC0459j, androidx.compose.ui.g gVar, InterfaceC0683j interfaceC0683j) {
        androidx.compose.ui.layout.H h10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(1089876336);
        if (kotlin.jvm.internal.h.b(interfaceC0459j, AbstractC0460k.c) && gVar.equals(androidx.compose.ui.b.f11025l)) {
            h10 = f8775a;
        } else {
            c0691n.U(511388516);
            boolean zF = c0691n.f(interfaceC0459j) | c0691n.f(gVar);
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                a0 a0Var = new a0(LayoutOrientation.Vertical, null, interfaceC0459j, interfaceC0459j.a(), SizeMode.Wrap, new C0472x(gVar));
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
