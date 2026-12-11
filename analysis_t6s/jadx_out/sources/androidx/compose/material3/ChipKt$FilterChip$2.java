package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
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
final class ChipKt$FilterChip$2 extends Lambda implements Function2 {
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
    public ChipKt$FilterChip$2(boolean z10, p051dc.a aVar, Function2 function2, androidx.compose.ui.p pVar, boolean z11, Function2 function3, Function2 function4, androidx.compose.ui.graphics.W w, B2 b10, C2 c10, C0491q c0491q, androidx.compose.foundation.interaction.m mVar, int i3, int i10, int i11) {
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

    /* JADX WARN: Code duplicated, block: B:180:0x0305  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z10;
        int i18;
        Function2 function2;
        C0691n c0691n;
        boolean z11;
        int i19;
        Function2 function3;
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
        C0491q c0491qA = this.$border;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        int i20 = this.$$default;
        float f10 = AbstractC0552d0.f10128a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1711985619);
        int i21 = 2;
        if ((i20 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.g(z13) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i20 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(aVar) ? 32 : 16;
        }
        if ((i20 & 4) != 0) {
            i11 = i10 | 384;
        } else {
            int i22 = i10;
            if ((iV & 384) == 0) {
                i11 = i22 | (c0691n2.h(function5) ? 256 : 128);
            } else {
                i11 = i22;
            }
        }
        int i23 = i20 & 8;
        if (i23 != 0) {
            i12 = i11 | 3072;
        } else {
            int i24 = i11;
            if ((iV & 3072) == 0) {
                i12 = i24 | (c0691n2.f(pVar) ? 2048 : 1024);
            } else {
                i12 = i24;
            }
        }
        int i25 = i20 & 16;
        if (i25 != 0) {
            i13 = i12 | 24576;
        } else {
            int i26 = i12;
            if ((iV & 24576) == 0) {
                i13 = i26 | (c0691n2.g(z14) ? 16384 : 8192);
            } else {
                i13 = i26;
            }
        }
        int i27 = i20 & 32;
        int i28 = 196608;
        if (i27 != 0) {
            i13 |= i28;
        } else if ((iV & 196608) == 0) {
            i28 = c0691n2.h(function6) ? 131072 : DataUtil.SIZE_64K;
            i13 |= i28;
        }
        int i29 = i20 & 64;
        int i30 = 1572864;
        if (i29 != 0) {
            i13 |= i30;
        } else if ((iV & 1572864) == 0) {
            i30 = c0691n2.h(function7) ? 1048576 : 524288;
            i13 |= i30;
        }
        if ((iV & 12582912) == 0) {
            i13 |= ((i20 & 128) == 0 && c0691n2.f(wA)) ? 8388608 : 4194304;
        }
        if ((iV & 100663296) == 0) {
            i13 |= ((i20 & 256) == 0 && c0691n2.f(b11)) ? 67108864 : 33554432;
        }
        if ((iV & 805306368) == 0) {
            i13 |= ((i20 & 512) == 0 && c0691n2.f(c11)) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((iV2 & 6) == 0) {
            if ((i20 & 1024) == 0 && c0691n2.f(c0491qA)) {
                i21 = 4;
            }
            i14 = iV2 | i21;
        } else {
            i14 = iV2;
        }
        int i31 = i14;
        int i32 = i20 & 2048;
        if (i32 != 0) {
            i31 |= 48;
        } else if ((iV2 & 48) == 0) {
            i31 |= c0691n2.f(mVar2) ? 32 : 16;
        }
        if ((i13 & 306783379) == 306783378 && (i31 & 19) == 18 && c0691n2.z()) {
            c0691n2.N();
            i19 = i20;
            z11 = z13;
            mVar = mVar2;
            c0691n = c0691n2;
            c0491q = c0491qA;
            c10 = c11;
            b10 = b11;
            w = wA;
            function4 = function7;
            function2 = function6;
            z12 = z14;
            function3 = function5;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i23 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i25 != 0) {
                    z14 = true;
                }
                if (i27 != 0) {
                    function6 = null;
                }
                if (i29 != 0) {
                    function7 = null;
                }
                if ((i20 & 128) != 0) {
                    float f11 = AbstractC0578i1.f10270a;
                    c0691n2.U(-1598643637);
                    wA = J2.a(AbstractC2207w.f39064b, c0691n2);
                    c0691n2.q(false);
                    i15 = i13 & (-29360129);
                } else {
                    i15 = i13;
                }
                int i33 = i15;
                if ((i20 & 256) != 0) {
                    float f12 = AbstractC0578i1.f10270a;
                    c0691n2.U(-1743772077);
                    C0562f0 c0562f0 = (C0562f0) c0691n2.k(AbstractC0572h0.f10251a);
                    b11 = c0562f0.f10176W;
                    if (b11 == null) {
                        long j = C0737u.f11262e;
                        long jC = AbstractC0572h0.c(c0562f0, AbstractC2207w.f39082y);
                        ColorSchemeKeyTokens colorSchemeKeyTokens = AbstractC2207w.f39061A;
                        long jC2 = AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens);
                        long jC3 = AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens);
                        long jB = C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, AbstractC2207w.c));
                        ColorSchemeKeyTokens colorSchemeKeyTokens2 = AbstractC2207w.f39083z;
                        long jB2 = C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens2));
                        long jB3 = C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens2));
                        long jC4 = AbstractC0572h0.c(c0562f0, AbstractC2207w.f39075p);
                        long jB4 = C0737u.b(0.12f, AbstractC0572h0.c(c0562f0, AbstractC2207w.f39073n));
                        long jC5 = AbstractC0572h0.c(c0562f0, AbstractC2207w.x);
                        ColorSchemeKeyTokens colorSchemeKeyTokens3 = AbstractC2207w.f39062B;
                        B2 b12 = new B2(j, jC, jC2, jC3, j, jB, jB2, jB3, jC4, jB4, jC5, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens3), AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens3));
                        c0562f0.f10176W = b12;
                        b11 = b12;
                    }
                    c0691n2.q(false);
                    i16 = i33 & (-234881025);
                } else {
                    pVar = pVar;
                    aVar = aVar;
                    function5 = function5;
                    i16 = i33;
                }
                if ((i20 & 512) != 0) {
                    float f13 = AbstractC0578i1.f10270a;
                    c0691n2.U(-757972185);
                    float f14 = AbstractC2207w.f39072m;
                    C2 c12 = new C2(f14, AbstractC2207w.f39079t, AbstractC2207w.f39076q, AbstractC2207w.f39077r, AbstractC2207w.f39065d, f14);
                    c0691n2.q(false);
                    i16 &= -1879048193;
                    c11 = c12;
                }
                if ((i20 & 1024) != 0) {
                    float f15 = AbstractC0578i1.f10270a;
                    c0691n2.U(-1138342447);
                    long jD = AbstractC0572h0.d(AbstractC2207w.f39080u, c0691n2);
                    long j2 = C0737u.f11262e;
                    long jB5 = C0737u.b(0.12f, AbstractC0572h0.d(AbstractC2207w.f39074o, c0691n2));
                    float f16 = AbstractC2207w.f39081v;
                    float f17 = AbstractC2207w.f39078s;
                    if (z14) {
                        if (z13) {
                            jB5 = j2;
                        } else {
                            jB5 = jD;
                        }
                    } else if (z13) {
                        jB5 = j2;
                    }
                    if (z13) {
                        f16 = f17;
                    }
                    c0491qA = AbstractC0446i.a(f16, jB5);
                    c0691n2.q(false);
                    i31 &= -15;
                }
                if (i32 != 0) {
                    c0691n2.U(276179389);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
                i17 = i16;
                z10 = z14;
                i18 = i31;
                pVar = pVar;
            } else {
                c0691n2.N();
                i17 = (i20 & 128) != 0 ? i13 & (-29360129) : i13;
                if ((i20 & 256) != 0) {
                    i17 &= -234881025;
                }
                if ((i20 & 512) != 0) {
                    i17 &= -1879048193;
                }
                if ((i20 & 1024) != 0) {
                    i31 &= -15;
                }
                aVar = aVar;
                function5 = function5;
                z10 = z14;
                i18 = i31;
            }
            C0491q c0491q2 = c0491qA;
            androidx.compose.foundation.interaction.m mVar3 = mVar2;
            B2 b13 = b11;
            C2 c13 = c11;
            Function2 function8 = function7;
            androidx.compose.ui.graphics.W w3 = wA;
            function2 = function6;
            c0691n2.r();
            int i34 = i18;
            c0691n = c0691n2;
            int i35 = (i17 & 14) | 12582912 | ((i17 >> 6) & 112);
            int i36 = i17;
            int i37 = i36 << 3;
            int i38 = i36 << 6;
            int i39 = ((i36 >> 3) & 7168) | i35 | (i37 & 896) | (i38 & 57344) | (i37 & 3670016) | (i38 & 234881024) | (i38 & 1879048192);
            int i40 = i36 >> 24;
            int i41 = (i40 & 14) | 27648 | (i40 & 112) | ((i34 << 6) & 896) | ((i34 << 12) & 458752);
            z11 = z13;
            i19 = i20;
            aVar = aVar;
            function3 = function5;
            AbstractC0552d0.b(z11, pVar, aVar, z10, function3, Q3.a((O3) c0691n2.k(Q3.f9996a), AbstractC2207w.w), function2, null, function8, w3, b13, c13, c0491q2, AbstractC0578i1.f10270a, AbstractC0552d0.c, mVar3, c0691n, i39, i41);
            z12 = z10;
            function4 = function8;
            w = w3;
            b10 = b13;
            c10 = c13;
            c0491q = c0491q2;
            mVar = mVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ChipKt$FilterChip$2(z11, aVar, function3, pVar, z12, function2, function4, w, b10, c10, c0491q, mVar, iV, iV2, i19);
        }
    }
}
