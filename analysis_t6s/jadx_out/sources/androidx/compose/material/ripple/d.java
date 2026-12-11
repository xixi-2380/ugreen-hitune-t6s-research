package androidx.compose.material.ripple;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.O;
import androidx.compose.foundation.P;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.platform.N;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9741b;
    public final InterfaceC0662b0 c;

    public d(boolean z10, float f10, InterfaceC0662b0 interfaceC0662b0) {
        this.f9740a = z10;
        this.f9741b = f10;
        this.c = interfaceC0662b0;
    }

    @Override // androidx.compose.foundation.O
    public final P a(androidx.compose.foundation.interaction.l lVar, C0691n c0691n) {
        l lVar2;
        c0691n.U(988743187);
        n nVar = (n) c0691n.k(o.f9771a);
        c0691n.U(-1524341038);
        InterfaceC0662b0 interfaceC0662b0 = this.c;
        long jB = ((C0737u) interfaceC0662b0.getValue()).f11265a != C0737u.f11263f ? ((C0737u) interfaceC0662b0.getValue()).f11265a : nVar.b(c0691n);
        c0691n.q(false);
        InterfaceC0662b0 interfaceC0662b0N = C0663c.N(new C0737u(jB), c0691n);
        InterfaceC0662b0 interfaceC0662b0N2 = C0663c.N(nVar.a(c0691n), c0691n);
        c0691n.U(331259447);
        c0691n.U(-1737891121);
        Object objK = c0691n.k(N.f11855f);
        while (!(objK instanceof ViewGroup)) {
            Object parent = ((View) objK).getParent();
            if (!(parent instanceof View)) {
                throw new IllegalArgumentException(("Couldn't find a valid parent for " + objK + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
            }
            objK = parent;
        }
        ViewGroup viewGroup = (ViewGroup) objK;
        c0691n.q(false);
        c0691n.U(1643267293);
        boolean zIsInEditMode = viewGroup.isInEditMode();
        boolean z10 = this.f9740a;
        float f10 = this.f9741b;
        Object obj = C0681i.f10754a;
        if (zIsInEditMode) {
            c0691n.U(511388516);
            boolean zF = c0691n.f(lVar) | c0691n.f(this);
            Object objJ = c0691n.J();
            if (zF || objJ == obj) {
                objJ = new b(z10, f10, interfaceC0662b0N, interfaceC0662b0N2);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            lVar2 = (b) objJ;
            c0691n.q(false);
            c0691n.q(false);
        } else {
            c0691n.q(false);
            c0691n.U(1618982084);
            boolean zF2 = c0691n.f(lVar) | c0691n.f(this) | c0691n.f(viewGroup);
            Object objJ2 = c0691n.J();
            if (zF2 || objJ2 == obj) {
                Object aVar = new a(z10, f10, interfaceC0662b0N, interfaceC0662b0N2, viewGroup);
                c0691n.d0(aVar);
                objJ2 = aVar;
            }
            c0691n.q(false);
            lVar2 = (a) objJ2;
            c0691n.q(false);
        }
        C0663c.f(lVar2, lVar, new Ripple$rememberUpdatedInstance$1(lVar, lVar2, null), c0691n);
        c0691n.q(false);
        return lVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f9740a == dVar.f9740a && T.e.a(this.f9741b, dVar.f9741b) && this.c.equals(dVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d1.b(Boolean.hashCode(this.f9740a) * 31, this.f9741b, 31);
    }
}
