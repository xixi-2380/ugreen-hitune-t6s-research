package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/foundation/layout/q0;", "Landroidx/compose/ui/unit/LayoutDirection;", ViewProps.LAYOUT_DIRECTION, "LT/b;", "density", "", "invoke", "(Landroidx/compose/foundation/layout/q0;Landroidx/compose/ui/unit/LayoutDirection;LT/b;)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class WindowInsetsSizeKt$windowInsetsStartWidth$2 extends Lambda implements p051dc.o {
    public static final WindowInsetsSizeKt$windowInsetsStartWidth$2 INSTANCE = new WindowInsetsSizeKt$windowInsetsStartWidth$2();

    public WindowInsetsSizeKt$windowInsetsStartWidth$2() {
        super(3);
    }

    @Override // p051dc.o
    public final Integer invoke(q0 q0Var, LayoutDirection layoutDirection, T.b bVar) {
        return Integer.valueOf(layoutDirection == LayoutDirection.Ltr ? q0Var.c(bVar, layoutDirection) : q0Var.d(bVar, layoutDirection));
    }
}
