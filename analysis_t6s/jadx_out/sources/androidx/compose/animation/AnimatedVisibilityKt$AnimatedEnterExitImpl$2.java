package androidx.compose.animation;

import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"T", "Landroidx/compose/ui/layout/J;", "Landroidx/compose/ui/layout/G;", "measurable", "LT/a;", "constraints", "Landroidx/compose/ui/layout/I;", "invoke-3p2s80s", "(Landroidx/compose/ui/layout/J;Landroidx/compose/ui/layout/G;J)Landroidx/compose/ui/layout/I;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AnimatedVisibilityKt$AnimatedEnterExitImpl$2 extends Lambda implements p051dc.o {
    final /* synthetic */ I $onLookaheadMeasured;

    public AnimatedVisibilityKt$AnimatedEnterExitImpl$2(I i3) {
        super(3);
    }

    @Override // p051dc.o
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m13invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
    }

    /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
    public final androidx.compose.ui.layout.I m13invoke3p2s80s(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        final V vC = g3.C(j2);
        if (j.F()) {
            throw null;
        }
        return j.S(vC.f11483a, vC.f11484b, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(U u3) {
                U.d(u3, vC, 0, 0);
            }
        });
    }
}
