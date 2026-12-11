package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class NavigationDrawerKt$NavigationDrawerItem$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $badge;
    final /* synthetic */ InterfaceC0549c2 $colors;
    final /* synthetic */ Function2 $icon;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ Function2 $label;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ boolean $selected;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDrawerKt$NavigationDrawerItem$4(Function2 function2, boolean z10, p051dc.a aVar, androidx.compose.ui.p pVar, Function2 function3, Function2 function4, androidx.compose.ui.graphics.W w, InterfaceC0549c2 interfaceC0549c2, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
        super(2);
        this.$label = function2;
        this.$selected = z10;
        this.$onClick = aVar;
        this.$modifier = pVar;
        this.$icon = function3;
        this.$badge = function4;
        this.$shape = w;
        this.$colors = interfaceC0549c2;
        this.$interactionSource = mVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.material3.NavigationDrawerKt$NavigationDrawerItem$3, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar;
        androidx.compose.foundation.interaction.m mVar;
        Function2 function2;
        p051dc.a aVar;
        C0691n c0691n;
        int i11;
        int i12;
        InterfaceC0549c2 interfaceC0549c2;
        Function2 function3;
        androidx.compose.ui.graphics.W w;
        androidx.compose.foundation.interaction.m mVar2;
        androidx.compose.ui.p pVar2;
        Function2 function4;
        final Function2 function5 = this.$label;
        final boolean z10 = this.$selected;
        p051dc.a aVar2 = this.$onClick;
        androidx.compose.ui.p pVar3 = this.$modifier;
        Function2 function6 = this.$icon;
        final Function2 function7 = this.$badge;
        androidx.compose.ui.graphics.W wA = this.$shape;
        InterfaceC0549c2 interfaceC0549c3 = this.$colors;
        androidx.compose.foundation.interaction.m mVar3 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i13 = this.$$default;
        float f10 = AbstractC0559e2.f10150a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1304626543);
        if ((i13 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.h(function5) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i13 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.g(z10) ? 32 : 16;
        }
        if ((i13 & 4) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.h(aVar2) ? 256 : 128;
        }
        int i14 = i13 & 8;
        if (i14 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.f(pVar3) ? 2048 : 1024;
        }
        int i15 = i13 & 16;
        if (i15 != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n2.h(function6) ? 16384 : 8192;
        }
        int i16 = i13 & 32;
        int i17 = 196608;
        if (i16 != 0) {
            i10 |= i17;
        } else if ((iV & 196608) == 0) {
            i17 = c0691n2.h(function7) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i17;
        }
        if ((iV & 1572864) == 0) {
            i10 |= ((i13 & 64) == 0 && c0691n2.f(wA)) ? 1048576 : 524288;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i13 & 128) == 0 && c0691n2.f(interfaceC0549c3)) ? 8388608 : 4194304;
        }
        int i18 = i13 & 256;
        int i19 = 100663296;
        if (i18 != 0) {
            i10 |= i19;
        } else if ((iV & 100663296) == 0) {
            i19 = c0691n2.f(mVar3) ? 67108864 : 33554432;
            i10 |= i19;
        }
        if ((i10 & 38347923) == 38347922 && c0691n2.z()) {
            c0691n2.N();
            function2 = function5;
            i12 = iV;
            i11 = i13;
            c0691n = c0691n2;
            mVar2 = mVar3;
            interfaceC0549c2 = interfaceC0549c3;
            w = wA;
            function3 = function6;
            aVar = aVar2;
            function4 = function7;
            pVar2 = pVar3;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                pVar = i14 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if (i15 != 0) {
                    function6 = null;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if ((i13 & 64) != 0) {
                    wA = J2.a(p285y.E.f38538d, c0691n2);
                    i10 &= -3670017;
                }
                if ((i13 & 128) != 0) {
                    c0691n2.U(-1574983348);
                    long jD = AbstractC0572h0.d(p285y.E.f38537b, c0691n2);
                    long jD2 = AbstractC0572h0.d(p285y.E.f38540f, c0691n2);
                    long jD3 = AbstractC0572h0.d(p285y.E.f38536a, c0691n2);
                    long jD4 = AbstractC0572h0.d(p285y.E.f38543i, c0691n2);
                    long jD5 = AbstractC0572h0.d(p285y.E.f38539e, c0691n2);
                    long jD6 = AbstractC0572h0.d(p285y.E.j, c0691n2);
                    O0 o3 = new O0(jD3, jD4, jD5, jD6, jD, jD2, jD5, jD6);
                    c0691n2.q(false);
                    i10 &= -29360129;
                    interfaceC0549c3 = o3;
                }
                if (i18 != 0) {
                    c0691n2.U(111536735);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
                mVar = mVar3;
            } else {
                c0691n2.N();
                if ((i13 & 64) != 0) {
                    i10 &= -3670017;
                }
                if ((i13 & 128) != 0) {
                    i10 &= -29360129;
                }
                mVar = mVar3;
                pVar = pVar3;
            }
            androidx.compose.ui.graphics.W w3 = wA;
            c0691n2.r();
            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.layout.j0.c(androidx.compose.ui.semantics.n.b(pVar, false, new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$NavigationDrawerItem$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.p(vVar, 4);
                }
            }), p285y.E.c).f0(androidx.compose.foundation.layout.j0.f8717a);
            int i20 = i10 >> 3;
            O0 o5 = (O0) interfaceC0549c3;
            o5.getClass();
            c0691n2.U(-433512770);
            androidx.compose.ui.p pVar4 = pVar;
            InterfaceC0662b0 interfaceC0662b0N = C0663c.N(new C0737u(z10 ? o5.f9958e : o5.f9959f), c0691n2);
            c0691n2.q(false);
            long j = ((C0737u) interfaceC0662b0N.getValue()).f11265a;
            final Function2 function8 = function6;
            final InterfaceC0549c2 interfaceC0549c4 = interfaceC0549c3;
            ?? r3 = new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$NavigationDrawerItem$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i21) {
                    boolean z11;
                    if ((i21 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.m mVar4 = androidx.compose.ui.m.f11532a;
                    androidx.compose.ui.p pVarQ = AbstractC0451b.q(mVar4, 16, CropImageView.DEFAULT_ASPECT_RATIO, 24, CropImageView.DEFAULT_ASPECT_RATIO, 10);
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    Function2 function9 = function8;
                    InterfaceC0549c2 interfaceC0549c5 = interfaceC0549c4;
                    boolean z12 = z10;
                    Function2 function10 = function7;
                    Function2 function11 = function5;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(AbstractC0460k.f8723a, hVar, c0691n4);
                    c0691n4.U(-1323940314);
                    int i22 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar3 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarQ);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar3);
                    } else {
                        c0691n4.g0();
                    }
                    Function2 function12 = C0775g.f11722f;
                    C0663c.R(c0691n4, hA, function12);
                    Function2 function13 = C0775g.f11721e;
                    C0663c.R(c0691n4, interfaceC0688l0M, function13);
                    Function2 function14 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i22))) {
                        androidx.appcompat.widget.d1.v(i22, c0691n4, i22, function14);
                    }
                    androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                    c0691n4.U(-1538529193);
                    if (function9 != null) {
                        O0 o8 = (O0) interfaceC0549c5;
                        o8.getClass();
                        c0691n4.U(1141354218);
                        InterfaceC0662b0 interfaceC0662b0N2 = C0663c.N(new C0737u(z12 ? o8.f9955a : o8.f9956b), c0691n4);
                        c0691n4.q(false);
                        C0663c.a(androidx.compose.foundation.text.o.f(((C0737u) interfaceC0662b0N2.getValue()).f11265a, AbstractC0640v0.f10525a), function9, c0691n4, 8);
                        AbstractC0451b.d(c0691n4, androidx.compose.foundation.layout.j0.o(mVar4, 12));
                    }
                    c0691n4.q(false);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(("invalid weight 1.0; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    c0691n4.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n4);
                    c0691n4.U(-1323940314);
                    int i23 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                    androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(layoutWeightElement);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar3);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hC, function12);
                    C0663c.R(c0691n4, interfaceC0688l0M2, function13);
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i23))) {
                        androidx.appcompat.widget.d1.v(i23, c0691n4, i23, function14);
                    }
                    androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                    O0 o10 = (O0) interfaceC0549c5;
                    o10.getClass();
                    c0691n4.U(1275109558);
                    InterfaceC0662b0 interfaceC0662b0N3 = C0663c.N(new C0737u(z12 ? o10.c : o10.f9957d), c0691n4);
                    c0691n4.q(false);
                    long j2 = ((C0737u) interfaceC0662b0N3.getValue()).f11265a;
                    androidx.compose.runtime.H h10 = AbstractC0640v0.f10525a;
                    C0663c.a(androidx.compose.foundation.text.o.f(j2, h10), function11, c0691n4, 8);
                    androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    c0691n4.U(-533536502);
                    if (function10 != null) {
                        AbstractC0451b.d(c0691n4, androidx.compose.foundation.layout.j0.o(mVar4, 12));
                        c0691n4.U(-561675044);
                        InterfaceC0662b0 interfaceC0662b0N4 = C0663c.N(new C0737u(z12 ? o10.f9960g : o10.f9961h), c0691n4);
                        z11 = false;
                        c0691n4.q(false);
                        C0663c.a(androidx.compose.foundation.text.o.f(((C0737u) interfaceC0662b0N4.getValue()).f11265a, h10), function10, c0691n4, 8);
                    } else {
                        z11 = false;
                    }
                    androidx.appcompat.widget.d1.A(c0691n4, z11, z11, true, z11);
                    c0691n4.q(z11);
                }
            };
            z10 = z10;
            Function2 function9 = function7;
            function2 = function5;
            aVar = aVar2;
            c0691n = c0691n2;
            i11 = i13;
            i12 = iV;
            AbstractC0550c3.b(z10, aVar, pVarF0, false, w3, j, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, mVar, androidx.compose.runtime.internal.b.b(c0691n2, 191488423, r3), c0691n, (i20 & 126) | (57344 & (i10 >> 6)), 968);
            interfaceC0549c2 = interfaceC0549c4;
            function3 = function8;
            w = w3;
            mVar2 = mVar;
            pVar2 = pVar4;
            function4 = function9;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new NavigationDrawerKt$NavigationDrawerItem$4(function2, z10, aVar, pVar2, function3, function4, w, interfaceC0549c2, mVar2, i12, i11);
        }
    }
}
