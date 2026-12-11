package androidx.compose.material3;

import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "(Landroidx/compose/runtime/j;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SnackbarKt$Snackbar$actionComposable$1 extends Lambda implements Function2 {
    final /* synthetic */ long $actionColor;
    final /* synthetic */ String $actionLabel;
    final /* synthetic */ V2 $snackbarData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarKt$Snackbar$actionComposable$1(long j, V2 v3, String str) {
        super(2);
        this.$actionColor = j;
        this.$snackbarData = v3;
        this.$actionLabel = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        if ((i3 & 3) == 2) {
            C0691n c0691n = (C0691n) interfaceC0683j;
            if (c0691n.z()) {
                c0691n.N();
                return;
            }
        }
        androidx.compose.foundation.layout.W w = I.f9897a;
        H hB = I.b(0L, this.$actionColor, interfaceC0683j, 13);
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.U(-2057496839);
        boolean zF = c0691n2.f(this.$snackbarData);
        final V2 v3 = this.$snackbarData;
        Object objJ = c0691n2.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = new p051dc.a() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m254invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m254invoke() {
                    C2122k c2122k = ((W2) v3).f10060a;
                    if (c2122k.w()) {
                        c2122k.resumeWith(Result.m708constructorimpl(SnackbarResult.ActionPerformed));
                    }
                }
            };
            c0691n2.d0(objJ);
        }
        c0691n2.q(false);
        final String str = this.$actionLabel;
        AbstractC0581j.q((p051dc.a) objJ, null, false, null, hB, null, null, null, null, androidx.compose.runtime.internal.b.b(c0691n2, 521110564, new p051dc.o() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // p051dc.o
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i10) {
                if ((i10 & 17) == 16) {
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    if (c0691n3.z()) {
                        c0691n3.N();
                        return;
                    }
                }
                z3.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
            }
        }), c0691n2, 805306368, 494);
    }
}
