package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TabRowDefaults$Indicator$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $color;
    final /* synthetic */ float $height;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ C0610o3 $tmp0_rcvr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowDefaults$Indicator$1(C0610o3 c0610o3, androidx.compose.ui.p pVar, float f10, long j, int i3, int i10) {
        super(2);
        this.$tmp0_rcvr = c0610o3;
        this.$modifier = pVar;
        this.$height = f10;
        this.$color = j;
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
        C0610o3 c0610o3 = this.$tmp0_rcvr;
        androidx.compose.ui.p pVar = this.$modifier;
        float f10 = this.$height;
        long jC = this.$color;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        c0610o3.getClass();
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1454716052);
        int i12 = i11 & 1;
        if (i12 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.c(f10) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i11 & 4) == 0 && c0691n.e(jC)) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i13 != 0) {
                    f10 = p285y.N.f38635b;
                }
                if ((i11 & 4) != 0) {
                    jC = AbstractC0572h0.c((C0562f0) c0691n.k(AbstractC0572h0.f10251a), p285y.N.f38634a);
                }
            } else {
                c0691n.N();
            }
            c0691n.r();
            AbstractC0463n.a(AbstractC0446i.c(androidx.compose.foundation.layout.j0.c(pVar.f0(androidx.compose.foundation.layout.j0.f8717a), f10), jC, androidx.compose.ui.graphics.C.f11108a), c0691n, 0);
        }
        long j = jC;
        androidx.compose.ui.p pVar2 = pVar;
        float f11 = f10;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TabRowDefaults$Indicator$1(c0610o3, pVar2, f11, j, iV, i11);
        }
    }
}
