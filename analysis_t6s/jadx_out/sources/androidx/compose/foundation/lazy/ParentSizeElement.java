package androidx.compose.foundation.lazy;

import androidx.compose.runtime.C0676f0;
import androidx.compose.ui.node.S;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/ParentSizeElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/lazy/u;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ParentSizeElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0676f0 f8793a;

    public ParentSizeElement(C0676f0 c0676f0) {
        this.f8793a = c0676f0;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        u uVar = new u();
        uVar.f9072n = 1.0f;
        uVar.f9073o = this.f8793a;
        return uVar;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        u uVar = (u) oVar;
        uVar.f9072n = 1.0f;
        uVar.f9073o = this.f8793a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ParentSizeElement) && this.f8793a.equals(((ParentSizeElement) obj).f8793a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Float.hashCode(1.0f) + (this.f8793a.hashCode() * 961);
    }
}
