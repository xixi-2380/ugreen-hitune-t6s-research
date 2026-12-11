package androidx.compose.material3;

import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "(Landroidx/compose/runtime/j;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SnackbarKt$Snackbar$dismissActionComposable$1 extends Lambda implements Function2 {
    final /* synthetic */ V2 $snackbarData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarKt$Snackbar$dismissActionComposable$1(V2 v3) {
        super(2);
        this.$snackbarData = v3;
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
        c0691n2.U(-2057496502);
        boolean zF = c0691n2.f(this.$snackbarData);
        final V2 v3 = this.$snackbarData;
        Object objJ = c0691n2.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = new p051dc.a() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m255invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m255invoke() {
                    ((W2) v3).a();
                }
            };
            c0691n2.d0(objJ);
        }
        c0691n2.q(false);
        AbstractC0581j.k((p051dc.a) objJ, null, false, null, null, AbstractC0626s0.f10484a, c0691n2, 196608, 30);
    }
}
