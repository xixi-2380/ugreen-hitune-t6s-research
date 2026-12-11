package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0375c;
import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.C0388p;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/p;", "invoke", "(Landroidx/compose/ui/p;Landroidx/compose/runtime/j;I)Landroidx/compose/ui/p;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TabRowDefaults$tabIndicatorOffset$2 extends Lambda implements p051dc.o {
    final /* synthetic */ C0605n3 $currentTabPosition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowDefaults$tabIndicatorOffset$2(C0605n3 c0605n3) {
        super(3);
        this.$currentTabPosition = c0605n3;
    }

    private static final float invoke$lambda$0(androidx.compose.runtime.Q0 q3) {
        return ((T.e) q3.getValue()).f4783a;
    }

    private static final float invoke$lambda$1(androidx.compose.runtime.Q0 q3) {
        return ((T.e) q3.getValue()).f4783a;
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
    }

    public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-1541271084);
        float f10 = this.$currentTabPosition.f10374b;
        C0388p c0388p = AbstractC0393v.f8273a;
        androidx.compose.runtime.Q0 q0A = AbstractC0375c.a(f10, AbstractC0374b.x(250, 0, c0388p, 2), c0691n, 0, 12);
        androidx.compose.ui.p pVarO = androidx.compose.foundation.layout.j0.o(AbstractC0451b.l(androidx.compose.foundation.layout.j0.r(pVar.f0(androidx.compose.foundation.layout.j0.f8717a), androidx.compose.ui.b.f11021f, 2), invoke$lambda$1(AbstractC0375c.a(this.$currentTabPosition.f10373a, AbstractC0374b.x(250, 0, c0388p, 2), c0691n, 0, 12)), 2), invoke$lambda$0(q0A));
        c0691n.q(false);
        return pVarO;
    }
}
