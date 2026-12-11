package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/BlockGraphicsLayerElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/graphics/o;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class BlockGraphicsLayerElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f11107a;

    public BlockGraphicsLayerElement(Function1 function1) {
        this.f11107a = function1;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        C0732o c0732o = new C0732o();
        c0732o.f11247n = this.f11107a;
        return c0732o;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        C0732o c0732o = (C0732o) oVar;
        c0732o.f11247n = this.f11107a;
        androidx.compose.ui.node.Y y6 = androidx.compose.ui.node.E.y(c0732o, 2).j;
        if (y6 != null) {
            y6.g1(c0732o.f11247n, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlockGraphicsLayerElement) && kotlin.jvm.internal.h.b(this.f11107a, ((BlockGraphicsLayerElement) obj).f11107a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f11107a.hashCode();
    }

    public final String toString() {
        return "BlockGraphicsLayerElement(block=" + this.f11107a + ')';
    }
}
