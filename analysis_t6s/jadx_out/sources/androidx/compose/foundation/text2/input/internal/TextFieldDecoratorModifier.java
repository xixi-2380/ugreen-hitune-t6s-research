package androidx.compose.foundation.text2.input.internal;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.S;
import kotlin.Metadata;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldDecoratorModifier;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/text2/input/internal/r;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TextFieldDecoratorModifier extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f9570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f9571b;
    public final androidx.compose.foundation.text2.input.internal.selection.l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.e f9572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.text.w f9575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.foundation.text.v f9576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9577i;

    public TextFieldDecoratorModifier(C c, A a2, androidx.compose.foundation.text2.input.internal.selection.l lVar, androidx.compose.foundation.text2.input.e eVar, boolean z10, boolean z11, androidx.compose.foundation.text.w wVar, androidx.compose.foundation.text.v vVar, boolean z12) {
        this.f9570a = c;
        this.f9571b = a2;
        this.c = lVar;
        this.f9572d = eVar;
        this.f9573e = z10;
        this.f9574f = z11;
        this.f9575g = wVar;
        this.f9576h = vVar;
        this.f9577i = z12;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new r(this.f9570a, this.f9571b, this.c, this.f9572d, this.f9573e, this.f9574f, this.f9575g, this.f9576h, this.f9577i);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        r rVar = (r) oVar;
        boolean z10 = rVar.f9637t;
        boolean z11 = false;
        boolean z12 = z10 && !rVar.f9638u;
        boolean z13 = this.f9573e;
        boolean z14 = this.f9574f;
        if (z13 && !z14) {
            z11 = true;
        }
        C c = rVar.f9633p;
        androidx.compose.foundation.text.w wVar = rVar.f9640y;
        androidx.compose.foundation.text2.input.internal.selection.l lVar = rVar.f9635r;
        androidx.compose.foundation.text2.input.e eVar = rVar.f9636s;
        C c10 = this.f9570a;
        rVar.f9633p = c10;
        rVar.f9634q = this.f9571b;
        androidx.compose.foundation.text2.input.internal.selection.l lVar2 = this.c;
        rVar.f9635r = lVar2;
        androidx.compose.foundation.text2.input.e eVar2 = this.f9572d;
        rVar.f9636s = eVar2;
        rVar.f9637t = z13;
        rVar.f9638u = z14;
        androidx.compose.foundation.text.w wVarN = eVar2 != null ? eVar2.n() : null;
        androidx.compose.foundation.text.w wVar2 = this.f9575g;
        rVar.f9640y = AbstractC0529c.i(wVar2, wVarN);
        rVar.f9639v = this.f9576h;
        rVar.w = this.f9577i;
        if (z11 != z12 || !kotlin.jvm.internal.h.b(c10, c) || !kotlin.jvm.internal.h.b(wVar2, wVar) || !kotlin.jvm.internal.h.b(eVar2, eVar)) {
            if (z11 && rVar.O0()) {
                rVar.Q0();
            } else if (!z11) {
                x0 x0Var = rVar.f9632E;
                if (x0Var != null) {
                    x0Var.a(null);
                }
                rVar.f9632E = null;
            }
        }
        if (z10 != z13) {
            E.u(rVar);
        }
        if (kotlin.jvm.internal.h.b(lVar2, lVar)) {
            return;
        }
        rVar.x.P0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldDecoratorModifier)) {
            return false;
        }
        TextFieldDecoratorModifier textFieldDecoratorModifier = (TextFieldDecoratorModifier) obj;
        return kotlin.jvm.internal.h.b(this.f9570a, textFieldDecoratorModifier.f9570a) && kotlin.jvm.internal.h.b(this.f9571b, textFieldDecoratorModifier.f9571b) && kotlin.jvm.internal.h.b(this.c, textFieldDecoratorModifier.c) && kotlin.jvm.internal.h.b(this.f9572d, textFieldDecoratorModifier.f9572d) && this.f9573e == textFieldDecoratorModifier.f9573e && this.f9574f == textFieldDecoratorModifier.f9574f && kotlin.jvm.internal.h.b(this.f9575g, textFieldDecoratorModifier.f9575g) && kotlin.jvm.internal.h.b(this.f9576h, textFieldDecoratorModifier.f9576h) && this.f9577i == textFieldDecoratorModifier.f9577i;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.f9571b.hashCode() + (this.f9570a.hashCode() * 31)) * 31)) * 31;
        androidx.compose.foundation.text2.input.e eVar = this.f9572d;
        return Boolean.hashCode(this.f9577i) + ((this.f9576h.hashCode() + ((this.f9575g.hashCode() + d1.e(d1.e((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31, 31, this.f9573e), 31, this.f9574f)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextFieldDecoratorModifier(textFieldState=");
        sb2.append(this.f9570a);
        sb2.append(", textLayoutState=");
        sb2.append(this.f9571b);
        sb2.append(", textFieldSelectionState=");
        sb2.append(this.c);
        sb2.append(", filter=");
        sb2.append(this.f9572d);
        sb2.append(", enabled=");
        sb2.append(this.f9573e);
        sb2.append(", readOnly=");
        sb2.append(this.f9574f);
        sb2.append(", keyboardOptions=");
        sb2.append(this.f9575g);
        sb2.append(", keyboardActions=");
        sb2.append(this.f9576h);
        sb2.append(", singleLine=");
        return d1.u(sb2, this.f9577i, ')');
    }
}
