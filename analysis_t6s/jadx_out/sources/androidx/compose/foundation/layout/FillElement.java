package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/FillElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/layout/B;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FillElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Direction f8606a;

    public FillElement(Direction direction) {
        this.f8606a = direction;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        B b10 = new B();
        b10.f8600n = this.f8606a;
        b10.f8601o = 1.0f;
        return b10;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        B b10 = (B) oVar;
        b10.f8600n = this.f8606a;
        b10.f8601o = 1.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FillElement) {
            return this.f8606a == ((FillElement) obj).f8606a;
        }
        return false;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Float.hashCode(1.0f) + (this.f8606a.hashCode() * 31);
    }
}
