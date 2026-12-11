package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/OnGloballyPositionedElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/layout/P;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class OnGloballyPositionedElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f11479a;

    public OnGloballyPositionedElement(Function1 function1) {
        this.f11479a = function1;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        P p3 = new P();
        p3.f11480n = this.f11479a;
        return p3;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        ((P) oVar).f11480n = this.f11479a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnGloballyPositionedElement)) {
            return false;
        }
        return kotlin.jvm.internal.h.b(this.f11479a, ((OnGloballyPositionedElement) obj).f11479a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f11479a.hashCode();
    }
}
