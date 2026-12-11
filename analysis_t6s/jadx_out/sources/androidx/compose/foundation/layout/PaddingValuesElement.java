package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValuesElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/layout/Y;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PaddingValuesElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f8646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f8647b;

    public PaddingValuesElement(U u3, Function1 function1) {
        this.f8646a = u3;
        this.f8647b = function1;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        Y y6 = new Y();
        y6.f8672n = this.f8646a;
        return y6;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        ((Y) oVar).f8672n = this.f8646a;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return kotlin.jvm.internal.h.b(this.f8646a, paddingValuesElement.f8646a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f8646a.hashCode();
    }
}
