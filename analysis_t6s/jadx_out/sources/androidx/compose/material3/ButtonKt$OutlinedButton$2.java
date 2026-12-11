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
final class ButtonKt$OutlinedButton$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0491q $border;
    final /* synthetic */ H $colors;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
    final /* synthetic */ K $elevation;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonKt$OutlinedButton$2(p051dc.a aVar, androidx.compose.ui.p pVar, boolean z10, androidx.compose.ui.graphics.W w, H h10, K k, C0491q c0491q, androidx.compose.foundation.layout.U u3, androidx.compose.foundation.interaction.m mVar, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$onClick = aVar;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$shape = w;
        this.$colors = h10;
        this.$elevation = k;
        this.$border = c0491q;
        this.$contentPadding = u3;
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
        boolean z10;
        p051dc.a aVar;
        p051dc.a aVar2 = this.$onClick;
        androidx.compose.ui.p pVar = this.$modifier;
        boolean z11 = this.$enabled;
        androidx.compose.ui.graphics.W wA = this.$shape;
        H h10 = this.$colors;
        K k = this.$elevation;
        C0491q c0491qA = this.$border;
        androidx.compose.foundation.layout.U u3 = this.$contentPadding;
        androidx.compose.foundation.interaction.m mVar = this.$interactionSource;
        p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1694808287);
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
            i10 |= c0691n.g(z11) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i11 & 8) == 0 && c0691n.f(wA)) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n.f(h10)) ? 16384 : 8192;
        }
        int i14 = i11 & 32;
        int i15 = 196608;
        if (i14 != 0) {
            i10 |= i15;
        } else if ((iV & 196608) == 0) {
            i15 = c0691n.f(k) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i15;
        }
        if ((iV & 1572864) == 0) {
            i10 |= ((i11 & 64) == 0 && c0691n.f(c0491qA)) ? 1048576 : 524288;
        }
        int i16 = i11 & 128;
        int i17 = 12582912;
        if (i16 != 0) {
            i10 |= i17;
        } else if ((iV & 12582912) == 0) {
            i17 = c0691n.f(u3) ? 8388608 : 4194304;
            i10 |= i17;
        }
        int i18 = i11 & 256;
        int i19 = 100663296;
        if (i18 != 0) {
            i10 |= i19;
        } else if ((iV & 100663296) == 0) {
            i19 = c0691n.f(mVar) ? 67108864 : 33554432;
            i10 |= i19;
        }
        if ((i11 & 512) != 0) {
            i10 |= 805306368;
        } else if ((iV & 805306368) == 0) {
            i10 |= c0691n.h(oVar) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((306783379 & i10) == 306783378 && c0691n.z()) {
            c0691n.N();
            aVar = aVar2;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 8) != 0) {
                    androidx.compose.foundation.layout.W w = I.f9897a;
                    c0691n.U(-2045213065);
                    wA = J2.a(p285y.G.f38556a, c0691n);
                    c0691n.q(false);
                    i10 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    androidx.compose.foundation.layout.W w3 = I.f9897a;
                    c0691n.U(-1344886725);
                    C0562f0 c0562f0 = (C0562f0) c0691n.k(AbstractC0572h0.f10251a);
                    h10 = c0562f0.f10168N;
                    if (h10 == null) {
                        long j = C0737u.f11262e;
                        H h11 = new H(j, AbstractC0572h0.c(c0562f0, p285y.G.c), j, C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.G.f38557b)));
                        c0562f0.f10168N = h11;
                        h10 = h11;
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    c0691n.q(z10);
                    i10 &= -57345;
                } else {
                    pVar = pVar;
                }
                if (i14 != 0) {
                    k = null;
                }
                if ((i11 & 64) != 0) {
                    androidx.compose.foundation.layout.W w10 = I.f9897a;
                    c0691n.U(-563957672);
                    c0491qA = AbstractC0446i.a(p285y.G.f38559e, AbstractC0572h0.d(p285y.G.f38558d, c0691n));
                    c0691n.q(false);
                    i10 &= -3670017;
                }
                if (i16 != 0) {
                    u3 = I.f9897a;
                }
                if (i18 != 0) {
                    c0691n.U(-219967464);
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
                if ((i11 & 64) != 0) {
                    i10 &= -3670017;
                }
            }
            c0691n.r();
            aVar = aVar2;
            AbstractC0581j.c(aVar, pVar, z11, wA, h10, k, c0491qA, u3, mVar, oVar, c0691n, i10 & 2147483646, 0);
        }
        androidx.compose.foundation.interaction.m mVar2 = mVar;
        androidx.compose.foundation.layout.U u5 = u3;
        C0491q c0491q = c0491qA;
        K k2 = k;
        H h12 = h10;
        androidx.compose.ui.graphics.W w11 = wA;
        boolean z12 = z11;
        androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ButtonKt$OutlinedButton$2(aVar, pVar2, z12, w11, h12, k2, c0491q, u5, mVar2, oVar, iV, i11);
        }
    }
}
