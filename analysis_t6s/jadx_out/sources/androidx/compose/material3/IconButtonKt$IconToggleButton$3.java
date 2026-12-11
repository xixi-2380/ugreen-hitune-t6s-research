package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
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
import p285y.AbstractC2208x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class IconButtonKt$IconToggleButton$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $checked;
    final /* synthetic */ C0618q1 $colors;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onCheckedChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconButtonKt$IconToggleButton$3(boolean z10, Function1 function1, androidx.compose.ui.p pVar, boolean z11, C0618q1 c0618q1, androidx.compose.foundation.interaction.m mVar, Function2 function2, int i3, int i10) {
        super(2);
        this.$checked = z10;
        this.$onCheckedChange = function1;
        this.$modifier = pVar;
        this.$enabled = z11;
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

    /* JADX WARN: Code duplicated, block: B:103:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:109:0x0201  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        C0618q1 c0618q1;
        androidx.compose.ui.p pVar;
        boolean z10;
        C0691n c0691n;
        int i13;
        p051dc.a aVar;
        Function2 function2;
        androidx.compose.foundation.interaction.m mVar;
        androidx.compose.ui.p pVar2;
        C0618q1 c0618q2;
        boolean z11 = this.$checked;
        Function1 function1 = this.$onCheckedChange;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z12 = this.$enabled;
        C0618q1 c0618q3 = this.$colors;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        Function2 function3 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i14 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(692561811);
        if ((i14 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.g(z11) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i14 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function1) ? 32 : 16;
        }
        int i15 = i14 & 4;
        if (i15 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.f(pVar3) ? 256 : 128;
        }
        int i16 = i14 & 8;
        if (i16 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.g(z12) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i14 & 16) == 0 && c0691n2.f(c0618q3)) ? 16384 : 8192;
        }
        int i17 = i14 & 32;
        int i18 = 196608;
        if (i17 != 0) {
            i10 |= i18;
        } else if ((iV & 196608) == 0) {
            i18 = c0691n2.f(mVar2) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i18;
        }
        if ((i14 & 64) != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n2.h(function3) ? 1048576 : 524288;
        }
        if ((i10 & 599187) == 599186 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
            mVar = mVar2;
            c0618q2 = c0618q3;
            z10 = z12;
            pVar2 = pVar3;
        } else {
            c0691n2.P();
            int i19 = i10;
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i15 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                }
                if (i16 != 0) {
                    z12 = true;
                }
                if ((i14 & 16) != 0) {
                    c0691n2.U(-2020719549);
                    long j = C0737u.f11262e;
                    long j2 = ((C0737u) c0691n2.k(AbstractC0640v0.f10525a)).f11265a;
                    C0618q1 c0618q4 = new C0618q1(j, j2, j, C0737u.b(0.38f, j2), j, AbstractC0572h0.d(AbstractC2208x.f39085b, c0691n2));
                    c0691n2.q(false);
                    i11 = i19 & (-57345);
                    c0618q3 = c0618q4;
                } else {
                    i11 = i19;
                }
                if (i17 != 0) {
                    c0691n2.U(155032829);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
            } else {
                c0691n2.N();
                if ((i14 & 16) != 0) {
                    i11 = i19 & (-57345);
                } else {
                    pVar = pVar3;
                    c0618q1 = c0618q3;
                    i12 = i19;
                }
                z10 = z12;
                c0691n2.r();
                androidx.compose.runtime.R0 r3 = AbstractC0627s1.f10485a;
                androidx.compose.ui.p pVarF0 = pVar.f0(MinimumInteractiveModifier.f9944a);
                float f10 = AbstractC2208x.f39086d;
                c0691n = c0691n2;
                androidx.compose.foundation.interaction.m mVar3 = mVar2;
                androidx.compose.ui.p pVarC = androidx.compose.foundation.selection.a.c(AbstractC0446i.c(androidx.compose.ui.draw.f.b(androidx.compose.foundation.layout.j0.l(pVarF0, f10), J2.a(AbstractC2208x.c, c0691n2)), ((C0737u) c0618q1.a(z10, z11, c0691n2).getValue()).f11265a, androidx.compose.ui.graphics.C.f11108a), z11, mVar3, androidx.compose.material.ripple.m.a(false, f10 / 2, 0L, c0691n2, 54, 4), z10, new androidx.compose.ui.semantics.h(1), function1);
                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n);
                c0691n.U(-1323940314);
                i13 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC, C0775g.f11722f);
                C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
                function2 = C0775g.f11723g;
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i13))) {
                    androidx.appcompat.widget.d1.v(i13, c0691n, i13, function2);
                }
                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
                C0663c.a(androidx.compose.foundation.text.o.f(((C0737u) c0618q1.b(z10, z11, c0691n).getValue()).f11265a, AbstractC0640v0.f10525a), function3, c0691n, ((i12 >> 15) & 112) | 8);
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                mVar = mVar3;
                function1 = function1;
                pVar2 = pVar;
                c0618q2 = c0618q1;
            }
            i12 = i11;
            pVar = pVar3;
            c0618q1 = c0618q3;
            z10 = z12;
            c0691n2.r();
            androidx.compose.runtime.R0 r5 = AbstractC0627s1.f10485a;
            androidx.compose.ui.p pVarF1 = pVar.f0(MinimumInteractiveModifier.f9944a);
            float f11 = AbstractC2208x.f39086d;
            c0691n = c0691n2;
            androidx.compose.foundation.interaction.m mVar4 = mVar2;
            androidx.compose.ui.p pVarC2 = androidx.compose.foundation.selection.a.c(AbstractC0446i.c(androidx.compose.ui.draw.f.b(androidx.compose.foundation.layout.j0.l(pVarF1, f11), J2.a(AbstractC2208x.c, c0691n2)), ((C0737u) c0618q1.a(z10, z11, c0691n2).getValue()).f11265a, androidx.compose.ui.graphics.C.f11108a), z11, mVar4, androidx.compose.material.ripple.m.a(false, f11 / 2, 0L, c0691n2, 54, 4), z10, new androidx.compose.ui.semantics.h(1), function1);
            androidx.compose.ui.i iVar2 = androidx.compose.ui.b.f11019d;
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(iVar2, false, c0691n);
            c0691n.U(-1323940314);
            i13 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarC2);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC2, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M2, C0775g.f11721e);
            function2 = C0775g.f11723g;
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i13, c0691n, i13, function2);
            } else {
                androidx.appcompat.widget.d1.v(i13, c0691n, i13, function2);
            }
            androidx.appcompat.widget.d1.w(0, aVarL2, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            C0663c.a(androidx.compose.foundation.text.o.f(((C0737u) c0618q1.b(z10, z11, c0691n).getValue()).f11265a, AbstractC0640v0.f10525a), function3, c0691n, ((i12 >> 15) & 112) | 8);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            mVar = mVar4;
            function1 = function1;
            pVar2 = pVar;
            c0618q2 = c0618q1;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new IconButtonKt$IconToggleButton$3(z11, function1, pVar2, z10, c0618q2, mVar, function3, iV, i14);
        }
    }
}
