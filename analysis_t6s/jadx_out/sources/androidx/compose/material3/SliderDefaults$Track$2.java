package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class SliderDefaults$Track$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ P2 $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ S2 $sliderPositions;
    final /* synthetic */ Q2 $tmp1_rcvr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderDefaults$Track$2(Q2 q3, S2 s10, androidx.compose.ui.p pVar, P2 p3, boolean z10, int i3, int i10) {
        super(2);
        this.$tmp1_rcvr = q3;
        this.$modifier = pVar;
        this.$colors = p3;
        this.$enabled = z10;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        ?? r3;
        boolean z10;
        androidx.compose.ui.p pVar;
        Q2 q3 = this.$tmp1_rcvr;
        androidx.compose.ui.p pVar2 = this.$modifier;
        P2 p2E = this.$colors;
        boolean z11 = this.$enabled;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        q3.getClass();
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1546713545);
        final S2 s10 = null;
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(null) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i12 = i11 & 2;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar2) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i11 & 4) == 0 && c0691n.f(p2E)) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.g(z11) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n.f(q3) ? 16384 : 8192;
        }
        if ((i10 & 9363) == 9362 && c0691n.z()) {
            c0691n.N();
            z10 = z11;
            pVar = pVar2;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 4) != 0) {
                    p2E = Q2.e(c0691n);
                    i10 &= -897;
                }
                if (i13 != 0) {
                    z11 = true;
                }
            } else {
                c0691n.N();
                if ((i11 & 4) != 0) {
                    i10 &= -897;
                }
            }
            c0691n.r();
            final long jB = p2E.b(z11, false);
            final long jB2 = p2E.b(z11, true);
            final long jA = p2E.a(z11, false);
            final long jA2 = p2E.a(z11, true);
            androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.j0.c(pVar2.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
            c0691n.U(-1134219991);
            androidx.compose.ui.p pVar3 = pVar2;
            boolean zE = c0691n.e(jB) | ((i10 & 14) == 4) | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
            Object objJ = c0691n.J();
            if (zE || objJ == C0681i.f10754a) {
                r3 = 0;
                s10 = null;
                Function1 function1 = new Function1(jB, s10, jB2, jA, jA2) { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                    final /* synthetic */ long $activeTickColor;
                    final /* synthetic */ long $activeTrackColor;
                    final /* synthetic */ long $inactiveTickColor;
                    final /* synthetic */ long $inactiveTrackColor;
                    final /* synthetic */ S2 $sliderPositions;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.$activeTrackColor = jB2;
                        this.$inactiveTickColor = jA;
                        this.$activeTickColor = jA2;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((G.e) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(G.e eVar) {
                        boolean z12 = eVar.getLayoutDirection() == LayoutDirection.Rtl;
                        long jB3 = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, F.c.e(eVar.t0()));
                        long jB4 = p000a.a.b(F.f.d(eVar.c()), F.c.e(eVar.t0()));
                        long j = jB3;
                        long j2 = z12 ? jB4 : j;
                        if (!z12) {
                            j = jB4;
                        }
                        eVar.k0(R2.f10001d);
                        eVar.z0(this.$inactiveTrackColor, j2, j, eVar.k0(R2.f10002e), (480 & 16) != 0 ? 0 : 1, 3);
                        F.c.d(j2);
                        F.c.d(j);
                        F.c.d(j2);
                        throw null;
                    }
                };
                c0691n.d0(function1);
                objJ = function1;
            } else {
                r3 = 0;
                s10 = null;
            }
            c0691n.q(r3);
            AbstractC0446i.b(pVarC, (Function1) objJ, c0691n, r3);
            z10 = z11;
            pVar = pVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new SliderDefaults$Track$2(q3, s10, pVar, p2E, z10, iV, i11);
        }
    }
}
