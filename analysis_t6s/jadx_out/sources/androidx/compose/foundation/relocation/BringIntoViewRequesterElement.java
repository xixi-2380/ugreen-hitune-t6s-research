package androidx.compose.foundation.relocation;

import androidx.compose.ui.node.S;
import androidx.compose.ui.o;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewRequesterElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/relocation/g;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class BringIntoViewRequesterElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f9157a;

    public BringIntoViewRequesterElement(d dVar) {
        this.f9157a = dVar;
    }

    @Override // androidx.compose.ui.node.S
    public final o a() {
        return new g(this.f9157a);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(o oVar) {
        g gVar = (g) oVar;
        d dVar = gVar.f9162p;
        if (dVar instanceof e) {
            ((e) dVar).f9161a.l(gVar);
        }
        d dVar2 = this.f9157a;
        if (dVar2 instanceof e) {
            ((e) dVar2).f9161a.b(gVar);
        }
        gVar.f9162p = dVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BringIntoViewRequesterElement) {
            return kotlin.jvm.internal.h.b(this.f9157a, ((BringIntoViewRequesterElement) obj).f9157a);
        }
        return false;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f9157a.hashCode();
    }
}
