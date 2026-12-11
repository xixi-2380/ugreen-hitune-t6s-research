package androidx.compose.ui.platform;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class WindowInfoKt$WindowFocusObserver$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function1 $onWindowFocusChanged;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowInfoKt$WindowFocusObserver$2(Function1 function1, int i3) {
        super(2);
        this.$onWindowFocusChanged = function1;
        this.$$changed = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        Function1 function1 = this.$onWindowFocusChanged;
        int iV = C0663c.V(this.$$changed | 1);
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(127829799);
        if ((iV & 14) == 0) {
            i10 = (c0691n.h(function1) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i10 & 11) == 2 && c0691n.z()) {
            c0691n.N();
        } else {
            X0 x1 = (X0) c0691n.k(AbstractC0801d0.f11942q);
            InterfaceC0662b0 interfaceC0662b0N = C0663c.N(function1, c0691n);
            c0691n.U(-994777444);
            boolean zF = c0691n.f(x1) | c0691n.f(interfaceC0662b0N);
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                objJ = new WindowInfoKt$WindowFocusObserver$1$1(x1, interfaceC0662b0N, null);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            C0663c.e(c0691n, x1, (Function2) objJ);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new WindowInfoKt$WindowFocusObserver$2(function1, iV);
        }
    }
}
