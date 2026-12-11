package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.selection.E;
import androidx.compose.ui.layout.G;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.D;
import androidx.compose.ui.node.InterfaceC0781m;
import androidx.compose.ui.node.InterfaceC0782n;
import androidx.compose.ui.node.InterfaceC0788u;
import androidx.compose.ui.node.L;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.text.B;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends AbstractC0779k implements InterfaceC0788u, InterfaceC0781m, InterfaceC0782n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public g f9312p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final l f9313q;

    public f(androidx.compose.ui.text.f fVar, B b10, androidx.compose.ui.text.font.j jVar, Function1 function1, int i3, boolean z10, int i10, int i11, List list, Function1 function2, g gVar) {
        this.f9312p = gVar;
        l lVar = new l(fVar, b10, jVar, function1, i3, z10, i10, i11, list, function2, gVar);
        M0(lVar);
        this.f9313q = lVar;
        if (this.f9312p == null) {
            throw new IllegalArgumentException("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        }
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int d(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return this.f9313q.d(l3, interfaceC0755l, i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0781m
    public final void k(D d10) {
        this.f9313q.k(d10);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int p(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return this.f9313q.p(l3, interfaceC0755l, i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int r(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return this.f9313q.r(l3, interfaceC0755l, i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int s(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return this.f9313q.s(l3, interfaceC0755l, i3);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final I t(J j, G g3, long j2) {
        return this.f9313q.t(j, g3, j2);
    }

    @Override // androidx.compose.ui.node.InterfaceC0782n
    public final void u(Y y6) {
        g gVar = this.f9312p;
        if (gVar != null) {
            gVar.f9316d = j.a(gVar.f9316d, y6, null, 2);
            E e10 = gVar.f9315b;
            long j = gVar.f9314a;
            androidx.compose.foundation.text.selection.G g3 = (androidx.compose.foundation.text.selection.G) e10;
            g3.f9386a = false;
            Function1 function1 = g3.f9389e;
            if (function1 != null) {
                function1.invoke(Long.valueOf(j));
            }
        }
    }
}
