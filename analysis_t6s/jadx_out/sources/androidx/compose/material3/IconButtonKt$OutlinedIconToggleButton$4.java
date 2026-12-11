package androidx.compose.material3;

import androidx.compose.foundation.C0491q;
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

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class IconButtonKt$OutlinedIconToggleButton$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0491q $border;
    final /* synthetic */ boolean $checked;
    final /* synthetic */ C0618q1 $colors;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onCheckedChange;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconButtonKt$OutlinedIconToggleButton$4(boolean z10, Function1 function1, androidx.compose.ui.p pVar, boolean z11, androidx.compose.ui.graphics.W w, C0618q1 c0618q1, C0491q c0491q, androidx.compose.foundation.interaction.m mVar, Function2 function2, int i3, int i10) {
        super(2);
        this.$checked = z10;
        this.$onCheckedChange = function1;
        this.$modifier = pVar;
        this.$enabled = z11;
        this.$shape = w;
        this.$colors = c0618q1;
        this.$border = c0491q;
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

    /* JADX WARN: Type inference failed for: r8v8, types: [androidx.compose.material3.IconButtonKt$OutlinedIconToggleButton$3, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        boolean z10;
        boolean z11;
        C0618q1 c0618q1;
        androidx.compose.ui.p pVar;
        C0491q c0491qO;
        Function1 function1;
        int i11;
        androidx.compose.ui.graphics.W w;
        C0491q c0491q;
        androidx.compose.foundation.interaction.m mVar;
        C0618q1 c0618q2;
        boolean z12;
        androidx.compose.ui.p pVar2;
        boolean z13 = this.$checked;
        Function1 function2 = this.$onCheckedChange;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z14 = this.$enabled;
        androidx.compose.ui.graphics.W wA = this.$shape;
        C0618q1 c0618q3 = this.$colors;
        C0491q c0491q2 = this.$border;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        final Function2 function3 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1470292106);
        if ((i12 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.g(z13) ? 4 : 2) | iV;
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
            i10 |= c0691n.g(z14) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i12 & 16) == 0 && c0691n.f(wA)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i12 & 32) == 0 && c0691n.f(c0618q3)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & iV) == 0) {
            i10 |= ((i12 & 64) == 0 && c0691n.f(c0491q2)) ? 1048576 : 524288;
        }
        int i15 = i12 & 128;
        int i16 = 12582912;
        if (i15 != 0) {
            i10 |= i16;
        } else if ((iV & 12582912) == 0) {
            i16 = c0691n.f(mVar2) ? 8388608 : 4194304;
            i10 |= i16;
        }
        if ((i12 & 256) != 0) {
            i10 |= 100663296;
        } else if ((iV & 100663296) == 0) {
            i10 |= c0691n.h(function3) ? 67108864 : 33554432;
        }
        if ((38347923 & i10) == 38347922 && c0691n.z()) {
            c0691n.N();
            function1 = function2;
            mVar = mVar2;
            i11 = i12;
            c0491q = c0491q2;
            c0618q2 = c0618q3;
            w = wA;
            z12 = z14;
            pVar2 = pVar3;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i13 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                }
                if (i14 != 0) {
                    z14 = true;
                }
                if ((i12 & 16) != 0) {
                    c0691n.U(1327125527);
                    wA = J2.a(p285y.I.f38567a, c0691n);
                    c0691n.q(false);
                    i10 &= -57345;
                }
                if ((i12 & 32) != 0) {
                    c0691n.U(2130592709);
                    long j = C0737u.f11262e;
                    long j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    long jB = C0737u.b(0.38f, j2);
                    long jD = AbstractC0572h0.d(p285y.I.c, c0691n);
                    C0618q1 c0618q4 = new C0618q1(j, j2, j, jB, jD, AbstractC0572h0.b(jD, c0691n));
                    z10 = false;
                    c0691n.q(false);
                    i10 &= -458753;
                    c0618q3 = c0618q4;
                } else {
                    z10 = false;
                }
                if ((i12 & 64) != 0) {
                    c0691n.U(1244729690);
                    if (z13) {
                        c0691n.q(z10);
                        c0491qO = null;
                    } else {
                        c0491qO = AbstractC0581j.O(z14, c0691n);
                        c0691n.q(z10);
                    }
                    c0491q2 = c0491qO;
                    i10 &= -3670017;
                }
                if (i15 != 0) {
                    c0691n.U(1810360331);
                    Object objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    z11 = false;
                    c0691n.q(false);
                } else {
                    z11 = false;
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
                if ((i12 & 64) != 0) {
                    i10 &= -3670017;
                }
                z11 = false;
                pVar = pVar3;
                c0618q1 = c0618q3;
            }
            androidx.compose.foundation.interaction.m mVar3 = mVar2;
            c0691n.r();
            androidx.compose.ui.graphics.W w3 = wA;
            z13 = z13;
            androidx.compose.ui.p pVar4 = pVar;
            function1 = function2;
            i11 = i12;
            C0491q c0491q3 = c0491q2;
            AbstractC0550c3.c(z13, function1, androidx.compose.ui.semantics.n.b(pVar, z11, new Function1() { // from class: androidx.compose.material3.IconButtonKt$OutlinedIconToggleButton$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.p(vVar, 1);
                }
            }), z14, w3, ((C0737u) c0618q1.a(z14, z13, c0691n).getValue()).f11265a, ((C0737u) c0618q1.b(z14, z13, c0691n).getValue()).f11265a, c0491q3, mVar3, androidx.compose.runtime.internal.b.b(c0691n, 1207657396, new Function2() { // from class: androidx.compose.material3.IconButtonKt$OutlinedIconToggleButton$3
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
                    androidx.compose.ui.p pVarL = androidx.compose.foundation.layout.j0.l(androidx.compose.ui.m.f11532a, p285y.I.f38568b);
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
            }), c0691n, (64638 & i10) | (1879048192 & (i10 << 9)), 384);
            w = w3;
            c0491q = c0491q3;
            mVar = mVar3;
            c0618q2 = c0618q1;
            z12 = z14;
            pVar2 = pVar4;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new IconButtonKt$OutlinedIconToggleButton$4(z13, function1, pVar2, z12, w, c0618q2, c0491q, mVar, function3, iV, i11);
        }
    }
}
