package androidx.compose.material3;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.View;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onExpandedChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4(boolean z10, Function1 function1, androidx.compose.ui.p pVar, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$expanded = z10;
        this.$onExpandedChange = function1;
        this.$modifier = pVar;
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
        boolean z10;
        androidx.compose.ui.p pVar;
        final boolean z11 = this.$expanded;
        Function1 function1 = this.$onExpandedChange;
        androidx.compose.ui.p pVar2 = this.$modifier;
        p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(2067579792);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.g(z11) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i11 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(function1) ? 32 : 16;
        }
        int i12 = i11 & 4;
        if (i12 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.f(pVar2) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.h(oVar) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c0691n.z()) {
            c0691n.N();
            pVar = pVar2;
        } else {
            if (i12 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            Object obj = (Configuration) c0691n.k(androidx.compose.ui.platform.N.f11851a);
            final View view = (View) c0691n.k(androidx.compose.ui.platform.N.f11855f);
            T.b bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
            final int iL = bVar.L(K1.f9924a);
            c0691n.U(983580452);
            Object objJ = c0691n.J();
            Object obj2 = C0681i.f10754a;
            if (objJ == obj2) {
                objJ = C0663c.J(null, androidx.compose.runtime.T.f10671f);
                c0691n.d0(objJ);
            }
            final InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
            Object objI = androidx.appcompat.widget.d1.i(983580529, c0691n, false);
            if (objI == obj2) {
                objI = C0663c.I(0);
                c0691n.d0(objI);
            }
            androidx.compose.runtime.Z z12 = (androidx.compose.runtime.Z) objI;
            androidx.compose.ui.p pVar3 = pVar2;
            Object objI2 = androidx.appcompat.widget.d1.i(983580588, c0691n, false);
            if (objI2 == obj2) {
                objI2 = C0663c.I(0);
                c0691n.d0(objI2);
            }
            final androidx.compose.runtime.Z z13 = (androidx.compose.runtime.Z) objI2;
            Object objI3 = androidx.appcompat.widget.d1.i(983580648, c0691n, false);
            if (objI3 == obj2) {
                objI3 = new androidx.compose.ui.focus.p();
                c0691n.d0(objI3);
            }
            final androidx.compose.ui.focus.p pVar4 = (androidx.compose.ui.focus.p) objI3;
            c0691n.q(false);
            AbstractC0581j.L(c0691n, R.string.m3c_dropdown_menu_expanded);
            AbstractC0581j.L(c0691n, R.string.m3c_dropdown_menu_collapsed);
            c0691n.U(983580821);
            int i13 = i10 & 14;
            int i14 = i10;
            boolean zF = (i13 == 4) | ((i10 & 112) == 32) | c0691n.f(obj) | c0691n.f(view) | c0691n.f(bVar);
            Object objJ2 = c0691n.J();
            if (zF || objJ2 == obj2) {
                objJ2 = new C0553d1(view, z12, z13, function1);
                c0691n.d0(objJ2);
            }
            Object obj3 = (C0553d1) objJ2;
            c0691n.q(false);
            int i15 = i14 >> 6;
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
            c0691n.U(-1323940314);
            int i16 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVar3);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function2 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i16))) {
                androidx.appcompat.widget.d1.v(i16, c0691n, i16, function2);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            oVar.invoke(obj3, c0691n, Integer.valueOf(i15 & 112));
            c0691n.q(false);
            c0691n.q(true);
            c0691n.q(false);
            c0691n.q(false);
            c0691n.U(983582639);
            if (z11) {
                c0691n.U(983582699);
                boolean zH = c0691n.h(view) | c0691n.d(iL);
                Object objJ3 = c0691n.J();
                if (zH || objJ3 == obj2) {
                    objJ3 = new p051dc.a() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m221invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Code duplicated, block: B:12:0x0054  */
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m221invoke() {
                            int iX;
                            androidx.compose.runtime.Z z14 = z13;
                            View rootView = view.getRootView();
                            Rect rect = new Rect();
                            rootView.getWindowVisibleDisplayFrame(rect);
                            float f10 = rect.top;
                            float f11 = rect.bottom;
                            InterfaceC0759p interfaceC0759p = (InterfaceC0759p) interfaceC0662b0.getValue();
                            F.d dVarC = interfaceC0759p == null ? F.d.f1554e : p000a.b.c(interfaceC0759p.u(F.c.f1550b), F0.a.g0(interfaceC0759p.k()));
                            float f12 = iL;
                            float f13 = f10 + f12;
                            float f14 = f11 - f12;
                            float f15 = dVarC.f1556b;
                            if (f15 <= f11) {
                                float f16 = dVarC.f1557d;
                                if (f16 < f10) {
                                    iX = p078fc.b.X(f14 - f13);
                                } else {
                                    iX = p078fc.b.X(Math.max(f15 - f13, f14 - f16));
                                }
                            } else {
                                iX = p078fc.b.X(f14 - f13);
                            }
                            ((androidx.compose.runtime.G0) z14).l(Math.max(iX, 0));
                        }
                    };
                    c0691n.d0(objJ3);
                }
                z10 = false;
                c0691n.q(false);
                AbstractC0581j.p(view, bVar, (p051dc.a) objJ3, c0691n, 0);
            } else {
                z10 = false;
            }
            c0691n.q(z10);
            c0691n.U(983582976);
            boolean z14 = i13 == 4;
            Object objJ4 = c0691n.J();
            if (z14 || objJ4 == obj2) {
                z11 = z11;
                objJ4 = new p051dc.a() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m222invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m222invoke() {
                        if (z11) {
                            pVar4.a();
                        }
                    }
                };
                c0691n.d0(objJ4);
            } else {
                z11 = z11;
            }
            c0691n.q(false);
            C0663c.g((p051dc.a) objJ4, c0691n);
            pVar = pVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4(z11, function1, pVar, oVar, iV, i11);
        }
    }
}
