package androidx.compose.material3;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.ui.layout.InterfaceC0759p;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/p;", "it", "Lkotlin/m;", "invoke", "(Landroidx/compose/ui/layout/p;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$1 extends Lambda implements Function1 {
    final /* synthetic */ InterfaceC0662b0 $anchorCoordinates$delegate;
    final /* synthetic */ androidx.compose.runtime.Z $anchorWidth$delegate;
    final /* synthetic */ androidx.compose.runtime.Z $menuMaxHeight$delegate;
    final /* synthetic */ int $verticalMargin;
    final /* synthetic */ View $view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$1(View view, int i3, InterfaceC0662b0 interfaceC0662b0, androidx.compose.runtime.Z z10, androidx.compose.runtime.Z z11) {
        super(1);
        this.$view = view;
        this.$verticalMargin = i3;
        this.$anchorCoordinates$delegate = interfaceC0662b0;
        this.$anchorWidth$delegate = z10;
        this.$menuMaxHeight$delegate = z11;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((InterfaceC0759p) obj);
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0068  */
    public final void invoke(InterfaceC0759p interfaceC0759p) {
        int iX;
        this.$anchorCoordinates$delegate.setValue(interfaceC0759p);
        ((androidx.compose.runtime.G0) this.$anchorWidth$delegate).l((int) (interfaceC0759p.k() >> 32));
        androidx.compose.runtime.Z z10 = this.$menuMaxHeight$delegate;
        View rootView = this.$view.getRootView();
        Rect rect = new Rect();
        rootView.getWindowVisibleDisplayFrame(rect);
        float f10 = rect.top;
        float f11 = rect.bottom;
        InterfaceC0759p interfaceC0759p2 = (InterfaceC0759p) this.$anchorCoordinates$delegate.getValue();
        F.d dVarC = interfaceC0759p2 == null ? F.d.f1554e : p000a.b.c(interfaceC0759p2.u(F.c.f1550b), F0.a.g0(interfaceC0759p2.k()));
        float f12 = this.$verticalMargin;
        float f13 = f10 + f12;
        float f14 = f11 - f12;
        float f15 = dVarC.f1556b;
        if (f15 <= f11) {
            float f16 = dVarC.f1557d;
            if (f16 < f10) {
                iX = p078fc.b.X(f14 - f13);
            } else {
                iX = p078fc.b.X(Math.max(f15 - f13, f14 - f16));
            }
        } else {
            iX = p078fc.b.X(f14 - f13);
        }
        ((androidx.compose.runtime.G0) z10).l(Math.max(iX, 0));
    }
}
