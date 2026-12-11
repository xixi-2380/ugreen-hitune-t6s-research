package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.C0491q;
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
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ChipKt$SuggestionChip$2 extends Lambda implements Function2 {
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
    public ChipKt$SuggestionChip$2(p051dc.a aVar, Function2 function2, androidx.compose.ui.p pVar, boolean z10, Function2 function3, androidx.compose.ui.graphics.W w, C0537a0 c0537a0, C0542b0 c0542b0, C0491q c0491q, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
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
        androidx.compose.foundation.interaction.m mVar;
        androidx.compose.ui.graphics.W w;
        C0542b0 c0542b0;
        Function2 function2;
        C0691n c0691n;
        Function2 function3;
        int i12;
        androidx.compose.ui.p pVar2;
        int i13;
        boolean z10;
        Function2 function4;
        androidx.compose.ui.graphics.W w3;
        C0537a0 c0537a0;
        C0542b0 c0542b1;
        C0491q c0491q;
        androidx.compose.foundation.interaction.m mVar2;
        p051dc.a aVar = this.$onClick;
        Function2 function5 = this.$label;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z11 = this.$enabled;
        Function2 function6 = this.$icon;
        androidx.compose.ui.graphics.W wC = this.$shape;
        C0537a0 c0537a0D = this.$colors;
        C0542b0 c0542b0E = this.$elevation;
        C0491q c0491qA = this.$border;
        androidx.compose.foundation.interaction.m mVar3 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i14 = this.$$default;
        float f10 = AbstractC0552d0.f10128a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1700130831);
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
            i10 |= c0691n2.h(function5) ? 32 : 16;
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
                i10 |= c0691n2.h(function6) ? 16384 : 8192;
            }
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i14 & 32) == 0 && c0691n2.f(wC)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & iV) == 0) {
            i10 |= ((i14 & 64) == 0 && c0691n2.f(c0537a0D)) ? 1048576 : 524288;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i14 & 128) == 0 && c0691n2.f(c0542b0E)) ? 8388608 : 4194304;
        }
        if ((100663296 & iV) == 0) {
            i10 |= ((i14 & 256) == 0 && c0691n2.f(c0491qA)) ? 67108864 : 33554432;
        }
        int i18 = i14 & 512;
        int i19 = 805306368;
        if (i18 != 0) {
            i10 |= i19;
        } else if ((iV & 805306368) == 0) {
            i19 = c0691n2.f(mVar3) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i10 |= i19;
        }
        if ((i10 & 306783379) == 306783378 && c0691n2.z()) {
            c0691n2.N();
            i13 = iV;
            i12 = i14;
            c0691n = c0691n2;
            pVar2 = pVar3;
            mVar2 = mVar3;
            c0491q = c0491qA;
            c0542b1 = c0542b0E;
            c0537a0 = c0537a0D;
            w3 = wC;
            function4 = function6;
            z10 = z11;
            function3 = function5;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                androidx.compose.ui.p pVar4 = i15 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if (i16 != 0) {
                    z11 = true;
                }
                if (i11 != 0) {
                    function6 = null;
                }
                if ((i14 & 32) != 0) {
                    wC = AbstractC0545b3.c(c0691n2);
                    i10 &= -458753;
                }
                if ((i14 & 64) != 0) {
                    c0537a0D = AbstractC0545b3.d(c0691n2);
                    i10 &= -3670017;
                }
                if ((i14 & 128) != 0) {
                    c0542b0E = AbstractC0545b3.e(c0691n2);
                    i10 &= -29360129;
                }
                if ((i14 & 256) != 0) {
                    float f11 = AbstractC0545b3.f10116a;
                    c0691n2.U(-637354809);
                    long jD = AbstractC0572h0.d(p285y.Z.f38704n, c0691n2);
                    long jB = C0737u.b(0.12f, AbstractC0572h0.d(p285y.Z.f38703m, c0691n2));
                    float f12 = p285y.Z.f38705o;
                    if (z11) {
                        jB = jD;
                    }
                    c0491qA = AbstractC0446i.a(f12, jB);
                    c0691n2.q(false);
                    i10 &= -234881025;
                }
                if (i18 != 0) {
                    c0691n2.U(2118462942);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
                pVar = pVar4;
                mVar = mVar3;
                aVar = aVar;
                w = wC;
                c0542b0 = c0542b0E;
                function2 = function6;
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
                if ((i14 & 256) != 0) {
                    i10 &= -234881025;
                }
                c0542b0 = c0542b0E;
                mVar = mVar3;
                pVar = pVar3;
                function2 = function6;
                w = wC;
            }
            c0691n2.r();
            C0537a0 c0537a1 = c0537a0D;
            c0691n = c0691n2;
            int i20 = i10;
            int i21 = i20 << 6;
            androidx.compose.ui.p pVar5 = pVar;
            int i22 = i20 << 9;
            int i23 = (i21 & 3670016) | ((i20 >> 6) & 14) | 12582912 | ((i20 << 3) & 112) | ((i20 >> 3) & 896) | (i21 & 7168) | (i22 & 234881024) | (i22 & 1879048192);
            int i24 = i20 >> 21;
            int i25 = (i24 & 14) | 3456 | (i24 & 112) | ((i20 >> 15) & 57344);
            C0491q c0491q2 = c0491qA;
            boolean z12 = z11;
            function3 = function5;
            i12 = i14;
            pVar2 = pVar5;
            i13 = iV;
            AbstractC0552d0.a(pVar2, aVar, z12, function3, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.Z.f38707q), c0537a1.a(z11), function2, null, w, c0537a1, c0542b0, c0491q2, AbstractC0545b3.f10116a, AbstractC0552d0.f10130d, mVar, c0691n, i23, i25);
            z10 = z12;
            function4 = function2;
            w3 = w;
            c0537a0 = c0537a1;
            c0542b1 = c0542b0;
            c0491q = c0491q2;
            mVar2 = mVar;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ChipKt$SuggestionChip$2(aVar, function3, pVar2, z10, function4, w3, c0537a0, c0542b1, c0491q, mVar2, i13, i12);
        }
    }
}
