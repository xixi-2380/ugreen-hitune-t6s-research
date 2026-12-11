package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "(Landroidx/compose/runtime/j;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TooltipKt$TooltipBox$wrappedContent$1 extends Lambda implements Function2 {
    final /* synthetic */ InterfaceC0662b0 $anchorBounds$delegate;
    final /* synthetic */ Function2 $content;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipKt$TooltipBox$wrappedContent$1(InterfaceC0662b0 interfaceC0662b0, Function2 function2) {
        super(2);
        this.$anchorBounds$delegate = interfaceC0662b0;
        this.$content = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        if ((i3 & 3) == 2) {
            C0691n c0691n = (C0691n) interfaceC0683j;
            if (c0691n.z()) {
                c0691n.N();
                return;
            }
        }
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.U(-1995831905);
        final InterfaceC0662b0 interfaceC0662b0 = this.$anchorBounds$delegate;
        Object objJ = c0691n2.J();
        if (objJ == C0681i.f10754a) {
            objJ = new Function1() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((InterfaceC0759p) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0759p interfaceC0759p) {
                    InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                    float f10 = G3.f9877a;
                    interfaceC0662b1.setValue(interfaceC0759p);
                }
            };
            c0691n2.d0(objJ);
        }
        c0691n2.q(false);
        androidx.compose.ui.p pVarM = AbstractC0760q.m(androidx.compose.ui.m.f11532a, (Function1) objJ);
        Function2 function2 = this.$content;
        c0691n2.U(733328855);
        androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n2);
        c0691n2.U(-1323940314);
        int i10 = c0691n2.f10798P;
        InterfaceC0688l0 interfaceC0688l0M = c0691n2.m();
        InterfaceC0776h.f11724n1.getClass();
        p051dc.a aVar = C0775g.f11719b;
        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
        c0691n2.X();
        if (c0691n2.f10797O) {
            c0691n2.l(aVar);
        } else {
            c0691n2.g0();
        }
        C0663c.R(c0691n2, hC, C0775g.f11722f);
        C0663c.R(c0691n2, interfaceC0688l0M, C0775g.f11721e);
        Function2 function3 = C0775g.f11723g;
        if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i10))) {
            androidx.appcompat.widget.d1.v(i10, c0691n2, i10, function3);
        }
        androidx.appcompat.widget.d1.y(c0691n2, aVarL, c0691n2, 0, 2058660585);
        androidx.appcompat.widget.d1.D(function2, c0691n2, 0, false, true);
        c0691n2.q(false);
        c0691n2.q(false);
    }
}
