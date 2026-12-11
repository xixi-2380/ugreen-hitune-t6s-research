package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/LayoutWeightElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/layout/O;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LayoutWeightElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8632b;

    public LayoutWeightElement(float f10, boolean z10) {
        this.f8631a = f10;
        this.f8632b = z10;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        O o3 = new O();
        o3.f8635n = this.f8631a;
        o3.f8636o = this.f8632b;
        return o3;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        O o3 = (O) oVar;
        o3.f8635n = this.f8631a;
        o3.f8636o = this.f8632b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        return layoutWeightElement != null && this.f8631a == layoutWeightElement.f8631a && this.f8632b == layoutWeightElement.f8632b;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Boolean.hashCode(this.f8632b) + (Float.hashCode(this.f8631a) * 31);
    }
}
