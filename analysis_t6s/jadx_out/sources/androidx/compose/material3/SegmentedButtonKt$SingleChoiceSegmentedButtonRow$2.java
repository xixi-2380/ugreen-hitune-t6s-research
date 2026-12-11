package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.C0458i;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class SegmentedButtonKt$SingleChoiceSegmentedButtonRow$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ float $space;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedButtonKt$SingleChoiceSegmentedButtonRow$2(androidx.compose.ui.p pVar, float f10, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$space = f10;
        this.$content = oVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar = this.$modifier;
        float f10 = this.$space;
        p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f11 = A2.f9785a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1520863498);
        int i12 = i11 & 1;
        if (i12 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.c(f10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.h(oVar) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            if (i12 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            }
            if (i13 != 0) {
                f10 = C0658z2.f10597b;
            }
            androidx.compose.ui.p pVarV = AbstractC0451b.v(androidx.compose.foundation.layout.j0.b(androidx.compose.foundation.selection.a.b(pVar), CropImageView.DEFAULT_ASPECT_RATIO, p285y.J.f38570a, 1), IntrinsicSize.Min);
            C0458i c0458iG = AbstractC0460k.g(-f10);
            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0458iG, hVar, c0691n);
            c0691n.U(-1323940314);
            int i14 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarV);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function2 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i14))) {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            c0691n.U(-181589424);
            Object objJ = c0691n.J();
            if (objJ == C0681i.f10754a) {
                objJ = new O2();
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            oVar.invoke((O2) objJ, c0691n, Integer.valueOf(((i10 >> 3) & 112) | 6));
            c0691n.q(false);
            androidx.appcompat.widget.d1.z(c0691n, true, false, false);
        }
        androidx.compose.ui.p pVar2 = pVar;
        float f12 = f10;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new SegmentedButtonKt$SingleChoiceSegmentedButtonRow$2(pVar2, f12, oVar, iV, i11);
        }
    }
}
