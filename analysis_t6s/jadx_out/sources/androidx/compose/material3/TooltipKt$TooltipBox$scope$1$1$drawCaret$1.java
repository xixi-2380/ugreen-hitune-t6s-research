package androidx.compose.material3;

import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.ui.layout.InterfaceC0759p;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/draw/c;", "Landroidx/compose/ui/draw/g;", "invoke", "(Landroidx/compose/ui/draw/c;)Landroidx/compose/ui/draw/g;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TooltipKt$TooltipBox$scope$1$1$drawCaret$1 extends Lambda implements Function1 {
    final /* synthetic */ InterfaceC0662b0 $anchorBounds$delegate;
    final /* synthetic */ Function2 $draw;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipKt$TooltipBox$scope$1$1$drawCaret$1(Function2 function2, InterfaceC0662b0 interfaceC0662b0) {
        super(1);
        this.$draw = function2;
        this.$anchorBounds$delegate = interfaceC0662b0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final androidx.compose.ui.draw.g invoke(androidx.compose.ui.draw.c cVar) {
        Function2 function2 = this.$draw;
        InterfaceC0662b0 interfaceC0662b0 = this.$anchorBounds$delegate;
        float f10 = G3.f9877a;
        return (androidx.compose.ui.draw.g) function2.invoke(cVar, (InterfaceC0759p) interfaceC0662b0.getValue());
    }
}
