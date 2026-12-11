package androidx.compose.material3;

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
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class LabelKt$Label$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ boolean $isPersistent;
    final /* synthetic */ p051dc.o $label;
    final /* synthetic */ androidx.compose.ui.p $modifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LabelKt$Label$3(p051dc.o oVar, androidx.compose.ui.p pVar, androidx.compose.foundation.interaction.m mVar, boolean z10, Function2 function2, int i3, int i10) {
        super(2);
        this.$label = oVar;
        this.$modifier = pVar;
        this.$interactionSource = mVar;
        this.$isPersistent = z10;
        this.$content = function2;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.LabelKt$Label$wrappedContent$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r12v16, types: [androidx.compose.material3.LabelKt$Label$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        InterfaceC0643w interfaceC0643w;
        C0691n c0691n;
        boolean z10;
        androidx.compose.foundation.interaction.m mVar;
        androidx.compose.ui.p pVar;
        final p051dc.o oVar = this.$label;
        androidx.compose.ui.p pVar2 = this.$modifier;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        boolean z11 = this.$isPersistent;
        final Function2 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-544399326);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.h(oVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i12 = i11 & 2;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(pVar2) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.f(mVar2) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.g(z11) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n2.h(function2) ? 16384 : 8192;
        }
        if ((i10 & 9363) == 9362 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
            z10 = z11;
            mVar = mVar2;
            pVar = pVar2;
        } else {
            if (i12 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (i13 != 0) {
                c0691n2.U(-2061465011);
                Object objJ = c0691n2.J();
                if (objJ == t3) {
                    objJ = androidx.appcompat.widget.d1.g(c0691n2);
                }
                mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                c0691n2.q(false);
            }
            if (i14 != 0) {
                z11 = false;
            }
            c0691n2.U(1047866909);
            int iL = ((T.b) c0691n2.k(AbstractC0801d0.f11932e)).L(G3.f9877a);
            c0691n2.U(-2013870024);
            boolean zD = c0691n2.d(iL);
            Object objJ2 = c0691n2.J();
            if (zD || objJ2 == t3) {
                objJ2 = new E3(iL);
                c0691n2.d0(objJ2);
            }
            E3 e10 = (E3) objJ2;
            c0691n2.q(false);
            c0691n2.q(false);
            if (z11) {
                Object objJ3 = androidx.appcompat.widget.d1.j(c0691n2, -2061464716, -2061464716);
                if (objJ3 == t3) {
                    objJ3 = new C0645w1();
                    c0691n2.d0(objJ3);
                }
                interfaceC0643w = (C0645w1) objJ3;
                c0691n2.q(false);
                c0691n2.q(false);
            } else {
                c0691n2.U(-2061464669);
                androidx.compose.foundation.Y y6 = new androidx.compose.foundation.Y();
                c0691n2.U(-1386430812);
                c0691n2.U(-459690368);
                boolean zG = c0691n2.g(true) | c0691n2.f(y6);
                Object objJ4 = c0691n2.J();
                if (zG || objJ4 == t3) {
                    objJ4 = new C0647x(y6);
                    c0691n2.d0(objJ4);
                }
                interfaceC0643w = (C0647x) objJ4;
                androidx.appcompat.widget.d1.z(c0691n2, false, false, false);
            }
            c0691n2.U(-2061464567);
            Object objJ5 = c0691n2.J();
            if (objJ5 == t3) {
                objJ5 = C0663c.J(null, androidx.compose.runtime.T.f10671f);
                c0691n2.d0(objJ5);
            }
            final InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ5;
            Object objI = androidx.appcompat.widget.d1.i(-2061464517, c0691n2, false);
            if (objI == t3) {
                objI = new C0641v1();
                c0691n2.d0(objI);
            }
            final C0641v1 c0641v1 = (C0641v1) objI;
            c0691n2.q(false);
            androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(c0691n2, 1950723216, new Function2() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                    if ((i15 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(1482637652);
                    final InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                    Object objJ6 = c0691n4.J();
                    if (objJ6 == C0681i.f10754a) {
                        objJ6 = new Function1() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1$1$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((InterfaceC0759p) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0759p interfaceC0759p) {
                                interfaceC0662b1.setValue(interfaceC0759p);
                            }
                        };
                        c0691n4.d0(objJ6);
                    }
                    c0691n4.q(false);
                    androidx.compose.ui.p pVarM = AbstractC0760q.m(androidx.compose.ui.m.f11532a, (Function1) objJ6);
                    Function2 function3 = function2;
                    c0691n4.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n4);
                    c0691n4.U(-1323940314);
                    int i16 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hC, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function4 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i16))) {
                        androidx.appcompat.widget.d1.v(i16, c0691n4, i16, function4);
                    }
                    androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                    androidx.appcompat.widget.d1.D(function3, c0691n4, 0, false, true);
                    c0691n4.q(false);
                    c0691n4.q(false);
                }
            });
            androidx.compose.ui.p pVar3 = pVar2;
            c0691n = c0691n2;
            InterfaceC0643w interfaceC0643w2 = interfaceC0643w;
            AbstractC0581j.a(e10, androidx.compose.runtime.internal.b.b(c0691n2, 784196780, new Function2() { // from class: androidx.compose.material3.LabelKt$Label$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                    if ((i15 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    oVar.invoke(c0641v1, interfaceC0683j2, 6);
                }
            }), interfaceC0643w2, pVar3, false, false, aVarB, c0691n, ((i10 << 6) & 7168) | 1794096, 0);
            AbstractC0581j.i(!z11, interfaceC0643w2, mVar2, c0691n, i10 & 896);
            z10 = z11;
            mVar = mVar2;
            pVar = pVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new LabelKt$Label$3(oVar, pVar, mVar, z10, function2, iV, i11);
        }
    }
}
