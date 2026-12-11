package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.ui.layout.U;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/U;", "Lkotlin/m;", "invoke", "(Landroidx/compose/ui/layout/U;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyStaggeredGridMeasureKt$measure$1$29 extends Lambda implements Function1 {
    final /* synthetic */ List<m> $positionedItems;
    final /* synthetic */ i $this_measure;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyStaggeredGridMeasureKt$measure$1$29(List<m> list, i iVar) {
        super(1);
        this.$positionedItems = list;
        this.$this_measure = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((U) obj);
        return kotlin.m.f33901a;
    }

    public final void invoke(U u3) {
        List<m> list = this.$positionedItems;
        if (list.size() <= 0) {
            this.$this_measure.f9033a.f9069s.getValue();
        } else {
            list.get(0).getClass();
            throw null;
        }
    }
}
