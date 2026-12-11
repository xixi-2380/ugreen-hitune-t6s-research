package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p285y.AbstractC2196k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class CardKt$ElevatedCard$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ P $colors;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ Q $elevation;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardKt$ElevatedCard$3(p051dc.a aVar, androidx.compose.ui.p pVar, boolean z10, androidx.compose.ui.graphics.W w, P p3, Q q3, androidx.compose.foundation.interaction.m mVar, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$onClick = aVar;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$shape = w;
        this.$colors = p3;
        this.$elevation = q3;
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
        C0691n c0691n;
        androidx.compose.foundation.interaction.m mVar;
        p051dc.a aVar;
        p051dc.a aVar2 = this.$onClick;
        androidx.compose.ui.p pVar = this.$modifier;
        boolean z10 = this.$enabled;
        androidx.compose.ui.graphics.W wA = this.$shape;
        P pG = this.$colors;
        Q qH = this.$elevation;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1850977784);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.h(aVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i12 = i11 & 2;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(pVar) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.g(z10) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i11 & 8) == 0 && c0691n2.f(wA)) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n2.f(pG)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i11 & 32) == 0 && c0691n2.f(qH)) ? 131072 : DataUtil.SIZE_64K;
        }
        int i14 = i11 & 64;
        if (i14 != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n2.f(mVar2) ? 1048576 : 524288;
        }
        if ((i11 & 128) != 0) {
            i10 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i10 |= c0691n2.h(oVar) ? 8388608 : 4194304;
        }
        if ((4793491 & i10) == 4793490 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
            aVar = aVar2;
            mVar = mVar2;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i12 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i13 != 0) {
                    z10 = true;
                }
                if ((i11 & 8) != 0) {
                    c0691n2.U(-133496185);
                    wA = J2.a(AbstractC2196k.c, c0691n2);
                    c0691n2.q(false);
                    i10 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    pG = AbstractC0581j.G(c0691n2);
                    i10 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    qH = AbstractC0581j.H(c0691n2);
                    i10 &= -458753;
                }
                if (i14 != 0) {
                    c0691n2.U(1166350241);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
            } else {
                c0691n2.N();
                if ((i11 & 8) != 0) {
                    i10 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    i10 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    i10 &= -458753;
                }
            }
            c0691n2.r();
            int i15 = i10 << 3;
            int i16 = (i10 & 14) | 1572864 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (29360128 & i15) | (i15 & 234881024);
            c0691n = c0691n2;
            mVar = mVar2;
            aVar = aVar2;
            AbstractC0581j.e(aVar, pVar, z10, wA, pG, qH, null, mVar, oVar, c0691n, i16, 0);
        }
        Q q3 = qH;
        P p3 = pG;
        androidx.compose.ui.graphics.W w = wA;
        boolean z11 = z10;
        androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new CardKt$ElevatedCard$3(aVar, pVar2, z11, w, p3, q3, mVar, oVar, iV, i11);
        }
    }
}
