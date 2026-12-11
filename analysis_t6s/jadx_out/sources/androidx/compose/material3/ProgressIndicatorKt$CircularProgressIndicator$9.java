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
final class ProgressIndicatorKt$CircularProgressIndicator$9 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $color;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ float $strokeWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$CircularProgressIndicator$9(androidx.compose.ui.p pVar, long j, float f10, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$color = j;
        this.$strokeWidth = f10;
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
        float f10;
        long j;
        androidx.compose.ui.p pVar;
        androidx.compose.ui.p pVar2 = this.$modifier;
        long jA = this.$color;
        float f11 = this.$strokeWidth;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f12 = AbstractC0599m2.f10338a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(947193756);
        int i12 = i11 & 1;
        if (i12 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(pVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((iV & 48) == 0) {
            i10 |= ((i11 & 2) == 0 && c0691n2.e(jA)) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.c(f11) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c0691n2.z()) {
            c0691n2.N();
            pVar = pVar2;
            j = jA;
            f10 = f11;
            c0691n = c0691n2;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i12 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 2) != 0) {
                    jA = AbstractC0594l2.a(c0691n2);
                    i10 &= -113;
                }
                if (i13 != 0) {
                    f11 = AbstractC0594l2.f10323a;
                }
            } else {
                c0691n2.N();
                if ((i11 & 2) != 0) {
                    i10 &= -113;
                }
            }
            androidx.compose.ui.p pVar3 = pVar2;
            long j2 = jA;
            float f13 = f11;
            c0691n2.r();
            c0691n = c0691n2;
            AbstractC0599m2.c(f13, AbstractC0594l2.f10324b, (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896), 0, j2, AbstractC0594l2.b(c0691n2), c0691n, pVar3);
            f10 = f13;
            j = j2;
            pVar = pVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ProgressIndicatorKt$CircularProgressIndicator$9(pVar, j, f10, iV, i11);
        }
    }
}
