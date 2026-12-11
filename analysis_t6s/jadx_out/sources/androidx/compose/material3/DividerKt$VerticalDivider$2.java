package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class DividerKt$VerticalDivider$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $color;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ float $thickness;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DividerKt$VerticalDivider$2(androidx.compose.ui.p pVar, float f10, long j, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$thickness = f10;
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
        androidx.compose.ui.p pVar = this.$modifier;
        final float f10 = this.$thickness;
        final long jA = this.$color;
        boolean z10 = true;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1534852205);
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
            i10 |= ((i11 & 4) == 0 && c0691n.e(jA)) ? 256 : 128;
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
                    f10 = Q0.f9994a;
                }
                if ((i11 & 4) != 0) {
                    jA = Q0.a(c0691n);
                    i10 &= -897;
                }
            } else {
                c0691n.N();
                if ((i11 & 4) != 0) {
                    i10 &= -897;
                }
            }
            c0691n.r();
            androidx.compose.ui.p pVarO = androidx.compose.foundation.layout.j0.o(pVar.f0(androidx.compose.foundation.layout.j0.f8718b), f10);
            c0691n.U(1779728798);
            boolean z11 = (i10 & 112) == 32;
            if ((((i10 & 896) ^ 384) <= 256 || !c0691n.e(jA)) && (i10 & 384) != 256) {
                z10 = false;
            }
            boolean z12 = z10 | z11;
            Object objJ = c0691n.J();
            if (z12 || objJ == C0681i.f10754a) {
                objJ = new Function1() { // from class: androidx.compose.material3.DividerKt$VerticalDivider$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((G.e) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(G.e eVar) {
                        float f11 = 2;
                        eVar.z0(jA, p000a.a.b(eVar.k0(f10) / f11, CropImageView.DEFAULT_ASPECT_RATIO), p000a.a.b(eVar.k0(f10) / f11, F.f.b(eVar.c())), eVar.k0(f10), (480 & 16) != 0 ? 0 : 0, 3);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            AbstractC0446i.b(pVarO, (Function1) objJ, c0691n, 0);
        }
        androidx.compose.ui.p pVar2 = pVar;
        float f11 = f10;
        long j = jA;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new DividerKt$VerticalDivider$2(pVar2, f11, j, iV, i11);
        }
    }
}
