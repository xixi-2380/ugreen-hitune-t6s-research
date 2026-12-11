package androidx.compose.material3;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/material3/SwipeToDismissAnchorsElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/material3/d3;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SwipeToDismissAnchorsElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0565f3 f10010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10011b;
    public final boolean c;

    public SwipeToDismissAnchorsElement(C0565f3 c0565f3, boolean z10, boolean z11) {
        this.f10010a = c0565f3;
        this.f10011b = z10;
        this.c = z11;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        C0555d3 c0555d3 = new C0555d3();
        c0555d3.f10136n = this.f10010a;
        c0555d3.f10137o = this.f10011b;
        c0555d3.f10138p = this.c;
        return c0555d3;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        C0555d3 c0555d3 = (C0555d3) oVar;
        c0555d3.f10136n = this.f10010a;
        c0555d3.f10137o = this.f10011b;
        c0555d3.f10138p = this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type androidx.compose.material3.SwipeToDismissAnchorsElement");
        SwipeToDismissAnchorsElement swipeToDismissAnchorsElement = (SwipeToDismissAnchorsElement) obj;
        return kotlin.jvm.internal.h.b(this.f10010a, swipeToDismissAnchorsElement.f10010a) && this.f10011b == swipeToDismissAnchorsElement.f10011b && this.c == swipeToDismissAnchorsElement.c;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Boolean.hashCode(this.c) + androidx.appcompat.widget.d1.e(this.f10010a.hashCode() * 31, 31, this.f10011b);
    }
}
