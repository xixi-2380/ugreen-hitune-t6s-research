package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/OffsetElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/layout/Q;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class OffsetElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8638b;
    public final Function1 c;

    public OffsetElement(float f10, float f11, Function1 function1) {
        this.f8637a = f10;
        this.f8638b = f11;
        this.c = function1;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        Q q3 = new Q();
        q3.f8648n = this.f8637a;
        q3.f8649o = this.f8638b;
        q3.f8650p = true;
        return q3;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        Q q3 = (Q) oVar;
        q3.f8648n = this.f8637a;
        q3.f8649o = this.f8638b;
        q3.f8650p = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetElement offsetElement = obj instanceof OffsetElement ? (OffsetElement) obj : null;
        return offsetElement != null && T.e.a(this.f8637a, offsetElement.f8637a) && T.e.a(this.f8638b, offsetElement.f8638b);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Boolean.hashCode(true) + d1.b(Float.hashCode(this.f8637a) * 31, this.f8638b, 31);
    }

    public final String toString() {
        return "OffsetModifierElement(x=" + ((Object) T.e.b(this.f8637a)) + ", y=" + ((Object) T.e.b(this.f8638b)) + ", rtlAware=true)";
    }
}
