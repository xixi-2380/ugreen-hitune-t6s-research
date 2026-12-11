package androidx.compose.foundation.layout;

import androidx.compose.material3.X1;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.platform.AbstractC0825p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.modifier.h f8784a = new androidx.compose.ui.modifier.h(new p051dc.a() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$ModifierLocalConsumedWindowInsets$1
        @Override // p051dc.a
        public final q0 invoke() {
            return new C();
        }
    });

    public static final androidx.compose.ui.p a(androidx.compose.ui.p pVar, final X1 x1) {
        return androidx.compose.ui.a.b(pVar, AbstractC0825p0.f11982a, new p051dc.o() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$consumeWindowInsets$2
            {
                super(3);
            }

            @Override // p051dc.o
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
            }

            public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar2, InterfaceC0683j interfaceC0683j, int i3) {
                C0691n c0691n = (C0691n) interfaceC0683j;
                c0691n.U(788931215);
                q0 q0Var = x1;
                c0691n.U(1157296644);
                boolean zF = c0691n.f(q0Var);
                Object objJ = c0691n.J();
                if (zF || objJ == C0681i.f10754a) {
                    objJ = new n0(q0Var);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                n0 n0Var = (n0) objJ;
                c0691n.q(false);
                return n0Var;
            }
        });
    }

    public static final androidx.compose.ui.p b(androidx.compose.ui.p pVar, final Function1 function1) {
        return androidx.compose.ui.a.b(pVar, AbstractC0825p0.f11982a, new p051dc.o() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$onConsumedWindowInsetsChanged$2
            {
                super(3);
            }

            @Override // p051dc.o
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
            }

            public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar2, InterfaceC0683j interfaceC0683j, int i3) {
                C0691n c0691n = (C0691n) interfaceC0683j;
                c0691n.U(-1608161351);
                Function1 function2 = function1;
                c0691n.U(1157296644);
                boolean zF = c0691n.f(function2);
                Object objJ = c0691n.J();
                if (zF || objJ == C0681i.f10754a) {
                    objJ = new C0471w(function2);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                C0471w c0471w = (C0471w) objJ;
                c0691n.q(false);
                return c0471w;
            }
        });
    }

    public static final androidx.compose.ui.p c(androidx.compose.ui.p pVar, final q0 q0Var) {
        return androidx.compose.ui.a.b(pVar, AbstractC0825p0.f11982a, new p051dc.o() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$windowInsetsPadding$2
            {
                super(3);
            }

            @Override // p051dc.o
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
            }

            public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar2, InterfaceC0683j interfaceC0683j, int i3) {
                C0691n c0691n = (C0691n) interfaceC0683j;
                c0691n.U(-1415685722);
                q0 q0Var2 = q0Var;
                c0691n.U(1157296644);
                boolean zF = c0691n.f(q0Var2);
                Object objJ = c0691n.J();
                if (zF || objJ == C0681i.f10754a) {
                    objJ = new H(q0Var2);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                H h10 = (H) objJ;
                c0691n.q(false);
                return h10;
            }
        });
    }
}
