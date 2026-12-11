package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/UnspecifiedConstraintsElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/layout/o0;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class UnspecifiedConstraintsElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8664b;

    public UnspecifiedConstraintsElement(float f10, float f11) {
        this.f8663a = f10;
        this.f8664b = f11;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        o0 o0Var = new o0();
        o0Var.f8746n = this.f8663a;
        o0Var.f8747o = this.f8664b;
        return o0Var;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        o0 o0Var = (o0) oVar;
        o0Var.f8746n = this.f8663a;
        o0Var.f8747o = this.f8664b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return T.e.a(this.f8663a, unspecifiedConstraintsElement.f8663a) && T.e.a(this.f8664b, unspecifiedConstraintsElement.f8664b);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Float.hashCode(this.f8664b) + (Float.hashCode(this.f8663a) * 31);
    }
}
