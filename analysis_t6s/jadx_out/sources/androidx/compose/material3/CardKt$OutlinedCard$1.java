package androidx.compose.material3;

import androidx.compose.foundation.C0491q;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.C0663c;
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
final class CardKt$OutlinedCard$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0491q $border;
    final /* synthetic */ P $colors;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ Q $elevation;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardKt$OutlinedCard$1(androidx.compose.ui.p pVar, androidx.compose.ui.graphics.W w, P p3, Q q3, C0491q c0491q, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$shape = w;
        this.$colors = p3;
        this.$elevation = q3;
        this.$border = c0491q;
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
        int i11;
        Q q3;
        P p3;
        androidx.compose.ui.graphics.W w;
        androidx.compose.ui.p pVar;
        androidx.compose.ui.p pVar2 = this.$modifier;
        androidx.compose.ui.graphics.W wA = this.$shape;
        P p10 = this.$colors;
        Q qN = this.$elevation;
        C0491q c0491qM = this.$border;
        p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(740336179);
        int i13 = i12 & 1;
        if (i13 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(pVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((iV & 48) == 0) {
            i10 |= ((i12 & 2) == 0 && c0691n.f(wA)) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i12 & 4) == 0 && c0691n.f(p10)) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i12 & 8) == 0 && c0691n.f(qN)) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i12 & 16) == 0 && c0691n.f(c0491qM)) ? 16384 : 8192;
        }
        if ((i12 & 32) != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n.h(oVar) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n.z()) {
            c0691n.N();
            pVar = pVar2;
            w = wA;
            p3 = p10;
            q3 = qN;
            i11 = i12;
        } else {
            c0691n.P();
            int i14 = -57345;
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i13 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i12 & 2) != 0) {
                    c0691n.U(1095404023);
                    wA = J2.a(p285y.H.c, c0691n);
                    c0691n.q(false);
                    i10 &= -113;
                }
                if ((i12 & 4) != 0) {
                    c0691n.U(-1204388929);
                    C0562f0 c0562f0 = (C0562f0) c0691n.k(AbstractC0572h0.f10251a);
                    P p11 = c0562f0.f10172R;
                    if (p11 == null) {
                        ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.H.f38560a;
                        p11 = new P(AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens), AbstractC0572h0.a(c0562f0, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens)), AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens), C0737u.b(0.38f, AbstractC0572h0.a(c0562f0, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens))));
                        c0562f0.f10172R = p11;
                    }
                    p10 = p11;
                    c0691n.q(false);
                    i10 &= -897;
                } else {
                    i14 = -57345;
                }
                if ((i12 & 8) != 0) {
                    qN = AbstractC0581j.N(c0691n);
                    i10 &= -7169;
                }
                if ((i12 & 16) != 0) {
                    c0491qM = AbstractC0581j.M(1, c0691n, false);
                    i10 &= i14;
                }
            } else {
                c0691n.N();
                if ((i12 & 2) != 0) {
                    i10 &= -113;
                }
                if ((i12 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i12 & 8) != 0) {
                    i10 &= -7169;
                }
                if ((i12 & 16) != 0) {
                    i10 &= -57345;
                }
            }
            androidx.compose.ui.graphics.W w3 = wA;
            P p12 = p10;
            C0491q c0491q = c0491qM;
            int i15 = i10;
            Q q6 = qN;
            c0691n.r();
            androidx.compose.ui.p pVar3 = pVar2;
            i11 = i12;
            AbstractC0581j.d(pVar3, w3, p12, q6, c0491q, oVar, c0691n, i15 & 524286, 0);
            c0491qM = c0491q;
            q3 = q6;
            p3 = p12;
            w = w3;
            pVar = pVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new CardKt$OutlinedCard$1(pVar, w, p3, q3, c0491qM, oVar, iV, i11);
        }
    }
}
