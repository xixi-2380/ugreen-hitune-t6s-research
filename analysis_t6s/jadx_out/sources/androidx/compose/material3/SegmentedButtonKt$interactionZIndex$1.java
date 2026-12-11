package androidx.compose.material3;

import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/J;", "Landroidx/compose/ui/layout/G;", "measurable", "LT/a;", "constraints", "Landroidx/compose/ui/layout/I;", "invoke-3p2s80s", "(Landroidx/compose/ui/layout/J;Landroidx/compose/ui/layout/G;J)Landroidx/compose/ui/layout/I;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SegmentedButtonKt$interactionZIndex$1 extends Lambda implements p051dc.o {
    final /* synthetic */ boolean $checked;
    final /* synthetic */ androidx.compose.runtime.Q0 $interactionCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedButtonKt$interactionZIndex$1(androidx.compose.runtime.Q0 q3, boolean z10) {
        super(3);
        this.$interactionCount = q3;
        this.$checked = z10;
    }

    @Override // p051dc.o
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m245invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
    }

    /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
    public final androidx.compose.ui.layout.I m245invoke3p2s80s(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        final androidx.compose.ui.layout.V vC = g3.C(j2);
        int i3 = vC.f11483a;
        int i10 = vC.f11484b;
        final androidx.compose.runtime.Q0 q3 = this.$interactionCount;
        final boolean z10 = this.$checked;
        return j.S(i3, i10, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.SegmentedButtonKt$interactionZIndex$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.layout.U u3) {
                float fFloatValue = ((Number) q3.getValue()).floatValue() + (z10 ? 5.0f : CropImageView.DEFAULT_ASPECT_RATIO);
                androidx.compose.ui.layout.V v3 = vC;
                u3.getClass();
                androidx.compose.ui.layout.U.c(v3, 0, 0, fFloatValue);
            }
        });
    }
}
