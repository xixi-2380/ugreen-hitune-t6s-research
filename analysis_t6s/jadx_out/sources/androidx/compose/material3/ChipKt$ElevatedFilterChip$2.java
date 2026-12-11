package androidx.compose.material3;

import androidx.compose.foundation.C0491q;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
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
import p285y.AbstractC2207w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ChipKt$ElevatedFilterChip$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0491q $border;
    final /* synthetic */ B2 $colors;
    final /* synthetic */ C2 $elevation;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ Function2 $label;
    final /* synthetic */ Function2 $leadingIcon;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ boolean $selected;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ Function2 $trailingIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChipKt$ElevatedFilterChip$2(boolean z10, p051dc.a aVar, Function2 function2, androidx.compose.ui.p pVar, boolean z11, Function2 function3, Function2 function4, androidx.compose.ui.graphics.W w, B2 b10, C2 c10, C0491q c0491q, androidx.compose.foundation.interaction.m mVar, int i3, int i10, int i11) {
        super(2);
        this.$selected = z10;
        this.$onClick = aVar;
        this.$label = function2;
        this.$modifier = pVar;
        this.$enabled = z11;
        this.$leadingIcon = function3;
        this.$trailingIcon = function4;
        this.$shape = w;
        this.$colors = b10;
        this.$elevation = c10;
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
        int i14;
        int i15;
        int i16;
        Function2 function2;
        boolean z10;
        Function2 function3;
        C0691n c0691n;
        int i17;
        boolean z11;
        int i18;
        boolean z12;
        Function2 function4;
        androidx.compose.ui.graphics.W w;
        B2 b10;
        C2 c10;
        C0491q c0491q;
        androidx.compose.foundation.interaction.m mVar;
        boolean z13 = this.$selected;
        p051dc.a aVar = this.$onClick;
        Function2 function5 = this.$label;
        androidx.compose.ui.p pVar = this.$modifier;
        boolean z14 = this.$enabled;
        Function2 function6 = this.$leadingIcon;
        Function2 function7 = this.$trailingIcon;
        androidx.compose.ui.graphics.W wA = this.$shape;
        B2 b11 = this.$colors;
        C2 c11 = this.$elevation;
        C0491q c0491q2 = this.$border;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        int i19 = this.$$default;
        float f10 = AbstractC0552d0.f10128a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-106647389);
        if ((i19 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.g(z13) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i19 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(aVar) ? 32 : 16;
        }
        if ((i19 & 4) != 0) {
            i11 = i10 | 384;
        } else {
            int i20 = i10;
            if ((iV & 384) == 0) {
                i11 = i20 | (c0691n2.h(function5) ? 256 : 128);
            } else {
                i11 = i20;
            }
        }
        int i21 = i19 & 8;
        if (i21 != 0) {
            i12 = i11 | 3072;
        } else {
            int i22 = i11;
            if ((iV & 3072) == 0) {
                i12 = i22 | (c0691n2.f(pVar) ? 2048 : 1024);
            } else {
                i12 = i22;
            }
        }
        int i23 = i19 & 16;
        if (i23 != 0) {
            i13 = i12 | 24576;
        } else {
            int i24 = i12;
            if ((iV & 24576) == 0) {
                i13 = i24 | (c0691n2.g(z14) ? 16384 : 8192);
            } else {
                i13 = i24;
            }
        }
        int i25 = i19 & 32;
        int i26 = 196608;
        if (i25 != 0) {
            i13 |= i26;
        } else if ((iV & 196608) == 0) {
            i26 = c0691n2.h(function6) ? 131072 : DataUtil.SIZE_64K;
            i13 |= i26;
        }
        int i27 = i19 & 64;
        int i28 = 1572864;
        if (i27 != 0) {
            i13 |= i28;
        } else if ((iV & 1572864) == 0) {
            i28 = c0691n2.h(function7) ? 1048576 : 524288;
            i13 |= i28;
        }
        if ((iV & 12582912) == 0) {
            i13 |= ((i19 & 128) == 0 && c0691n2.f(wA)) ? 8388608 : 4194304;
        }
        if ((iV & 100663296) == 0) {
            i13 |= ((i19 & 256) == 0 && c0691n2.f(b11)) ? 67108864 : 33554432;
        }
        if ((iV & 805306368) == 0) {
            i13 |= ((i19 & 512) == 0 && c0691n2.f(c11)) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        int i29 = i13;
        int i30 = i19 & 1024;
        if (i30 != 0) {
            i14 = iV2 | 6;
        } else if ((iV2 & 6) == 0) {
            i14 = iV2 | (c0691n2.f(c0491q2) ? 4 : 2);
        } else {
            i14 = iV2;
        }
        int i31 = i19 & 2048;
        if (i31 != 0) {
            i14 |= 48;
        } else if ((iV2 & 48) == 0) {
            i14 |= c0691n2.f(mVar2) ? 32 : 16;
        }
        if ((i29 & 306783379) == 306783378 && (i14 & 19) == 18 && c0691n2.z()) {
            c0691n2.N();
            i18 = iV;
            c0691n = c0691n2;
            i17 = i19;
            z11 = z13;
            mVar = mVar2;
            c0491q = c0491q2;
            c10 = c11;
            b10 = b11;
            w = wA;
            function4 = function7;
            function3 = function6;
            z12 = z14;
            function2 = function5;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i21 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i23 != 0) {
                    z14 = true;
                }
                if (i25 != 0) {
                    function6 = null;
                }
                if (i27 != 0) {
                    function7 = null;
                }
                if ((i19 & 128) != 0) {
                    float f11 = AbstractC0578i1.f10270a;
                    c0691n2.U(-1598643637);
                    wA = J2.a(AbstractC2207w.f39064b, c0691n2);
                    c0691n2.q(false);
                    i15 = i29 & (-29360129);
                } else {
                    i15 = i29;
                }
                if ((i19 & 256) != 0) {
                    float f12 = AbstractC0578i1.f10270a;
                    c0691n2.U(1082953289);
                    C0562f0 c0562f0 = (C0562f0) c0691n2.k(AbstractC0572h0.f10251a);
                    b11 = c0562f0.f10177X;
                    if (b11 == null) {
                        long jC = AbstractC0572h0.c(c0562f0, AbstractC2207w.f39071l);
                        long jC2 = AbstractC0572h0.c(c0562f0, AbstractC2207w.f39082y);
                        ColorSchemeKeyTokens colorSchemeKeyTokens = AbstractC2207w.f39061A;
                        long jC3 = AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens);
                        long jC4 = AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens);
                        ColorSchemeKeyTokens colorSchemeKeyTokens2 = AbstractC2207w.f39067f;
                        long jB = C0737u.b(0.12f, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens2));
                        long jB2 = C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, AbstractC2207w.c));
                        ColorSchemeKeyTokens colorSchemeKeyTokens3 = AbstractC2207w.f39083z;
                        long jB3 = C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens3));
                        long jB4 = C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens3));
                        long jC5 = AbstractC0572h0.c(c0562f0, AbstractC2207w.k);
                        long jB5 = C0737u.b(0.12f, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens2));
                        long jC6 = AbstractC0572h0.c(c0562f0, AbstractC2207w.x);
                        ColorSchemeKeyTokens colorSchemeKeyTokens4 = AbstractC2207w.f39062B;
                        B2 b12 = new B2(jC, jC2, jC3, jC4, jB, jB2, jB3, jB4, jC5, jB5, jC6, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens4), AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens4));
                        c0562f0.f10177X = b12;
                        b11 = b12;
                    }
                    c0691n2.q(false);
                    i15 &= -234881025;
                } else {
                    pVar = pVar;
                    aVar = aVar;
                    function5 = function5;
                    z14 = z14;
                }
                if ((i19 & 512) != 0) {
                    float f13 = AbstractC0578i1.f10270a;
                    c0691n2.U(684803697);
                    C2 c12 = new C2(AbstractC2207w.f39066e, AbstractC2207w.j, AbstractC2207w.f39069h, AbstractC2207w.f39070i, AbstractC2207w.f39065d, AbstractC2207w.f39068g);
                    c0691n2.q(false);
                    i16 = i15 & (-1879048193);
                    c11 = c12;
                } else {
                    i16 = i15;
                }
                if (i30 != 0) {
                    c0491q2 = null;
                }
                if (i31 != 0) {
                    c0691n2.U(-790761894);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
                function2 = function5;
                pVar = pVar;
                z10 = z14;
            } else {
                c0691n2.N();
                i16 = (i19 & 128) != 0 ? i29 & (-29360129) : i29;
                if ((i19 & 256) != 0) {
                    i16 &= -234881025;
                }
                if ((i19 & 512) != 0) {
                    i16 &= -1879048193;
                }
                function2 = function5;
                z10 = z14;
                aVar = aVar;
            }
            C0491q c0491q3 = c0491q2;
            androidx.compose.foundation.interaction.m mVar3 = mVar2;
            B2 b13 = b11;
            C2 c13 = c11;
            Function2 function8 = function7;
            androidx.compose.ui.graphics.W w3 = wA;
            function3 = function6;
            c0691n2.r();
            c0691n = c0691n2;
            int i32 = (i16 & 14) | 12582912 | ((i16 >> 6) & 112);
            int i33 = i16;
            int i34 = i33 << 3;
            int i35 = i33 << 6;
            int i36 = ((i33 >> 3) & 7168) | i32 | (i34 & 896) | (i35 & 57344) | (i34 & 3670016) | (i35 & 234881024) | (i35 & 1879048192);
            int i37 = i33 >> 24;
            int i38 = (i37 & 112) | (i37 & 14) | 27648 | ((i14 << 6) & 896) | ((i14 << 12) & 458752);
            i17 = i19;
            z11 = z13;
            aVar = aVar;
            i18 = iV;
            AbstractC0552d0.b(z11, pVar, aVar, z10, function2, Q3.a((O3) c0691n2.k(Q3.f9996a), AbstractC2207w.w), function3, null, function8, w3, b13, c13, c0491q3, AbstractC0578i1.f10270a, AbstractC0552d0.c, mVar3, c0691n, i36, i38);
            z12 = z10;
            function4 = function8;
            w = w3;
            b10 = b13;
            c10 = c13;
            c0491q = c0491q3;
            mVar = mVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ChipKt$ElevatedFilterChip$2(z11, aVar, function2, pVar, z12, function3, function4, w, b10, c10, c0491q, mVar, i18, iV2, i17);
        }
    }
}
