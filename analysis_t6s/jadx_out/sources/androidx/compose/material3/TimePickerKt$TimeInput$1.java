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
final class TimePickerKt$TimeInput$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ A3 $colors;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ D3 $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerKt$TimeInput$1(D3 d10, androidx.compose.ui.p pVar, A3 a10, int i3, int i10) {
        super(2);
        this.$state = d10;
        this.$modifier = pVar;
        this.$colors = a10;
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
        D3 d10 = this.$state;
        androidx.compose.ui.p pVar = this.$modifier;
        A3 a3C = this.$colors;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f10 = C3.f9824a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-760850373);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(d10) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i12 = i11 & 2;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i11 & 4) == 0 && c0691n.f(a3C)) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 4) != 0) {
                    a3C = AbstractC0581j.C(c0691n);
                    i10 &= -897;
                }
            } else {
                c0691n.N();
                if ((i11 & 4) != 0) {
                    i10 &= -897;
                }
            }
            c0691n.r();
            C3.g(((i10 << 6) & 896) | ((i10 >> 3) & 126), a3C, d10, c0691n, pVar);
        }
        androidx.compose.ui.p pVar2 = pVar;
        A3 a10 = a3C;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TimePickerKt$TimeInput$1(d10, pVar2, a10, iV, i11);
        }
    }
}
