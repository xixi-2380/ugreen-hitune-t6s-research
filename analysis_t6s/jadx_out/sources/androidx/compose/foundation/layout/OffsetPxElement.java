package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/OffsetPxElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/layout/S;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class OffsetPxElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f8639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f8640b;

    public OffsetPxElement(Function1 function1, Function1 function2) {
        this.f8639a = function1;
        this.f8640b = function2;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        S s10 = new S();
        s10.f8651n = this.f8639a;
        s10.f8652o = true;
        return s10;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        S s10 = (S) oVar;
        s10.f8651n = this.f8639a;
        s10.f8652o = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetPxElement offsetPxElement = obj instanceof OffsetPxElement ? (OffsetPxElement) obj : null;
        return offsetPxElement != null && kotlin.jvm.internal.h.b(this.f8639a, offsetPxElement.f8639a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f8639a.hashCode() * 31);
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.f8639a + ", rtlAware=true)";
    }
}
