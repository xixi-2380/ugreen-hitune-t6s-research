package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p285y.AbstractC2196k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class CardKt$ElevatedCard$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ P $colors;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ Q $elevation;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardKt$ElevatedCard$1(androidx.compose.ui.p pVar, androidx.compose.ui.graphics.W w, P p3, Q q3, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$shape = w;
        this.$colors = p3;
        this.$elevation = q3;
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
        Q q3;
        P p3;
        androidx.compose.ui.graphics.W w;
        androidx.compose.ui.p pVar;
        androidx.compose.ui.p pVar2 = this.$modifier;
        androidx.compose.ui.graphics.W wA = this.$shape;
        P pG = this.$colors;
        Q qH = this.$elevation;
        p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(895940201);
        int i12 = i11 & 1;
        if (i12 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(pVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((iV & 48) == 0) {
            i10 |= ((i11 & 2) == 0 && c0691n.f(wA)) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i11 & 4) == 0 && c0691n.f(pG)) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i11 & 8) == 0 && c0691n.f(qH)) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n.h(oVar) ? 16384 : 8192;
        }
        if ((i10 & 9363) == 9362 && c0691n.z()) {
            c0691n.N();
            pVar = pVar2;
            w = wA;
            p3 = pG;
            q3 = qH;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 2) != 0) {
                    c0691n.U(-133496185);
                    wA = J2.a(AbstractC2196k.c, c0691n);
                    c0691n.q(false);
                    i10 &= -113;
                }
                if ((i11 & 4) != 0) {
                    pG = AbstractC0581j.G(c0691n);
                    i10 &= -897;
                }
                if ((i11 & 8) != 0) {
                    qH = AbstractC0581j.H(c0691n);
                    i10 &= -7169;
                }
            } else {
                c0691n.N();
                if ((i11 & 2) != 0) {
                    i10 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i11 & 8) != 0) {
                    i10 &= -7169;
                }
            }
            androidx.compose.ui.p pVar3 = pVar2;
            P p10 = pG;
            Q q6 = qH;
            int i13 = i10;
            androidx.compose.ui.graphics.W w3 = wA;
            c0691n.r();
            AbstractC0581j.d(pVar3, w3, p10, q6, null, oVar, c0691n, (i13 & 14) | 24576 | (i13 & 112) | (i13 & 896) | (i13 & 7168) | ((i13 << 3) & 458752), 0);
            q3 = q6;
            p3 = p10;
            w = w3;
            pVar = pVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new CardKt$ElevatedCard$1(pVar, w, p3, q3, oVar, iV, i11);
        }
    }
}
