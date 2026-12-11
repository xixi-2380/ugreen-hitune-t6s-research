package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/U;", "Lkotlin/m;", "invoke", "(Landroidx/compose/ui/layout/U;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class MinimumInteractiveComponentSizeModifier$measure$1 extends Lambda implements Function1 {
    final /* synthetic */ int $height;
    final /* synthetic */ androidx.compose.ui.layout.V $placeable;
    final /* synthetic */ int $width;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinimumInteractiveComponentSizeModifier$measure$1(int i3, androidx.compose.ui.layout.V v3, int i10) {
        super(1);
        this.$width = i3;
        this.$placeable = v3;
        this.$height = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((androidx.compose.ui.layout.U) obj);
        return kotlin.m.f33901a;
    }

    public final void invoke(androidx.compose.ui.layout.U u3) {
        androidx.compose.ui.layout.U.d(u3, this.$placeable, p078fc.b.X((this.$width - this.$placeable.f11483a) / 2.0f), p078fc.b.X((this.$height - this.$placeable.f11484b) / 2.0f));
    }
}
