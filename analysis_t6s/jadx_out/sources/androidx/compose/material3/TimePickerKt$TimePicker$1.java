package androidx.compose.material3;

import android.content.res.Configuration;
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
final class TimePickerKt$TimePicker$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ A3 $colors;
    final /* synthetic */ int $layoutType;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ D3 $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerKt$TimePicker$1(D3 d10, androidx.compose.ui.p pVar, A3 a10, int i3, int i10, int i11) {
        super(2);
        this.$state = d10;
        this.$modifier = pVar;
        this.$colors = a10;
        this.$layoutType = i3;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        C0691n c0691n;
        A3 a10;
        int i11;
        androidx.compose.ui.p pVar;
        D3 d10 = this.$state;
        androidx.compose.ui.p pVar2 = this.$modifier;
        A3 a3C = this.$colors;
        int i12 = this.$layoutType;
        int iV = C0663c.V(this.$$changed | 1);
        int i13 = this.$$default;
        float f10 = C3.f9824a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-619286452);
        if ((i13 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(d10) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i14 = i13 & 2;
        if (i14 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(pVar2) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i13 & 4) == 0 && c0691n2.f(a3C)) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i13 & 8) == 0 && c0691n2.d(i12)) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c0691n2.z()) {
            c0691n2.N();
            a10 = a3C;
            i11 = i12;
            pVar = pVar2;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i14 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i13 & 4) != 0) {
                    a3C = AbstractC0581j.C(c0691n2);
                    i10 &= -897;
                }
                if ((i13 & 8) != 0) {
                    Configuration configuration = (Configuration) c0691n2.k(androidx.compose.ui.platform.N.f11851a);
                    i12 = configuration.screenHeightDp < configuration.screenWidthDp ? 0 : 1;
                    i10 &= -7169;
                }
            } else {
                c0691n2.N();
                if ((i13 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i13 & 8) != 0) {
                    i10 &= -7169;
                }
            }
            A3 a11 = a3C;
            androidx.compose.ui.p pVar3 = pVar2;
            int i15 = i12;
            c0691n2.r();
            C1 c1Q = AbstractC0581j.Q(c0691n2);
            if (i15 == 1) {
                c0691n2.U(1318082425);
                c0691n = c0691n2;
                C3.l(d10, pVar3, a11, true ^ ((Boolean) c1Q.getValue()).booleanValue(), c0691n, i10 & 1022, 0);
                c0691n2.q(false);
            } else {
                c0691n2.U(1318082631);
                c0691n = c0691n2;
                C3.e(d10, pVar3, a11, true ^ ((Boolean) c1Q.getValue()).booleanValue(), c0691n, i10 & 1022, 0);
                c0691n.q(false);
            }
            a10 = a11;
            c0691n2 = c0691n;
            i11 = i15;
            pVar = pVar3;
        }
        C0699r0 c0699r0S = c0691n2.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TimePickerKt$TimePicker$1(d10, pVar, a10, i11, iV, i13);
        }
    }
}
