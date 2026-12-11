package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p285y.AbstractC2203s;
import p285y.AbstractC2206v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class IconButtonKt$FilledTonalIconToggleButton$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $checked;
    final /* synthetic */ C0618q1 $colors;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onCheckedChange;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconButtonKt$FilledTonalIconToggleButton$4(boolean z10, Function1 function1, androidx.compose.ui.p pVar, boolean z11, androidx.compose.ui.graphics.W w, C0618q1 c0618q1, androidx.compose.foundation.interaction.m mVar, Function2 function2, int i3, int i10) {
        super(2);
        this.$checked = z10;
        this.$onCheckedChange = function1;
        this.$modifier = pVar;
        this.$enabled = z11;
        this.$shape = w;
        this.$colors = c0618q1;
        this.$interactionSource = mVar;
        this.$content = function2;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [androidx.compose.material3.IconButtonKt$FilledTonalIconToggleButton$3, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        boolean z10;
        C0618q1 c0618q1;
        androidx.compose.ui.p pVar;
        Function1 function1;
        int i11;
        androidx.compose.ui.graphics.W w;
        androidx.compose.foundation.interaction.m mVar;
        C0618q1 c0618q2;
        boolean z11;
        androidx.compose.ui.p pVar2;
        boolean z12 = this.$checked;
        Function1 function2 = this.$onCheckedChange;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z13 = this.$enabled;
        androidx.compose.ui.graphics.W wA = this.$shape;
        C0618q1 c0618q3 = this.$colors;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        final Function2 function3 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1676089246);
        if ((i12 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.g(z12) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i12 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(function2) ? 32 : 16;
        }
        int i13 = i12 & 4;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.f(pVar3) ? 256 : 128;
        }
        int i14 = i12 & 8;
        if (i14 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.g(z13) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i12 & 16) == 0 && c0691n.f(wA)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i12 & 32) == 0 && c0691n.f(c0618q3)) ? 131072 : DataUtil.SIZE_64K;
        }
        int i15 = i12 & 64;
        int i16 = 1572864;
        if (i15 != 0) {
            i10 |= i16;
        } else if ((iV & 1572864) == 0) {
            i16 = c0691n.f(mVar2) ? 1048576 : 524288;
            i10 |= i16;
        }
        if ((i12 & 128) != 0) {
            i10 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i10 |= c0691n.h(function3) ? 8388608 : 4194304;
        }
        if ((4793491 & i10) == 4793490 && c0691n.z()) {
            c0691n.N();
            i11 = i12;
            function1 = function2;
            mVar = mVar2;
            c0618q2 = c0618q3;
            w = wA;
            z11 = z13;
            pVar2 = pVar3;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i13 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                }
                if (i14 != 0) {
                    z13 = true;
                }
                if ((i12 & 16) != 0) {
                    c0691n.U(1265841879);
                    wA = J2.a(AbstractC2203s.f39015b, c0691n);
                    c0691n.q(false);
                    i10 &= -57345;
                }
                if ((i12 & 32) != 0) {
                    c0691n.U(-19426557);
                    long jD = AbstractC0572h0.d(AbstractC2206v.f39060g, c0691n);
                    C0618q1 c0618q4 = new C0618q1(jD, AbstractC0572h0.b(jD, c0691n), C0737u.b(0.12f, AbstractC0572h0.d(AbstractC2206v.c, c0691n)), C0737u.b(0.38f, AbstractC0572h0.d(AbstractC2206v.f39057d, c0691n)), AbstractC0572h0.d(AbstractC2206v.f39058e, c0691n), AbstractC0572h0.d(AbstractC2206v.f39059f, c0691n));
                    c0691n.q(false);
                    i10 &= -458753;
                    c0618q3 = c0618q4;
                }
                if (i15 != 0) {
                    c0691n.U(353404489);
                    Object objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    z10 = false;
                    c0691n.q(false);
                } else {
                    z10 = false;
                }
                c0618q1 = c0618q3;
                pVar = pVar3;
            } else {
                c0691n.N();
                if ((i12 & 16) != 0) {
                    i10 &= -57345;
                }
                if ((i12 & 32) != 0) {
                    i10 &= -458753;
                }
                z10 = false;
                pVar = pVar3;
                c0618q1 = c0618q3;
            }
            c0691n.r();
            androidx.compose.foundation.interaction.m mVar3 = mVar2;
            z12 = z12;
            androidx.compose.ui.p pVar4 = pVar;
            function1 = function2;
            i11 = i12;
            AbstractC0550c3.c(z12, function1, androidx.compose.ui.semantics.n.b(pVar, z10, new Function1() { // from class: androidx.compose.material3.IconButtonKt$FilledTonalIconToggleButton$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.p(vVar, 1);
                }
            }), z13, wA, ((C0737u) c0618q1.a(z13, z12, c0691n).getValue()).f11265a, ((C0737u) c0618q1.b(z13, z12, c0691n).getValue()).f11265a, null, mVar3, androidx.compose.runtime.internal.b.b(c0691n, -58218680, new Function2() { // from class: androidx.compose.material3.IconButtonKt$FilledTonalIconToggleButton$3
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                    if ((i17 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarL = androidx.compose.foundation.layout.j0.l(androidx.compose.ui.m.f11532a, AbstractC2206v.f39056b);
                    androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                    Function2 function4 = function3;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n3);
                    c0691n3.U(-1323940314);
                    int i18 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hC, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function5 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i18))) {
                        androidx.appcompat.widget.d1.v(i18, c0691n3, i18, function5);
                    }
                    androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                    androidx.appcompat.widget.d1.D(function4, c0691n3, 0, false, true);
                    c0691n3.q(false);
                    c0691n3.q(false);
                }
            }), c0691n, 64638 & i10, 896);
            w = wA;
            mVar = mVar3;
            c0618q2 = c0618q1;
            z11 = z13;
            pVar2 = pVar4;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new IconButtonKt$FilledTonalIconToggleButton$4(z12, function1, pVar2, z11, w, c0618q2, mVar, function3, iV, i11);
        }
    }
}
