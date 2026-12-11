package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/HorizontalAlignElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/layout/E;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HorizontalAlignElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.g f8612a;

    public HorizontalAlignElement(androidx.compose.ui.g gVar) {
        this.f8612a = gVar;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        E e10 = new E();
        e10.f8604n = this.f8612a;
        return e10;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        ((E) oVar).f8604n = this.f8612a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        HorizontalAlignElement horizontalAlignElement = obj instanceof HorizontalAlignElement ? (HorizontalAlignElement) obj : null;
        if (horizontalAlignElement == null) {
            return false;
        }
        return this.f8612a.equals(horizontalAlignElement.f8612a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Float.hashCode(this.f8612a.f11104a);
    }
}
