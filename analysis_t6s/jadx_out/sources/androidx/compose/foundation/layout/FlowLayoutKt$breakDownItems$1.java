package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/V;", "placeable", "Lkotlin/m;", "invoke", "(Landroidx/compose/ui/layout/V;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FlowLayoutKt$breakDownItems$1 extends Lambda implements Function1 {
    final /* synthetic */ int $index;
    final /* synthetic */ androidx.compose.ui.layout.V[] $placeables;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowLayoutKt$breakDownItems$1(androidx.compose.ui.layout.V[] vArr, int i3) {
        super(1);
        this.$placeables = vArr;
        this.$index = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((androidx.compose.ui.layout.V) obj);
        return kotlin.m.f33901a;
    }

    public final void invoke(androidx.compose.ui.layout.V v3) {
        this.$placeables[this.$index + 1] = v3;
    }
}
