package androidx.compose.material3;

import androidx.compose.foundation.C0491q;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ChipKt$ElevatedSuggestionChip$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0491q $border;
    final /* synthetic */ C0537a0 $colors;
    final /* synthetic */ C0542b0 $elevation;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2 $icon;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ Function2 $label;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChipKt$ElevatedSuggestionChip$2(p051dc.a aVar, Function2 function2, androidx.compose.ui.p pVar, boolean z10, Function2 function3, androidx.compose.ui.graphics.W w, C0537a0 c0537a0, C0542b0 c0542b0, C0491q c0491q, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
        super(2);
        this.$onClick = aVar;
        this.$label = function2;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$icon = function3;
        this.$shape = w;
        this.$colors = c0537a0;
        this.$elevation = c0542b0;
        this.$border = c0491q;
        this.$interactionSource = mVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        androidx.compose.ui.p pVar;
        C0542b0 c0542b0;
        androidx.compose.foundation.interaction.m mVar;
        C0691n c0691n;
        Function2 function2;
        int i12;
        androidx.compose.ui.p pVar2;
        int i13;
        boolean z10;
        Function2 function3;
        androidx.compose.ui.graphics.W w;
        C0537a0 c0537a0;
        C0542b0 c0542b1;
        C0491q c0491q;
        androidx.compose.foundation.interaction.m mVar2;
        p051dc.a aVar = this.$onClick;
        Function2 function4 = this.$label;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z11 = this.$enabled;
        Function2 function5 = this.$icon;
        androidx.compose.ui.graphics.W wC = this.$shape;
        C0537a0 c0537a0A = this.$colors;
        C0542b0 c0542b0B = this.$elevation;
        C0491q c0491q2 = this.$border;
        androidx.compose.foundation.interaction.m mVar3 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i14 = this.$$default;
        float f10 = AbstractC0552d0.f10128a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-818834969);
        if ((i14 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.h(aVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i14 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function4) ? 32 : 16;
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
            i10 |= c0691n2.g(z11) ? 2048 : 1024;
        }
        int i17 = i14 & 16;
        if (i17 != 0) {
            i10 |= 24576;
            i11 = i17;
        } else {
            i11 = i17;
            if ((iV & 24576) == 0) {
                i10 |= c0691n2.h(function5) ? 16384 : 8192;
            }
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i14 & 32) == 0 && c0691n2.f(wC)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & iV) == 0) {
            i10 |= ((i14 & 64) == 0 && c0691n2.f(c0537a0A)) ? 1048576 : 524288;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i14 & 128) == 0 && c0691n2.f(c0542b0B)) ? 8388608 : 4194304;
        }
        int i18 = i14 & 256;
        int i19 = 100663296;
        if (i18 != 0) {
            i10 |= i19;
        } else if ((iV & 100663296) == 0) {
            i19 = c0691n2.f(c0491q2) ? 67108864 : 33554432;
            i10 |= i19;
        }
        int i20 = i14 & 512;
        int i21 = 805306368;
        if (i20 != 0) {
            i10 |= i21;
        } else if ((iV & 805306368) == 0) {
            i21 = c0691n2.f(mVar3) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i10 |= i21;
        }
        if ((i10 & 306783379) == 306783378 && c0691n2.z()) {
            c0691n2.N();
            i13 = iV;
            i12 = i14;
            c0691n = c0691n2;
            pVar2 = pVar3;
            mVar2 = mVar3;
            c0491q = c0491q2;
            c0542b1 = c0542b0B;
            c0537a0 = c0537a0A;
            w = wC;
            function3 = function5;
            z10 = z11;
            function2 = function4;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                androidx.compose.ui.p pVar4 = i15 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if (i16 != 0) {
                    z11 = true;
                }
                if (i11 != 0) {
                    function5 = null;
                }
                if ((i14 & 32) != 0) {
                    wC = AbstractC0545b3.c(c0691n2);
                    i10 &= -458753;
                }
                if ((i14 & 64) != 0) {
                    c0537a0A = AbstractC0545b3.a(c0691n2);
                    i10 &= -3670017;
                }
                if ((i14 & 128) != 0) {
                    c0542b0B = AbstractC0545b3.b(c0691n2);
                    i10 &= -29360129;
                }
                if (i18 != 0) {
                    c0491q2 = null;
                }
                if (i20 != 0) {
                    c0691n2.U(-1455582059);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
                pVar = pVar4;
                c0542b0 = c0542b0B;
                mVar = mVar3;
            } else {
                c0691n2.N();
                if ((i14 & 32) != 0) {
                    i10 &= -458753;
                }
                if ((i14 & 64) != 0) {
                    i10 &= -3670017;
                }
                if ((i14 & 128) != 0) {
                    i10 &= -29360129;
                }
                c0542b0 = c0542b0B;
                mVar = mVar3;
                pVar = pVar3;
            }
            Function2 function6 = function5;
            androidx.compose.ui.graphics.W w3 = wC;
            c0691n2.r();
            C0537a0 c0537a1 = c0537a0A;
            c0691n = c0691n2;
            int i22 = i10;
            int i23 = i22 << 6;
            androidx.compose.ui.p pVar5 = pVar;
            int i24 = i22 << 9;
            int i25 = (i23 & 3670016) | ((i22 >> 6) & 14) | 12582912 | ((i22 << 3) & 112) | ((i22 >> 3) & 896) | (i23 & 7168) | (i24 & 234881024) | (i24 & 1879048192);
            int i26 = i22 >> 21;
            int i27 = (i26 & 14) | 3456 | (i26 & 112) | ((i22 >> 15) & 57344);
            C0491q c0491q3 = c0491q2;
            boolean z12 = z11;
            function2 = function4;
            i12 = i14;
            pVar2 = pVar5;
            i13 = iV;
            AbstractC0552d0.a(pVar2, aVar, z12, function2, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.Z.f38707q), c0537a1.a(z11), function6, null, w3, c0537a1, c0542b0, c0491q3, AbstractC0545b3.f10116a, AbstractC0552d0.f10130d, mVar, c0691n, i25, i27);
            z10 = z12;
            function3 = function6;
            w = w3;
            c0537a0 = c0537a1;
            c0542b1 = c0542b0;
            c0491q = c0491q3;
            mVar2 = mVar;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ChipKt$ElevatedSuggestionChip$2(aVar, function2, pVar2, z10, function3, w, c0537a0, c0542b1, c0491q, mVar2, i13, i12);
        }
    }
}
