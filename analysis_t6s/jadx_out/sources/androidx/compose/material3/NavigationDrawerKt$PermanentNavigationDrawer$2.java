package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class NavigationDrawerKt$PermanentNavigationDrawer$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ Function2 $drawerContent;
    final /* synthetic */ androidx.compose.ui.p $modifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDrawerKt$PermanentNavigationDrawer$2(Function2 function2, androidx.compose.ui.p pVar, Function2 function3, int i3, int i10) {
        super(2);
        this.$drawerContent = function2;
        this.$modifier = pVar;
        this.$content = function3;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0111  */
    /* JADX WARN: Code duplicated, block: B:56:0x0115  */
    /* JADX WARN: Code duplicated, block: B:63:0x0135  */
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
        androidx.compose.ui.p pVar;
        int i11;
        Function2 function2 = this.$drawerContent;
        androidx.compose.ui.p pVar2 = this.$modifier;
        Function2 function3 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        float f10 = AbstractC0559e2.f10150a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-276843608);
        if ((i12 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(function2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i13 = i12 & 2;
        if (i13 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar2) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.h(function3) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            if (i13 != 0) {
                pVar2 = mVar;
            }
            androidx.compose.ui.p pVarF0 = pVar2.f0(androidx.compose.foundation.layout.j0.c);
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(AbstractC0460k.f8723a, androidx.compose.ui.b.f11024i, c0691n);
            c0691n.U(-1323940314);
            int i14 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function4 = C0775g.f11722f;
            C0663c.R(c0691n, hA, function4);
            Function2 function5 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M, function5);
            Function2 function6 = C0775g.f11723g;
            if (c0691n.f10797O) {
                pVar = pVar2;
            } else {
                pVar = pVar2;
                if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i14))) {
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
                function2.invoke(c0691n, Integer.valueOf(i10 & 14));
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
                c0691n.U(-1323940314);
                i11 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(mVar);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC, function4);
                C0663c.R(c0691n, interfaceC0688l0M2, function5);
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                    androidx.appcompat.widget.d1.v(i11, c0691n, i11, function6);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                androidx.appcompat.widget.d1.x((i10 >> 6) & 14, function3, c0691n, false, true);
                androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
                c0691n.q(false);
                c0691n.q(false);
                pVar2 = pVar;
            }
            androidx.appcompat.widget.d1.v(i14, c0691n, i14, function6);
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            function2.invoke(c0691n, Integer.valueOf(i10 & 14));
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
            c0691n.U(-1323940314);
            i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(mVar);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC2, function4);
            C0663c.R(c0691n, interfaceC0688l0M3, function5);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function6);
            } else {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function6);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL3, c0691n, 0, 2058660585);
            androidx.appcompat.widget.d1.x((i10 >> 6) & 14, function3, c0691n, false, true);
            androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
            c0691n.q(false);
            c0691n.q(false);
            pVar2 = pVar;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new NavigationDrawerKt$PermanentNavigationDrawer$2(function2, pVar2, function3, iV, i12);
        }
    }
}
