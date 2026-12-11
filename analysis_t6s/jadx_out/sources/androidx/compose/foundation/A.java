package androidx.compose.foundation;

import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final A f8320b = new A(0);
    public static final A c = new A(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8321a;

    public /* synthetic */ A(int i3) {
        this.f8321a = i3;
    }

    @Override // androidx.compose.foundation.O
    public final P a(androidx.compose.foundation.interaction.l lVar, C0691n c0691n) {
        switch (this.f8321a) {
            case 0:
                c0691n.U(1683566979);
                InterfaceC0662b0 interfaceC0662b0C = androidx.compose.foundation.interaction.h.c(lVar, c0691n, 0);
                InterfaceC0662b0 interfaceC0662b0B = androidx.compose.foundation.interaction.h.b(lVar, c0691n);
                InterfaceC0662b0 interfaceC0662b0A = androidx.compose.foundation.interaction.h.a(lVar, c0691n, 0);
                c0691n.U(1157296644);
                boolean zF = c0691n.f(lVar);
                Object objJ = c0691n.J();
                if (zF || objJ == C0681i.f10754a) {
                    objJ = new C0535z(interfaceC0662b0C, interfaceC0662b0B, interfaceC0662b0A);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                C0535z c0535z = (C0535z) objJ;
                c0691n.q(false);
                return c0535z;
            default:
                c0691n.U(285654452);
                c0691n.q(false);
                return Z.f8389a;
        }
    }
}
