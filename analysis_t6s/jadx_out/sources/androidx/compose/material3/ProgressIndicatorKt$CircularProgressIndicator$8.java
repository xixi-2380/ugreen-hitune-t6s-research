package androidx.compose.material3;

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
final class ProgressIndicatorKt$CircularProgressIndicator$8 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $color;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ float $progress;
    final /* synthetic */ float $strokeWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$CircularProgressIndicator$8(float f10, androidx.compose.ui.p pVar, long j, float f11, int i3, int i10) {
        super(2);
        this.$progress = f10;
        this.$modifier = pVar;
        this.$color = j;
        this.$strokeWidth = f11;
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
        float f10;
        long j;
        androidx.compose.ui.p pVar;
        float f11 = this.$progress;
        androidx.compose.ui.p pVar2 = this.$modifier;
        long jA = this.$color;
        float f12 = this.$strokeWidth;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f13 = AbstractC0599m2.f10338a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(402841196);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.c(f11) ? 4 : 2) | iV;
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
            i10 |= ((i11 & 4) == 0 && c0691n.e(jA)) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.c(f12) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c0691n.z()) {
            c0691n.N();
            f10 = f12;
            j = jA;
            pVar = pVar2;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 4) != 0) {
                    jA = AbstractC0594l2.a(c0691n);
                    i10 &= -897;
                }
                if (i13 != 0) {
                    f12 = AbstractC0594l2.f10323a;
                }
            } else {
                c0691n.N();
                if ((i11 & 4) != 0) {
                    i10 &= -897;
                }
            }
            float f14 = f12;
            long j2 = jA;
            androidx.compose.ui.p pVar3 = pVar2;
            c0691n.r();
            AbstractC0599m2.a(f11, pVar3, j2, f14, AbstractC0594l2.b(c0691n), 0, c0691n, (i10 & 14) | 196608 | (i10 & 112) | (i10 & 896) | (i10 & 7168), 0);
            f10 = f14;
            j = j2;
            pVar = pVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ProgressIndicatorKt$CircularProgressIndicator$8(f11, pVar, j, f10, iV, i11);
        }
    }
}
