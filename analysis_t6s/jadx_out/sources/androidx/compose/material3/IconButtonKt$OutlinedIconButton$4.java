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
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class IconButtonKt$OutlinedIconButton$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0491q $border;
    final /* synthetic */ C0608o1 $colors;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconButtonKt$OutlinedIconButton$4(p051dc.a aVar, androidx.compose.ui.p pVar, boolean z10, androidx.compose.ui.graphics.W w, C0608o1 c0608o1, C0491q c0491q, androidx.compose.foundation.interaction.m mVar, Function2 function2, int i3, int i10) {
        super(2);
        this.$onClick = aVar;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$shape = w;
        this.$colors = c0608o1;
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

    /* JADX WARN: Type inference failed for: r10v11, types: [androidx.compose.material3.IconButtonKt$OutlinedIconButton$3, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        boolean z10;
        C0608o1 c0608o1;
        int i11;
        androidx.compose.ui.p pVar;
        p051dc.a aVar;
        int i12;
        androidx.compose.ui.graphics.W w;
        C0491q c0491q;
        androidx.compose.foundation.interaction.m mVar;
        C0608o1 c0608o2;
        boolean z11;
        androidx.compose.ui.p pVar2;
        p051dc.a aVar2 = this.$onClick;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z12 = this.$enabled;
        androidx.compose.ui.graphics.W wA = this.$shape;
        C0608o1 c0608o3 = this.$colors;
        C0491q c0491qO = this.$border;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        final Function2 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i13 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1746603025);
        if ((i13 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(aVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i14 = i13 & 2;
        if (i14 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar3) ? 32 : 16;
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
            i10 |= ((i13 & 16) == 0 && c0691n.f(c0608o3)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i13 & 32) == 0 && c0691n.f(c0491qO)) ? 131072 : DataUtil.SIZE_64K;
        }
        int i16 = i13 & 64;
        int i17 = 1572864;
        if (i16 != 0) {
            i10 |= i17;
        } else if ((iV & 1572864) == 0) {
            i17 = c0691n.f(mVar2) ? 1048576 : 524288;
            i10 |= i17;
        }
        if ((i13 & 128) != 0) {
            i10 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i10 |= c0691n.h(function2) ? 8388608 : 4194304;
        }
        if ((4793491 & i10) == 4793490 && c0691n.z()) {
            c0691n.N();
            i12 = iV;
            aVar = aVar2;
            mVar = mVar2;
            c0491q = c0491qO;
            c0608o2 = c0608o3;
            w = wA;
            z11 = z12;
            pVar2 = pVar3;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i14 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                }
                if (i15 != 0) {
                    z12 = true;
                }
                if ((i13 & 8) != 0) {
                    c0691n.U(1327125527);
                    wA = J2.a(p285y.I.f38567a, c0691n);
                    c0691n.q(false);
                    i10 &= -7169;
                }
                if ((i13 & 16) != 0) {
                    c0691n.U(-1030517545);
                    long j = C0737u.f11262e;
                    long j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    C0608o1 c0608o4 = new C0608o1(j, j2, j, C0737u.b(0.38f, j2));
                    c0691n.q(false);
                    i10 &= -57345;
                    c0608o3 = c0608o4;
                }
                if ((i13 & 32) != 0) {
                    c0491qO = AbstractC0581j.O(z12, c0691n);
                    i10 &= -458753;
                }
                if (i16 != 0) {
                    c0691n.U(1332264784);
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
                c0608o1 = c0608o3;
                i11 = i10;
                pVar = pVar3;
            } else {
                c0691n.N();
                if ((i13 & 8) != 0) {
                    i10 &= -7169;
                }
                if ((i13 & 16) != 0) {
                    i10 &= -57345;
                }
                if ((i13 & 32) != 0) {
                    i10 &= -458753;
                }
                z10 = false;
                pVar = pVar3;
                c0608o1 = c0608o3;
                i11 = i10;
            }
            androidx.compose.foundation.interaction.m mVar3 = mVar2;
            c0691n.r();
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVar, z10, new Function1() { // from class: androidx.compose.material3.IconButtonKt$OutlinedIconButton$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.p(vVar, 0);
                }
            });
            int i18 = i11 & 8078;
            int i19 = i11 << 9;
            int i20 = i18 | (234881024 & i19) | (i19 & 1879048192);
            androidx.compose.ui.p pVar4 = pVar;
            aVar = aVar2;
            i12 = iV;
            C0491q c0491q2 = c0491qO;
            AbstractC0550c3.d(aVar, pVarB, z12, wA, z12 ? c0608o1.f10380a : c0608o1.c, z12 ? c0608o1.f10381b : c0608o1.f10382d, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, c0491q2, mVar3, androidx.compose.runtime.internal.b.b(c0691n, 582332538, new Function2() { // from class: androidx.compose.material3.IconButtonKt$OutlinedIconButton$3
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i21) {
                    if ((i21 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarL = androidx.compose.foundation.layout.j0.l(androidx.compose.ui.m.f11532a, p285y.I.f38568b);
                    androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                    Function2 function3 = function2;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n3);
                    c0691n3.U(-1323940314);
                    int i22 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar3 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar3);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hC, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function4 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i22))) {
                        androidx.appcompat.widget.d1.v(i22, c0691n3, i22, function4);
                    }
                    androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                    androidx.appcompat.widget.d1.D(function3, c0691n3, 0, false, true);
                    c0691n3.q(false);
                    c0691n3.q(false);
                }
            }), c0691n, i20, 192);
            w = wA;
            c0491q = c0491q2;
            mVar = mVar3;
            c0608o2 = c0608o1;
            z11 = z12;
            pVar2 = pVar4;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new IconButtonKt$OutlinedIconButton$4(aVar, pVar2, z11, w, c0608o2, c0491q, mVar, function2, i12, i13);
        }
    }
}
