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
import p285y.AbstractC2186a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ChipKt$AssistChip$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0491q $border;
    final /* synthetic */ C0537a0 $colors;
    final /* synthetic */ C0542b0 $elevation;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ Function2 $label;
    final /* synthetic */ Function2 $leadingIcon;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ Function2 $trailingIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChipKt$AssistChip$2(p051dc.a aVar, Function2 function2, androidx.compose.ui.p pVar, boolean z10, Function2 function3, Function2 function4, androidx.compose.ui.graphics.W w, C0537a0 c0537a0, C0542b0 c0542b0, C0491q c0491q, androidx.compose.foundation.interaction.m mVar, int i3, int i10, int i11) {
        super(2);
        this.$onClick = aVar;
        this.$label = function2;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$leadingIcon = function3;
        this.$trailingIcon = function4;
        this.$shape = w;
        this.$colors = c0537a0;
        this.$elevation = c0542b0;
        this.$border = c0491q;
        this.$interactionSource = mVar;
        this.$$changed = i3;
        this.$$changed1 = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        Function2 function2;
        C0542b0 c0542b0;
        Function2 function3;
        androidx.compose.foundation.interaction.m mVar;
        C0537a0 c0537a0;
        androidx.compose.ui.p pVar;
        int i14;
        C0691n c0691n;
        Function2 function4;
        int i15;
        androidx.compose.ui.p pVar2;
        boolean z10;
        Function2 function5;
        Function2 function6;
        androidx.compose.ui.graphics.W w;
        C0537a0 c0537a1;
        C0542b0 c0542b1;
        C0491q c0491q;
        androidx.compose.foundation.interaction.m mVar2;
        p051dc.a aVar = this.$onClick;
        Function2 function7 = this.$label;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z11 = this.$enabled;
        Function2 function8 = this.$leadingIcon;
        Function2 function9 = this.$trailingIcon;
        androidx.compose.ui.graphics.W wE = this.$shape;
        C0537a0 c0537a0A = this.$colors;
        C0542b0 c0542b0B = this.$elevation;
        C0491q c0491qA = this.$border;
        androidx.compose.foundation.interaction.m mVar3 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        int i16 = this.$$default;
        float f10 = AbstractC0552d0.f10128a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(313450168);
        if ((i16 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.h(aVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i16 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function7) ? 32 : 16;
        }
        int i17 = i16 & 4;
        if (i17 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.f(pVar3) ? 256 : 128;
        }
        int i18 = i16 & 8;
        if (i18 != 0) {
            i10 |= 3072;
            i11 = i18;
        } else {
            i11 = i18;
            if ((iV & 3072) == 0) {
                i10 |= c0691n2.g(z11) ? 2048 : 1024;
            }
        }
        int i19 = i16 & 16;
        if (i19 != 0) {
            i10 |= 24576;
            i12 = i19;
        } else {
            i12 = i19;
            if ((iV & 24576) == 0) {
                i10 |= c0691n2.h(function8) ? 16384 : 8192;
            }
        }
        int i20 = i16 & 32;
        int i21 = 196608;
        if (i20 != 0) {
            i10 |= i21;
        } else if ((iV & 196608) == 0) {
            i21 = c0691n2.h(function9) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i21;
        }
        if ((iV & 1572864) == 0) {
            i10 |= ((i16 & 64) == 0 && c0691n2.f(wE)) ? 1048576 : 524288;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i16 & 128) == 0 && c0691n2.f(c0537a0A)) ? 8388608 : 4194304;
        }
        if ((100663296 & iV) == 0) {
            i10 |= ((i16 & 256) == 0 && c0691n2.f(c0542b0B)) ? 67108864 : 33554432;
        }
        if ((805306368 & iV) == 0) {
            i10 |= ((i16 & 512) == 0 && c0691n2.f(c0491qA)) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        int i22 = i16 & 1024;
        if (i22 != 0) {
            i13 = iV2 | 6;
        } else if ((iV2 & 6) == 0) {
            i13 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
        } else {
            i13 = iV2;
        }
        if ((i10 & 306783379) == 306783378 && (i13 & 3) == 2 && c0691n2.z()) {
            c0691n2.N();
            i15 = i16;
            c0691n = c0691n2;
            pVar2 = pVar3;
            mVar2 = mVar3;
            c0491q = c0491qA;
            c0542b1 = c0542b0B;
            c0537a1 = c0537a0A;
            w = wE;
            function6 = function9;
            function5 = function8;
            z10 = z11;
            function4 = function7;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                androidx.compose.ui.p pVar4 = i17 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if (i11 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    function8 = null;
                }
                if (i20 != 0) {
                    function9 = null;
                }
                if ((i16 & 64) != 0) {
                    wE = AbstractC0630t.e(c0691n2);
                    i10 &= -3670017;
                }
                if ((i16 & 128) != 0) {
                    c0537a0A = AbstractC0630t.a(c0691n2);
                    i10 &= -29360129;
                }
                if ((i16 & 256) != 0) {
                    c0542b0B = AbstractC0630t.b(c0691n2);
                    i10 &= -234881025;
                }
                androidx.compose.ui.p pVar5 = pVar4;
                if ((i16 & 512) != 0) {
                    float f11 = AbstractC0630t.f10493a;
                    c0691n2.U(-1458649561);
                    long jD = AbstractC0572h0.d(AbstractC2186a.f38720n, c0691n2);
                    long jB = C0737u.b(0.12f, AbstractC0572h0.d(AbstractC2186a.f38719m, c0691n2));
                    float f12 = AbstractC2186a.f38721o;
                    if (z11) {
                        jB = jD;
                    }
                    c0491qA = AbstractC0446i.a(f12, jB);
                    c0691n2.q(false);
                    i10 &= -1879048193;
                }
                if (i22 != 0) {
                    c0691n2.U(839902005);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
                C0537a0 c0537a2 = c0537a0A;
                function2 = function8;
                c0542b0 = c0542b0B;
                function3 = function9;
                mVar = mVar3;
                c0537a0 = c0537a2;
                pVar = pVar5;
                i14 = i10;
            } else {
                c0691n2.N();
                if ((i16 & 64) != 0) {
                    i10 &= -3670017;
                }
                if ((i16 & 128) != 0) {
                    i10 &= -29360129;
                }
                if ((i16 & 256) != 0) {
                    i10 &= -234881025;
                }
                if ((i16 & 512) != 0) {
                    i10 &= -1879048193;
                }
                function2 = function8;
                c0542b0 = c0542b0B;
                function3 = function9;
                mVar = mVar3;
                c0537a0 = c0537a0A;
                i14 = i10;
                pVar = pVar3;
            }
            C0491q c0491q2 = c0491qA;
            androidx.compose.ui.graphics.W w3 = wE;
            c0691n2.r();
            int i23 = i14;
            c0691n = c0691n2;
            int i24 = i23 << 6;
            androidx.compose.ui.p pVar6 = pVar;
            int i25 = (i24 & 1879048192) | ((i23 >> 6) & 14) | ((i23 << 3) & 112) | ((i23 >> 3) & 896) | (i24 & 7168) | (i24 & 3670016) | (i24 & 29360128) | (i24 & 234881024);
            int i26 = i23 >> 24;
            int i27 = (i26 & 14) | 3456 | (i26 & 112) | ((i13 << 12) & 57344);
            boolean z12 = z11;
            function4 = function7;
            i15 = i16;
            pVar2 = pVar6;
            AbstractC0552d0.a(pVar2, aVar, z12, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), AbstractC2186a.f38723q), c0537a0.a(z11), function2, function3, w3, c0537a0, c0542b0, c0491q2, AbstractC0630t.f10493a, AbstractC0552d0.f10129b, mVar, c0691n, i25, i27);
            z10 = z12;
            function5 = function2;
            function6 = function3;
            w = w3;
            c0537a1 = c0537a0;
            c0542b1 = c0542b0;
            c0491q = c0491q2;
            mVar2 = mVar;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ChipKt$AssistChip$2(aVar, function4, pVar2, z10, function5, function6, w, c0537a1, c0542b1, c0491q, mVar2, iV, iV2, i15);
        }
    }
}
