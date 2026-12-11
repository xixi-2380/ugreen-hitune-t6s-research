package androidx.compose.foundation.layout;

import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/p;", "invoke", "(Landroidx/compose/ui/p;Landroidx/compose/runtime/j;I)Landroidx/compose/ui/p;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class WindowInsetsPaddingKt$consumeWindowInsets$4 extends Lambda implements p051dc.o {
    final /* synthetic */ U $paddingValues;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowInsetsPaddingKt$consumeWindowInsets$4(U u3) {
        super(3);
        this.$paddingValues = u3;
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
    }

    public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(114694318);
        U u3 = this.$paddingValues;
        c0691n.U(1157296644);
        boolean zF = c0691n.f(u3);
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = new V(u3);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        V v3 = (V) objJ;
        c0691n.q(false);
        return v3;
    }
}
