package androidx.compose.ui.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/LayoutElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/layout/t;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class LayoutElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p051dc.o f11474a;

    public LayoutElement(p051dc.o oVar) {
        this.f11474a = oVar;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        C0762t c0762t = new C0762t();
        c0762t.f11511n = this.f11474a;
        return c0762t;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        ((C0762t) oVar).f11511n = this.f11474a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutElement) && kotlin.jvm.internal.h.b(this.f11474a, ((LayoutElement) obj).f11474a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f11474a.hashCode();
    }

    public final String toString() {
        return "LayoutElement(measure=" + this.f11474a + ')';
    }
}
