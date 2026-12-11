package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.C0455f;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TabKt$LeadingIconTab$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2 $icon;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ boolean $selected;
    final /* synthetic */ long $selectedContentColor;
    final /* synthetic */ Function2 $text;
    final /* synthetic */ long $unselectedContentColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabKt$LeadingIconTab$3(boolean z10, p051dc.a aVar, Function2 function2, Function2 function3, androidx.compose.ui.p pVar, boolean z11, long j, long j2, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
        super(2);
        this.$selected = z10;
        this.$onClick = aVar;
        this.$text = function2;
        this.$icon = function3;
        this.$modifier = pVar;
        this.$enabled = z11;
        this.$selectedContentColor = j;
        this.$unselectedContentColor = j2;
        this.$interactionSource = mVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [androidx.compose.material3.TabKt$LeadingIconTab$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        final androidx.compose.foundation.interaction.m mVar;
        long j;
        androidx.compose.ui.p pVar;
        long j2;
        p051dc.a aVar;
        Function2 function2;
        androidx.compose.ui.p pVar2;
        boolean z10;
        androidx.compose.foundation.interaction.m mVar2;
        long j3;
        final boolean z11 = this.$selected;
        final p051dc.a aVar2 = this.$onClick;
        final Function2 function3 = this.$text;
        final Function2 function4 = this.$icon;
        androidx.compose.ui.p pVar3 = this.$modifier;
        final boolean z12 = this.$enabled;
        long j9 = this.$selectedContentColor;
        long j10 = this.$unselectedContentColor;
        androidx.compose.foundation.interaction.m mVar3 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        float f10 = AbstractC0600m3.f10346a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-777316544);
        if ((i12 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.g(z11) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i12 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(aVar2) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.h(function3) ? 256 : 128;
        }
        if ((i12 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.h(function4) ? 2048 : 1024;
        }
        int i13 = i12 & 16;
        if (i13 != 0) {
            i10 |= 24576;
            i11 = i13;
        } else {
            i11 = i13;
            if ((iV & 24576) == 0) {
                i10 |= c0691n.f(pVar3) ? 16384 : 8192;
            }
        }
        int i14 = i12 & 32;
        int i15 = 196608;
        if (i14 != 0) {
            i10 |= i15;
        } else if ((iV & 196608) == 0) {
            i15 = c0691n.g(z12) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i15;
        }
        if ((iV & 1572864) == 0) {
            i10 |= ((i12 & 64) == 0 && c0691n.e(j9)) ? 1048576 : 524288;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i12 & 128) == 0 && c0691n.e(j10)) ? 8388608 : 4194304;
        }
        int i16 = i12 & 256;
        int i17 = 100663296;
        if (i16 != 0) {
            i10 |= i17;
        } else if ((iV & 100663296) == 0) {
            i17 = c0691n.f(mVar3) ? 67108864 : 33554432;
            i10 |= i17;
        }
        if ((i10 & 38347923) == 38347922 && c0691n.z()) {
            c0691n.N();
            function2 = function4;
            mVar2 = mVar3;
            j = j10;
            j3 = j9;
            z10 = z12;
            pVar2 = pVar3;
            aVar = aVar2;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                androidx.compose.ui.p pVar4 = i11 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if (i14 != 0) {
                    z12 = true;
                }
                if ((i12 & 64) != 0) {
                    j9 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    i10 &= -3670017;
                }
                if ((i12 & 128) != 0) {
                    i10 &= -29360129;
                    j10 = j9;
                }
                if (i16 != 0) {
                    c0691n.U(-788247595);
                    Object objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                }
                mVar = mVar3;
                j = j10;
                pVar = pVar4;
                j2 = j9;
            } else {
                c0691n.N();
                if ((i12 & 64) != 0) {
                    i10 &= -3670017;
                }
                if ((i12 & 128) != 0) {
                    i10 &= -29360129;
                }
                mVar = mVar3;
                j = j10;
                j2 = j9;
                pVar = pVar3;
            }
            c0691n.r();
            final androidx.compose.material.ripple.d dVarA = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j2, c0691n, ((i10 >> 12) & 896) | 6, 2);
            final androidx.compose.ui.p pVar5 = pVar;
            aVar = aVar2;
            function2 = function4;
            boolean z13 = z12;
            int i18 = i10 >> 18;
            AbstractC0600m3.b(j2, j, z11, androidx.compose.runtime.internal.b.b(c0691n, -429037564, new Function2() { // from class: androidx.compose.material3.TabKt$LeadingIconTab$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                    if ((i19 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarF0 = AbstractC0451b.p(androidx.compose.foundation.selection.a.a(androidx.compose.foundation.layout.j0.c(pVar5, AbstractC0600m3.f10346a), z11, mVar, dVarA, z12, new androidx.compose.ui.semantics.h(4), aVar2), AbstractC0600m3.c, CropImageView.DEFAULT_ASPECT_RATIO, 2).f0(androidx.compose.foundation.layout.j0.f8717a);
                    C0455f c0455f = AbstractC0460k.f8726e;
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    Function2 function5 = function4;
                    Function2 function6 = function3;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0455f, hVar, c0691n3);
                    c0691n3.U(-1323940314);
                    int i20 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar3 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar3);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hA, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function7 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i20))) {
                        androidx.appcompat.widget.d1.v(i20, c0691n3, i20, function7);
                    }
                    androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                    function5.invoke(c0691n3, 0);
                    AbstractC0451b.d(c0691n3, androidx.compose.foundation.layout.j0.k(androidx.compose.ui.m.f11532a, AbstractC0600m3.f10351g));
                    z3.a(androidx.compose.ui.text.B.a(Q3.a((O3) c0691n3.k(Q3.f9996a), p285y.N.f38639g), 0L, 0L, null, null, 0L, 0L, null, 16744447), function6, c0691n3, 0);
                    androidx.appcompat.widget.d1.A(c0691n3, false, true, false, false);
                }
            }), c0691n, (i18 & 112) | (i18 & 14) | 3072 | ((i10 << 6) & 896));
            z11 = z11;
            pVar2 = pVar5;
            z10 = z13;
            mVar2 = mVar;
            j3 = j2;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TabKt$LeadingIconTab$3(z11, aVar, function3, function2, pVar2, z10, j3, j, mVar2, iV, i12);
        }
    }
}
