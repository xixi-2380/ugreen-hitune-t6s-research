package androidx.compose.foundation.text2.input.internal;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.k0;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.S;
import kotlin.Metadata;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldCoreModifier;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/text2/input/internal/p;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TextFieldCoreModifier extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f9564b;
    public final C c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.internal.selection.l f9565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0734q f9566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k0 f9568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Orientation f9569h;

    public TextFieldCoreModifier(boolean z10, A a2, C c, androidx.compose.foundation.text2.input.internal.selection.l lVar, AbstractC0734q abstractC0734q, boolean z11, k0 k0Var, Orientation orientation) {
        this.f9563a = z10;
        this.f9564b = a2;
        this.c = c;
        this.f9565d = lVar;
        this.f9566e = abstractC0734q;
        this.f9567f = z11;
        this.f9568g = k0Var;
        this.f9569h = orientation;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new p(this.f9563a, this.f9564b, this.c, this.f9565d, this.f9566e, this.f9567f, this.f9568g, this.f9569h);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        p pVar = (p) oVar;
        boolean zQ0 = pVar.Q0();
        boolean z10 = pVar.f9618p;
        C c = pVar.f9620r;
        A a2 = pVar.f9619q;
        androidx.compose.foundation.text2.input.internal.selection.l lVar = pVar.f9621s;
        k0 k0Var = pVar.f9624v;
        boolean z11 = this.f9563a;
        pVar.f9618p = z11;
        A a10 = this.f9564b;
        pVar.f9619q = a10;
        C c10 = this.c;
        pVar.f9620r = c10;
        androidx.compose.foundation.text2.input.internal.selection.l lVar2 = this.f9565d;
        pVar.f9621s = lVar2;
        pVar.f9622t = this.f9566e;
        pVar.f9623u = this.f9567f;
        k0 k0Var2 = this.f9568g;
        pVar.f9624v = k0Var2;
        pVar.w = this.f9569h;
        pVar.f9617B.O0(c10, lVar2, a10, z11);
        if (!pVar.Q0()) {
            x0 x0Var = pVar.f9625y;
            if (x0Var != null) {
                x0Var.a(null);
            }
            pVar.f9625y = null;
            D.A(pVar.B0(), null, null, new TextFieldCoreModifierNode$updateNode$1(pVar, null), 3);
        } else if (!z10 || !kotlin.jvm.internal.h.b(c, c10) || !zQ0) {
            pVar.f9625y = D.A(pVar.B0(), null, null, new TextFieldCoreModifierNode$updateNode$2(c10, pVar, null), 3);
        }
        if (kotlin.jvm.internal.h.b(c, c10) && kotlin.jvm.internal.h.b(a2, a10) && kotlin.jvm.internal.h.b(lVar, lVar2) && kotlin.jvm.internal.h.b(k0Var, k0Var2)) {
            return;
        }
        E.t(pVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldCoreModifier)) {
            return false;
        }
        TextFieldCoreModifier textFieldCoreModifier = (TextFieldCoreModifier) obj;
        return this.f9563a == textFieldCoreModifier.f9563a && kotlin.jvm.internal.h.b(this.f9564b, textFieldCoreModifier.f9564b) && kotlin.jvm.internal.h.b(this.c, textFieldCoreModifier.c) && kotlin.jvm.internal.h.b(this.f9565d, textFieldCoreModifier.f9565d) && kotlin.jvm.internal.h.b(this.f9566e, textFieldCoreModifier.f9566e) && this.f9567f == textFieldCoreModifier.f9567f && kotlin.jvm.internal.h.b(this.f9568g, textFieldCoreModifier.f9568g) && this.f9569h == textFieldCoreModifier.f9569h;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f9569h.hashCode() + ((this.f9568g.hashCode() + d1.e((this.f9566e.hashCode() + ((this.f9565d.hashCode() + ((this.c.hashCode() + ((this.f9564b.hashCode() + (Boolean.hashCode(this.f9563a) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f9567f)) * 31);
    }

    public final String toString() {
        return "TextFieldCoreModifier(isFocused=" + this.f9563a + ", textLayoutState=" + this.f9564b + ", textFieldState=" + this.c + ", textFieldSelectionState=" + this.f9565d + ", cursorBrush=" + this.f9566e + ", writeable=" + this.f9567f + ", scrollState=" + this.f9568g + ", orientation=" + this.f9569h + ')';
    }
}
