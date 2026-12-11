package androidx.compose.material3;

import androidx.compose.foundation.C0491q;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ChipKt$ElevatedSuggestionChip$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Z $border;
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
    public ChipKt$ElevatedSuggestionChip$4(p051dc.a aVar, Function2 function2, androidx.compose.ui.p pVar, boolean z10, Function2 function3, androidx.compose.ui.graphics.W w, C0537a0 c0537a0, C0542b0 c0542b0, Z z11, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
        super(2);
        this.$onClick = aVar;
        this.$label = function2;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$icon = function3;
        this.$shape = w;
        this.$colors = c0537a0;
        this.$elevation = c0542b0;
        this.$border = z11;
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
        Function2 function2;
        int i12;
        C0691n c0691n;
        androidx.compose.ui.p pVar2;
        boolean z10;
        Function2 function3;
        androidx.compose.ui.graphics.W w;
        C0537a0 c0537a0;
        C0542b0 c0542b1;
        androidx.compose.foundation.interaction.m mVar2;
        Z z11;
        p051dc.a aVar = this.$onClick;
        Function2 function4 = this.$label;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z12 = this.$enabled;
        Function2 function5 = this.$icon;
        androidx.compose.ui.graphics.W wC = this.$shape;
        C0537a0 c0537a0A = this.$colors;
        C0542b0 c0542b0B = this.$elevation;
        Z z13 = this.$border;
        androidx.compose.foundation.interaction.m mVar3 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i13 = this.$$default;
        float f10 = AbstractC0552d0.f10128a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1668751803);
        if ((i13 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.h(aVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i13 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function4) ? 32 : 16;
        }
        int i14 = i13 & 4;
        if (i14 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.f(pVar3) ? 256 : 128;
        }
        int i15 = i13 & 8;
        if (i15 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.g(z12) ? 2048 : 1024;
        }
        int i16 = i13 & 16;
        if (i16 != 0) {
            i10 |= 24576;
            i11 = i16;
        } else {
            i11 = i16;
            if ((iV & 24576) == 0) {
                i10 |= c0691n2.h(function5) ? 16384 : 8192;
            }
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i13 & 32) == 0 && c0691n2.f(wC)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & iV) == 0) {
            i10 |= ((i13 & 64) == 0 && c0691n2.f(c0537a0A)) ? 1048576 : 524288;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i13 & 128) == 0 && c0691n2.f(c0542b0B)) ? 8388608 : 4194304;
        }
        int i17 = i13 & 256;
        int i18 = 100663296;
        if (i17 != 0) {
            i10 |= i18;
        } else if ((iV & 100663296) == 0) {
            i18 = c0691n2.f(z13) ? 67108864 : 33554432;
            i10 |= i18;
        }
        int i19 = i13 & 512;
        int i20 = 805306368;
        if (i19 != 0) {
            i10 |= i20;
        } else if ((iV & 805306368) == 0) {
            i20 = c0691n2.f(mVar3) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i10 |= i20;
        }
        if ((i10 & 306783379) == 306783378 && c0691n2.z()) {
            c0691n2.N();
            i12 = iV;
            c0691n = c0691n2;
            pVar2 = pVar3;
            mVar2 = mVar3;
            z11 = z13;
            c0542b1 = c0542b0B;
            c0537a0 = c0537a0A;
            w = wC;
            function3 = function5;
            z10 = z12;
            function2 = function4;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                pVar = i14 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if (i15 != 0) {
                    z12 = true;
                }
                if (i11 != 0) {
                    function5 = null;
                }
                if ((i13 & 32) != 0) {
                    wC = AbstractC0545b3.c(c0691n2);
                    i10 &= -458753;
                }
                if ((i13 & 64) != 0) {
                    c0537a0A = AbstractC0545b3.a(c0691n2);
                    i10 &= -3670017;
                }
                if ((i13 & 128) != 0) {
                    c0542b0B = AbstractC0545b3.b(c0691n2);
                    i10 &= -29360129;
                }
                if (i17 != 0) {
                    z13 = null;
                }
                if (i19 != 0) {
                    c0691n2.U(-1455578225);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
                c0542b0 = c0542b0B;
                mVar = mVar3;
            } else {
                c0691n2.N();
                if ((i13 & 32) != 0) {
                    i10 &= -458753;
                }
                if ((i13 & 64) != 0) {
                    i10 &= -3670017;
                }
                if ((i13 & 128) != 0) {
                    i10 &= -29360129;
                }
                c0542b0 = c0542b0B;
                mVar = mVar3;
                pVar = pVar3;
            }
            Function2 function6 = function5;
            androidx.compose.ui.graphics.W w3 = wC;
            Z z14 = z13;
            c0691n2.r();
            androidx.compose.ui.text.B bA = Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.Z.f38707q);
            C0537a0 c0537a1 = c0537a0A;
            long jA = c0537a1.a(z12);
            float f11 = AbstractC0545b3.f10116a;
            int i21 = i10;
            androidx.compose.foundation.layout.W w10 = AbstractC0552d0.f10130d;
            c0691n2.U(-1455577719);
            InterfaceC0662b0 interfaceC0662b0A = z14 == null ? null : z14.a(z12, c0691n2);
            androidx.compose.ui.p pVar4 = pVar;
            c0691n2.q(false);
            C0491q c0491q = interfaceC0662b0A != null ? (C0491q) interfaceC0662b0A.getValue() : null;
            int i22 = i21 << 6;
            int i23 = ((i21 >> 6) & 14) | 12582912 | ((i21 << 3) & 112) | ((i21 >> 3) & 896) | (i22 & 7168) | (i22 & 3670016);
            int i24 = i21 << 9;
            int i25 = i23 | (i24 & 234881024) | (i24 & 1879048192);
            int i26 = ((i21 >> 21) & 14) | 3456 | ((i21 >> 15) & 57344);
            boolean z15 = z12;
            function2 = function4;
            i12 = iV;
            c0691n = c0691n2;
            pVar2 = pVar4;
            AbstractC0552d0.a(pVar2, aVar, z15, function2, bA, jA, function6, null, w3, c0537a1, c0542b0, c0491q, f11, w10, mVar, c0691n, i25, i26);
            z10 = z15;
            function3 = function6;
            w = w3;
            c0537a0 = c0537a1;
            c0542b1 = c0542b0;
            mVar2 = mVar;
            z11 = z14;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ChipKt$ElevatedSuggestionChip$4(aVar, function2, pVar2, z10, function3, w, c0537a0, c0542b1, z11, mVar2, i12, i13);
        }
    }
}
