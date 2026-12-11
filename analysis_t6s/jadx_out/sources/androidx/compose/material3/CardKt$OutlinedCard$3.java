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

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class CardKt$OutlinedCard$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0491q $border;
    final /* synthetic */ P $colors;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ Q $elevation;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardKt$OutlinedCard$3(p051dc.a aVar, androidx.compose.ui.p pVar, boolean z10, androidx.compose.ui.graphics.W w, P p3, Q q3, C0491q c0491q, androidx.compose.foundation.interaction.m mVar, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$onClick = aVar;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$shape = w;
        this.$colors = p3;
        this.$elevation = q3;
        this.$border = c0491q;
        this.$interactionSource = mVar;
        this.$content = oVar;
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
        p051dc.a aVar;
        p051dc.a aVar2 = this.$onClick;
        androidx.compose.ui.p pVar = this.$modifier;
        boolean z10 = this.$enabled;
        androidx.compose.ui.graphics.W wA = this.$shape;
        P p3 = this.$colors;
        Q qN = this.$elevation;
        C0491q c0491qM = this.$border;
        androidx.compose.foundation.interaction.m mVar = this.$interactionSource;
        p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-727137250);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(aVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i12 = i11 & 2;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.g(z10) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i11 & 8) == 0 && c0691n.f(wA)) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n.f(p3)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i11 & 32) == 0 && c0691n.f(qN)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & iV) == 0) {
            i10 |= ((i11 & 64) == 0 && c0691n.f(c0491qM)) ? 1048576 : 524288;
        }
        int i14 = i11 & 128;
        int i15 = 12582912;
        if (i14 != 0) {
            i10 |= i15;
        } else if ((iV & 12582912) == 0) {
            i15 = c0691n.f(mVar) ? 8388608 : 4194304;
            i10 |= i15;
        }
        if ((i11 & 256) != 0) {
            i10 |= 100663296;
        } else if ((iV & 100663296) == 0) {
            i10 |= c0691n.h(oVar) ? 67108864 : 33554432;
        }
        if ((38347923 & i10) == 38347922 && c0691n.z()) {
            c0691n.N();
            aVar = aVar2;
        } else {
            c0691n.P();
            int i16 = -3670017;
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i13 != 0) {
                    z10 = true;
                }
                if ((i11 & 8) != 0) {
                    c0691n.U(1095404023);
                    wA = J2.a(p285y.H.c, c0691n);
                    c0691n.q(false);
                    i10 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    c0691n.U(-1204388929);
                    C0562f0 c0562f0 = (C0562f0) c0691n.k(AbstractC0572h0.f10251a);
                    p3 = c0562f0.f10172R;
                    if (p3 == null) {
                        ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.H.f38560a;
                        P p10 = new P(AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens), AbstractC0572h0.a(c0562f0, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens)), AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens), C0737u.b(0.38f, AbstractC0572h0.a(c0562f0, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens))));
                        c0562f0.f10172R = p10;
                        p3 = p10;
                    }
                    c0691n.q(false);
                    i10 &= -57345;
                } else {
                    i16 = -3670017;
                    pVar = pVar;
                }
                if ((i11 & 32) != 0) {
                    qN = AbstractC0581j.N(c0691n);
                    i10 &= -458753;
                }
                if ((i11 & 64) != 0) {
                    c0491qM = AbstractC0581j.M(0, c0691n, z10);
                    i10 &= i16;
                }
                if (i14 != 0) {
                    c0691n.U(1028043736);
                    Object objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                }
                pVar = pVar;
            } else {
                c0691n.N();
                if ((i11 & 8) != 0) {
                    i10 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    i10 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    i10 &= -458753;
                }
                if ((i11 & 64) != 0) {
                    i10 &= -3670017;
                }
            }
            c0691n.r();
            aVar = aVar2;
            AbstractC0581j.e(aVar, pVar, z10, wA, p3, qN, c0491qM, mVar, oVar, c0691n, i10 & 268435454, 0);
        }
        androidx.compose.foundation.interaction.m mVar2 = mVar;
        C0491q c0491q = c0491qM;
        Q q3 = qN;
        P p11 = p3;
        androidx.compose.ui.graphics.W w = wA;
        boolean z11 = z10;
        androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new CardKt$OutlinedCard$3(aVar, pVar2, z11, w, p11, q3, c0491q, mVar2, oVar, iV, i11);
        }
    }
}
