package androidx.compose.foundation;

import androidx.appcompat.widget.d1;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ScrollingLayoutElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/l0;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ScrollingLayoutElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f8369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8370b;
    public final boolean c;

    public ScrollingLayoutElement(k0 k0Var, boolean z10, boolean z11) {
        this.f8369a = k0Var;
        this.f8370b = z10;
        this.c = z11;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        l0 l0Var = new l0();
        l0Var.f8592n = this.f8369a;
        l0Var.f8593o = this.f8370b;
        l0Var.f8594p = this.c;
        return l0Var;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        l0 l0Var = (l0) oVar;
        l0Var.f8592n = this.f8369a;
        l0Var.f8593o = this.f8370b;
        l0Var.f8594p = this.c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return kotlin.jvm.internal.h.b(this.f8369a, scrollingLayoutElement.f8369a) && this.f8370b == scrollingLayoutElement.f8370b && this.c == scrollingLayoutElement.c;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Boolean.hashCode(this.c) + d1.e(this.f8369a.hashCode() * 31, 31, this.f8370b);
    }
}
