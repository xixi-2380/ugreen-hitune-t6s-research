package androidx.compose.ui.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.x0;
import androidx.compose.ui.CompositionLocalMapInjectionElement;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/x0;", "Landroidx/compose/ui/node/h;", "Lkotlin/m;", "invoke-Deg8D_g", "(Landroidx/compose/runtime/j;Landroidx/compose/runtime/j;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LayoutKt$materializerOfWithCompositionLocalInjection$1 extends Lambda implements p051dc.o {
    final /* synthetic */ androidx.compose.ui.p $modifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutKt$materializerOfWithCompositionLocalInjection$1(androidx.compose.ui.p pVar) {
        super(3);
        this.$modifier = pVar;
    }

    @Override // p051dc.o
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m307invokeDeg8D_g(((x0) obj).f10993a, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke-Deg8D_g, reason: not valid java name */
    public final void m307invokeDeg8D_g(InterfaceC0683j interfaceC0683j, InterfaceC0683j interfaceC0683j2, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j2;
        int i10 = c0691n.f10798P;
        androidx.compose.ui.p pVarC = this.$modifier;
        if (pVarC != androidx.compose.ui.m.f11532a) {
            pVarC = androidx.compose.ui.a.c(interfaceC0683j2, new CompositionLocalMapInjectionElement(c0691n.m()).f0(pVarC));
        }
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.U(509942095);
        InterfaceC0776h.f11724n1.getClass();
        C0663c.R(c0691n2, pVarC, C0775g.f11720d);
        Function2 function2 = C0775g.f11723g;
        if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i10))) {
            d1.v(i10, c0691n2, i10, function2);
        }
        c0691n2.q(false);
    }
}
