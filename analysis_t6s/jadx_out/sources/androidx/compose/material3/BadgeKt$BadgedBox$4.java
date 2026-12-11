package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.C0466q;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class BadgeKt$BadgedBox$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ p051dc.o $badge;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ androidx.compose.ui.p $modifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgeKt$BadgedBox$4(p051dc.o oVar, androidx.compose.ui.p pVar, p051dc.o oVar2, int i3, int i10) {
        super(2);
        this.$badge = oVar;
        this.$modifier = pVar;
        this.$content = oVar2;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0191  */
    /* JADX WARN: Code duplicated, block: B:74:0x0195  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:84:0x0202  */
    /* JADX WARN: Code duplicated, block: B:85:0x0206  */
    /* JADX WARN: Code duplicated, block: B:92:0x0226  */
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
        int i12;
        androidx.compose.ui.p pVar2;
        p051dc.o oVar = this.$badge;
        androidx.compose.ui.p pVar3 = this.$modifier;
        p051dc.o oVar2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i13 = this.$$default;
        float f10 = AbstractC0639v.f10522a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1404022535);
        if ((i13 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(oVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i14 = i13 & 2;
        if (i14 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar3) ? 32 : 16;
        }
        if ((i13 & 4) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.h(oVar2) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c0691n.z()) {
            c0691n.N();
            pVar2 = pVar3;
        } else {
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            if (i14 != 0) {
                pVar3 = mVar;
            }
            c0691n.U(-1648447067);
            Object objJ = c0691n.J();
            Object obj = C0681i.f10754a;
            if (objJ == obj) {
                objJ = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
                c0691n.d0(objJ);
            }
            final androidx.compose.runtime.Y y6 = (androidx.compose.runtime.Y) objJ;
            Object objI = androidx.appcompat.widget.d1.i(-1648447001, c0691n, false);
            if (objI == obj) {
                objI = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
                c0691n.d0(objI);
            }
            final androidx.compose.runtime.Y y10 = (androidx.compose.runtime.Y) objI;
            Object objI2 = androidx.appcompat.widget.d1.i(-1648446782, c0691n, false);
            if (objI2 == obj) {
                objI2 = C0663c.H(Float.POSITIVE_INFINITY);
                c0691n.d0(objI2);
            }
            final androidx.compose.runtime.Y y11 = (androidx.compose.runtime.Y) objI2;
            Object objI3 = androidx.appcompat.widget.d1.i(-1648446685, c0691n, false);
            if (objI3 == obj) {
                objI3 = C0663c.H(Float.NEGATIVE_INFINITY);
                c0691n.d0(objI3);
            }
            final androidx.compose.runtime.Y y12 = (androidx.compose.runtime.Y) objI3;
            Object objI4 = androidx.appcompat.widget.d1.i(-1648446239, c0691n, false);
            if (objI4 == obj) {
                objI4 = new Function1() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((InterfaceC0759p) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0759p interfaceC0759p) {
                        InterfaceC0759p interfaceC0759pH;
                        androidx.compose.runtime.Y y13 = y6;
                        float f11 = AbstractC0760q.e(interfaceC0759p).f1555a;
                        float f12 = AbstractC0639v.f10522a;
                        ((androidx.compose.runtime.E0) y13).l(f11);
                        ((androidx.compose.runtime.E0) y10).l(AbstractC0760q.e(interfaceC0759p).f1556b);
                        InterfaceC0759p interfaceC0759pH2 = interfaceC0759p.H();
                        InterfaceC0759p interfaceC0759pH3 = (interfaceC0759pH2 == null || (interfaceC0759pH = interfaceC0759pH2.H()) == null) ? null : interfaceC0759pH.h();
                        if (interfaceC0759pH3 != null) {
                            androidx.compose.runtime.Y y14 = y11;
                            androidx.compose.runtime.Y y15 = y12;
                            ((androidx.compose.runtime.E0) y14).l(AbstractC0760q.e(interfaceC0759pH3).c);
                            ((androidx.compose.runtime.E0) y15).l(AbstractC0760q.e(interfaceC0759pH3).f1556b);
                        }
                    }
                };
                c0691n.d0(objI4);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarM = AbstractC0760q.m(pVar3, (Function1) objI4);
            c0691n.U(-1648445701);
            Object objJ2 = c0691n.J();
            if (objJ2 == obj) {
                objJ2 = new C0635u(y10, y6, y11, y12);
                c0691n.d0(objJ2);
            }
            androidx.compose.ui.layout.H h10 = (androidx.compose.ui.layout.H) objJ2;
            c0691n.q(false);
            c0691n.U(-1323940314);
            int i15 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function2 = C0775g.f11722f;
            C0663c.R(c0691n, h10, function2);
            Function2 function3 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M, function3);
            Function2 function4 = C0775g.f11723g;
            if (c0691n.f10797O) {
                pVar = pVar3;
            } else {
                pVar = pVar3;
                if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i15))) {
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
                androidx.compose.ui.p pVarK = AbstractC0760q.k(mVar, "anchor");
                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                int i16 = ((i10 << 3) & 7168) | 54;
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n);
                c0691n.U(-1323940314);
                i11 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarK);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC, function2);
                C0663c.R(c0691n, interfaceC0688l0M2, function3);
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                    androidx.appcompat.widget.d1.v(i11, c0691n, i11, function4);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                Object objValueOf = Integer.valueOf(((i16 >> 6) & 112) | 6);
                Object obj2 = C0466q.f8750b;
                oVar2.invoke(obj2, c0691n, objValueOf);
                c0691n.q(false);
                androidx.appcompat.widget.d1.z(c0691n, true, false, false);
                androidx.compose.ui.p pVarK2 = AbstractC0760q.k(mVar, "badge");
                int i17 = ((i10 << 9) & 7168) | 6;
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
                c0691n.U(-1323940314);
                i12 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarK2);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC2, function2);
                C0663c.R(c0691n, interfaceC0688l0M3, function3);
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i12))) {
                    androidx.appcompat.widget.d1.v(i12, c0691n, i12, function4);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL3, c0691n, 0, 2058660585);
                oVar.invoke(obj2, c0691n, Integer.valueOf(((i17 >> 6) & 112) | 6));
                c0691n.q(false);
                androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
                c0691n.q(true);
                c0691n.q(false);
                pVar2 = pVar;
            }
            androidx.appcompat.widget.d1.v(i15, c0691n, i15, function4);
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            androidx.compose.ui.p pVarK3 = AbstractC0760q.k(mVar, "anchor");
            androidx.compose.ui.i iVar2 = androidx.compose.ui.b.f11019d;
            int i18 = ((i10 << 3) & 7168) | 54;
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC3 = AbstractC0463n.c(iVar2, false, c0691n);
            c0691n.U(-1323940314);
            i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarK3);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC3, function2);
            C0663c.R(c0691n, interfaceC0688l0M4, function3);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function4);
            } else {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function4);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL4, c0691n, 0, 2058660585);
            Object objValueOf2 = Integer.valueOf(((i18 >> 6) & 112) | 6);
            Object obj3 = C0466q.f8750b;
            oVar2.invoke(obj3, c0691n, objValueOf2);
            c0691n.q(false);
            androidx.appcompat.widget.d1.z(c0691n, true, false, false);
            androidx.compose.ui.p pVarK4 = AbstractC0760q.k(mVar, "badge");
            int i19 = ((i10 << 9) & 7168) | 6;
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC4 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
            c0691n.U(-1323940314);
            i12 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M5 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(pVarK4);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC4, function2);
            C0663c.R(c0691n, interfaceC0688l0M5, function3);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i12, c0691n, i12, function4);
            } else {
                androidx.appcompat.widget.d1.v(i12, c0691n, i12, function4);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL5, c0691n, 0, 2058660585);
            oVar.invoke(obj3, c0691n, Integer.valueOf(((i19 >> 6) & 112) | 6));
            c0691n.q(false);
            androidx.appcompat.widget.d1.A(c0691n, true, false, false, false);
            c0691n.q(true);
            c0691n.q(false);
            pVar2 = pVar;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new BadgeKt$BadgedBox$4(oVar, pVar2, oVar2, iV, i13);
        }
    }
}
