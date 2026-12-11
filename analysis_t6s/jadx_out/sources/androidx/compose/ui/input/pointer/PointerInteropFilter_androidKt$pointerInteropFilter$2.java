package androidx.compose.ui.input.pointer;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/p;", "invoke", "(Landroidx/compose/ui/p;Landroidx/compose/runtime/j;I)Landroidx/compose/ui/p;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PointerInteropFilter_androidKt$pointerInteropFilter$2 extends Lambda implements p051dc.o {
    final /* synthetic */ Function1 $onTouchEvent;
    final /* synthetic */ w $requestDisallowInterceptTouchEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PointerInteropFilter_androidKt$pointerInteropFilter$2(Function1 function1, w wVar) {
        super(3);
        this.$onTouchEvent = function1;
        this.$requestDisallowInterceptTouchEvent = wVar;
    }

    public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        Object objJ = d1.j(c0691n, 374375707, -492369756);
        if (objJ == C0681i.f10754a) {
            objJ = new u();
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        u uVar = (u) objJ;
        uVar.f11437a = this.$onTouchEvent;
        w wVar = this.$requestDisallowInterceptTouchEvent;
        w wVar2 = uVar.f11438b;
        if (wVar2 != null) {
            wVar2.f11441a = null;
        }
        uVar.f11438b = wVar;
        if (wVar != null) {
            wVar.f11441a = uVar;
        }
        c0691n.q(false);
        return uVar;
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
    }
}
