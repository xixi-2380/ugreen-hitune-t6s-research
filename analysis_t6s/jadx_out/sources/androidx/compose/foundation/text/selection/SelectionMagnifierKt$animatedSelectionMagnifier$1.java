package androidx.compose.foundation.text.selection;

import androidx.appcompat.widget.d1;
import androidx.compose.animation.core.C0373a;
import androidx.compose.animation.core.C0380h;
import androidx.compose.animation.core.C0382j;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.Q0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/p;", "invoke", "(Landroidx/compose/ui/p;Landroidx/compose/runtime/j;I)Landroidx/compose/ui/p;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SelectionMagnifierKt$animatedSelectionMagnifier$1 extends Lambda implements p051dc.o {
    final /* synthetic */ p051dc.a $magnifierCenter;
    final /* synthetic */ Function1 $platformMagnifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionMagnifierKt$animatedSelectionMagnifier$1(p051dc.a aVar, Function1 function1) {
        super(3);
        this.$magnifierCenter = aVar;
        this.$platformMagnifier = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long invoke$lambda$0(Q0 q3) {
        return ((F.c) q3.getValue()).f1553a;
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
    }

    public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(759876635);
        p051dc.a aVar = this.$magnifierCenter;
        C0382j c0382j = z.f9489a;
        Object objJ = d1.j(c0691n, -1589795249, -492369756);
        androidx.compose.runtime.T t3 = C0681i.f10754a;
        if (objJ == t3) {
            objJ = C0663c.A(aVar);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        Q0 q3 = (Q0) objJ;
        c0691n.U(-492369756);
        Object objJ2 = c0691n.J();
        if (objJ2 == t3) {
            objJ2 = new C0373a(new F.c(((F.c) q3.getValue()).f1553a), z.f9490b, new F.c(z.c), 8);
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        C0373a c0373a = (C0373a) objJ2;
        C0663c.e(c0691n, kotlin.m.f33901a, new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1(q3, c0373a, null));
        final C0380h c0380h = c0373a.c;
        c0691n.q(false);
        Function1 function1 = this.$platformMagnifier;
        c0691n.U(1714568984);
        boolean zF = c0691n.f(c0380h);
        Object objJ3 = c0691n.J();
        if (zF || objJ3 == t3) {
            objJ3 = new p051dc.a() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1$1$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* synthetic */ Object invoke() {
                    return new F.c(m140invokeF1C5BW0());
                }

                /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
                public final long m140invokeF1C5BW0() {
                    return SelectionMagnifierKt$animatedSelectionMagnifier$1.invoke$lambda$0(c0380h);
                }
            };
            c0691n.d0(objJ3);
        }
        c0691n.q(false);
        androidx.compose.ui.p pVar2 = (androidx.compose.ui.p) function1.invoke((p051dc.a) objJ3);
        c0691n.q(false);
        return pVar2;
    }
}
