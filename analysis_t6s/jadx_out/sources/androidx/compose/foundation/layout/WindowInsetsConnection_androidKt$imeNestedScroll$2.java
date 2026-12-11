package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.platform.AbstractC0801d0;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/p;", "invoke", "(Landroidx/compose/ui/p;Landroidx/compose/runtime/j;I)Landroidx/compose/ui/p;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class WindowInsetsConnection_androidKt$imeNestedScroll$2 extends Lambda implements p051dc.o {
    public static final WindowInsetsConnection_androidKt$imeNestedScroll$2 INSTANCE = new WindowInsetsConnection_androidKt$imeNestedScroll$2();

    public WindowInsetsConnection_androidKt$imeNestedScroll$2() {
        super(3);
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
    }

    public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, int i3) {
        androidx.compose.ui.input.nestedscroll.a aVar;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-369978792);
        WeakHashMap weakHashMap = s0.x;
        C0454e c0454e = C0466q.f(c0691n).c;
        float f10 = r0.f8752a;
        c0691n.U(-1011341039);
        if (Build.VERSION.SDK_INT < 30) {
            c0691n.q(false);
            aVar = C0474z.f8792a;
        } else {
            i0.f8716a.getClass();
            g0 g0Var = h0.c;
            g0 g0Var2 = h0.f8711b;
            if (32 == AbstractC0451b.c) {
                g0Var = g0Var2;
            } else if (32 != AbstractC0451b.f8684d) {
                g0Var = h0.f8712d;
            }
            View view = (View) c0691n.k(androidx.compose.ui.platform.N.f11855f);
            T.b bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
            Object[] objArr = {c0454e, view, g0Var, bVar};
            c0691n.U(-568225417);
            boolean zF = false;
            for (int i10 = 0; i10 < 4; i10++) {
                zF |= c0691n.f(objArr[i10]);
            }
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                objJ = new t0(c0454e, view, g0Var, bVar);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            final t0 t0Var = (t0) objJ;
            C0663c.d(t0Var, new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                    return new androidx.activity.compose.c(t0Var, 3);
                }
            }, c0691n);
            c0691n.q(false);
            aVar = t0Var;
        }
        androidx.compose.ui.p pVarA = androidx.compose.ui.input.nestedscroll.c.a(pVar, aVar, null);
        c0691n.q(false);
        return pVarA;
    }
}
