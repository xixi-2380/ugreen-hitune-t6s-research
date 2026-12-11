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
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p285y.AbstractC2203s;
import p285y.AbstractC2206v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class IconButtonKt$FilledTonalIconButton$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0608o1 $colors;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconButtonKt$FilledTonalIconButton$4(p051dc.a aVar, androidx.compose.ui.p pVar, boolean z10, androidx.compose.ui.graphics.W w, C0608o1 c0608o1, androidx.compose.foundation.interaction.m mVar, Function2 function2, int i3, int i10) {
        super(2);
        this.$onClick = aVar;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$shape = w;
        this.$colors = c0608o1;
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

    /* JADX WARN: Type inference failed for: r13v6, types: [androidx.compose.material3.IconButtonKt$FilledTonalIconButton$3, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        boolean z10;
        androidx.compose.foundation.interaction.m mVar;
        Function2 function2;
        int i11;
        int i12;
        androidx.compose.ui.graphics.W w;
        androidx.compose.foundation.interaction.m mVar2;
        C0608o1 c0608o1;
        boolean z11;
        androidx.compose.ui.p pVar;
        p051dc.a aVar = this.$onClick;
        androidx.compose.ui.p pVar2 = this.$modifier;
        boolean z12 = this.$enabled;
        androidx.compose.ui.graphics.W wA = this.$shape;
        C0608o1 c0608o2 = this.$colors;
        androidx.compose.foundation.interaction.m mVar3 = this.$interactionSource;
        final Function2 function3 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i13 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-783937767);
        if ((i13 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(aVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i14 = i13 & 2;
        if (i14 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar2) ? 32 : 16;
        }
        int i15 = i13 & 4;
        if (i15 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.g(z12) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i13 & 8) == 0 && c0691n.f(wA)) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i13 & 16) == 0 && c0691n.f(c0608o2)) ? 16384 : 8192;
        }
        int i16 = i13 & 32;
        int i17 = 196608;
        if (i16 != 0) {
            i10 |= i17;
        } else if ((iV & 196608) == 0) {
            i17 = c0691n.f(mVar3) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i17;
        }
        if ((i13 & 64) != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n.h(function3) ? 1048576 : 524288;
        }
        if ((i10 & 599187) == 599186 && c0691n.z()) {
            c0691n.N();
            function2 = function3;
            i11 = iV;
            i12 = i13;
            mVar2 = mVar3;
            c0608o1 = c0608o2;
            w = wA;
            z11 = z12;
            pVar = pVar2;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i14 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i15 != 0) {
                    z12 = true;
                }
                if ((i13 & 8) != 0) {
                    c0691n.U(1265841879);
                    wA = J2.a(AbstractC2203s.f39015b, c0691n);
                    c0691n.q(false);
                    i10 &= -7169;
                }
                if ((i13 & 16) != 0) {
                    c0691n.U(-18532843);
                    long jD = AbstractC0572h0.d(AbstractC2206v.f39055a, c0691n);
                    C0608o1 c0608o3 = new C0608o1(jD, AbstractC0572h0.b(jD, c0691n), C0737u.b(0.12f, AbstractC0572h0.d(AbstractC2206v.c, c0691n)), C0737u.b(0.38f, AbstractC0572h0.d(AbstractC2206v.f39057d, c0691n)));
                    c0691n.q(false);
                    i10 &= -57345;
                    c0608o2 = c0608o3;
                }
                if (i16 != 0) {
                    c0691n.U(1459260166);
                    Object objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    z10 = false;
                    c0691n.q(false);
                } else {
                    z10 = false;
                }
                mVar = mVar3;
            } else {
                c0691n.N();
                if ((i13 & 8) != 0) {
                    i10 &= -7169;
                }
                if ((i13 & 16) != 0) {
                    i10 &= -57345;
                }
                mVar = mVar3;
                z10 = false;
                i13 = i13;
            }
            c0691n.r();
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVar2, z10, new Function1() { // from class: androidx.compose.material3.IconButtonKt$FilledTonalIconButton$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.p(vVar, 0);
                }
            });
            C0608o1 c0608o4 = c0608o2;
            aVar = aVar;
            function2 = function3;
            i11 = iV;
            i12 = i13;
            AbstractC0550c3.d(aVar, pVarB, z12, wA, z12 ? c0608o2.f10380a : c0608o2.c, z12 ? c0608o2.f10381b : c0608o2.f10382d, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, mVar, androidx.compose.runtime.internal.b.b(c0691n, -1772884636, new Function2() { // from class: androidx.compose.material3.IconButtonKt$FilledTonalIconButton$3
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i18) {
                    if ((i18 & 3) == 2) {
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
                    int i19 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar2 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar2);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hC, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function5 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i19))) {
                        androidx.appcompat.widget.d1.v(i19, c0691n3, i19, function5);
                    }
                    androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                    androidx.appcompat.widget.d1.D(function4, c0691n3, 0, false, true);
                    c0691n3.q(false);
                    c0691n3.q(false);
                }
            }), c0691n, (i10 & 8078) | ((i10 << 12) & 1879048192), 448);
            w = wA;
            mVar2 = mVar;
            c0608o1 = c0608o4;
            z11 = z12;
            pVar = pVar2;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new IconButtonKt$FilledTonalIconButton$4(aVar, pVar, z11, w, c0608o1, mVar2, function2, i11, i12);
        }
    }
}
