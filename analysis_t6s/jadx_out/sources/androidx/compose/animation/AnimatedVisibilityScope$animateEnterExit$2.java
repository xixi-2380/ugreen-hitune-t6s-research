package androidx.compose.animation;

import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/p;", "invoke", "(Landroidx/compose/ui/p;Landroidx/compose/runtime/j;I)Landroidx/compose/ui/p;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AnimatedVisibilityScope$animateEnterExit$2 extends Lambda implements p051dc.o {
    final /* synthetic */ A $enter;
    final /* synthetic */ C $exit;
    final /* synthetic */ String $label;
    final /* synthetic */ InterfaceC0408n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityScope$animateEnterExit$2(InterfaceC0408n interfaceC0408n, A a2, C c, String str) {
        super(3);
        this.this$0 = interfaceC0408n;
        this.$enter = a2;
        this.$exit = c;
        this.$label = str;
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
    }

    public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(1840112047);
        androidx.compose.ui.p pVarF0 = pVar.f0(x.a(this.this$0.a(), this.$enter, this.$exit, this.$label, c0691n, 0));
        c0691n.q(false);
        return pVarF0;
    }
}
