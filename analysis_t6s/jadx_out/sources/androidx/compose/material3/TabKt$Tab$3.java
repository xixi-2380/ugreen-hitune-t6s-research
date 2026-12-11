package androidx.compose.material3;

import androidx.compose.foundation.layout.InterfaceC0469u;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TabKt$Tab$3 extends Lambda implements Function2 {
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
    public TabKt$Tab$3(boolean z10, p051dc.a aVar, androidx.compose.ui.p pVar, boolean z11, Function2 function2, Function2 function3, long j, long j2, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
        super(2);
        this.$selected = z10;
        this.$onClick = aVar;
        this.$modifier = pVar;
        this.$enabled = z11;
        this.$text = function2;
        this.$icon = function3;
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

    /* JADX WARN: Type inference failed for: r10v4, types: [androidx.compose.material3.TabKt$Tab$styledText$1$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r11v4, types: [androidx.compose.material3.TabKt$Tab$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        boolean z10;
        Function2 function2;
        C0691n c0691n;
        long j;
        androidx.compose.foundation.interaction.m mVar;
        long j2;
        Function2 function3;
        boolean z11 = this.$selected;
        p051dc.a aVar = this.$onClick;
        androidx.compose.ui.p pVar = this.$modifier;
        boolean z12 = this.$enabled;
        Function2 function4 = this.$text;
        Function2 function5 = this.$icon;
        long j3 = this.$selectedContentColor;
        long j9 = this.$unselectedContentColor;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i13 = this.$$default;
        float f10 = AbstractC0600m3.f10346a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-350627181);
        if ((i13 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.g(z11) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i13 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(aVar) ? 32 : 16;
        }
        int i14 = i13 & 4;
        if (i14 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.f(pVar) ? 256 : 128;
        }
        int i15 = i13 & 8;
        if (i15 != 0) {
            i10 |= 3072;
            i11 = i15;
        } else {
            i11 = i15;
            if ((iV & 3072) == 0) {
                i10 |= c0691n2.g(z12) ? 2048 : 1024;
            }
        }
        int i16 = i13 & 16;
        if (i16 != 0) {
            i10 |= 24576;
            i12 = i16;
        } else {
            i12 = i16;
            if ((iV & 24576) == 0) {
                i10 |= c0691n2.h(function4) ? 16384 : 8192;
            }
        }
        int i17 = i13 & 32;
        int i18 = 196608;
        if (i17 != 0) {
            i10 |= i18;
        } else if ((iV & 196608) == 0) {
            i18 = c0691n2.h(function5) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i18;
        }
        if ((iV & 1572864) == 0) {
            i10 |= ((i13 & 64) == 0 && c0691n2.e(j3)) ? 1048576 : 524288;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i13 & 128) == 0 && c0691n2.e(j9)) ? 8388608 : 4194304;
        }
        int i19 = i13 & 256;
        int i20 = 100663296;
        if (i19 != 0) {
            i10 |= i20;
        } else if ((iV & 100663296) == 0) {
            i20 = c0691n2.f(mVar2) ? 67108864 : 33554432;
            i10 |= i20;
        }
        if ((i10 & 38347923) == 38347922 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
            z10 = z11;
            mVar = mVar2;
            j = j9;
            j2 = j3;
            function2 = function5;
            function3 = function4;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i14 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i11 != 0) {
                    z12 = true;
                }
                if (i12 != 0) {
                    function4 = null;
                }
                if (i17 != 0) {
                    function5 = null;
                }
                if ((i13 & 64) != 0) {
                    j3 = ((C0737u) c0691n2.k(AbstractC0640v0.f10525a)).f11265a;
                    i10 &= -3670017;
                }
                if ((i13 & 128) != 0) {
                    i10 &= -29360129;
                    j9 = j3;
                }
                if (i19 != 0) {
                    c0691n2.U(1665134950);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
            } else {
                c0691n2.N();
                if ((i13 & 64) != 0) {
                    i10 &= -3670017;
                }
                if ((i13 & 128) != 0) {
                    i10 &= -29360129;
                }
            }
            final Function2 function6 = function4;
            final Function2 function7 = function5;
            long j10 = j3;
            long j11 = j9;
            androidx.compose.foundation.interaction.m mVar3 = mVar2;
            c0691n2.r();
            final androidx.compose.runtime.internal.a aVarB = function6 != null ? androidx.compose.runtime.internal.b.b(c0691n2, 708874428, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$styledText$1$1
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
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    z3.a(androidx.compose.ui.text.B.a(Q3.a((O3) ((C0691n) interfaceC0683j2).k(Q3.f9996a), p285y.N.f38639g), 0L, 0L, null, null, 0L, 0L, null, 16744447), function6, interfaceC0683j2, 0);
                }
            }) : null;
            int i21 = i10 >> 6;
            z10 = z11;
            AbstractC0600m3.a(z10, aVar, pVar, z12, j10, j11, mVar3, androidx.compose.runtime.internal.b.b(c0691n2, 1540996038, new p051dc.o() { // from class: androidx.compose.material3.TabKt$Tab$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((InterfaceC0469u) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0469u interfaceC0469u, InterfaceC0683j interfaceC0683j2, int i22) {
                    if ((i22 & 17) == 16) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    AbstractC0600m3.c(aVarB, function7, interfaceC0683j2, 0);
                }
            }), c0691n2, (i10 & 896) | (i10 & 14) | 12582912 | (i10 & 112) | (i10 & 7168) | (57344 & i21) | (458752 & i21) | (i21 & 3670016), 0);
            function2 = function7;
            c0691n = c0691n2;
            j = j11;
            mVar = mVar3;
            j2 = j10;
            function3 = function6;
        }
        boolean z13 = z12;
        androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TabKt$Tab$3(z10, aVar, pVar2, z13, function3, function2, j2, j, mVar, iV, i13);
        }
    }
}
