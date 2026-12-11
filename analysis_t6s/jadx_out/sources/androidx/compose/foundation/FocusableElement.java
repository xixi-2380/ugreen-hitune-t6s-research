package androidx.compose.foundation;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/FocusableElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/F;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class FocusableElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.m f8348a;

    public FocusableElement(androidx.compose.foundation.interaction.m mVar) {
        this.f8348a = mVar;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new F(this.f8348a);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        androidx.compose.foundation.interaction.f fVar;
        D d10 = ((F) oVar).f8343r;
        androidx.compose.foundation.interaction.m mVar = d10.f8338n;
        androidx.compose.foundation.interaction.m mVar2 = this.f8348a;
        if (kotlin.jvm.internal.h.b(mVar, mVar2)) {
            return;
        }
        androidx.compose.foundation.interaction.m mVar3 = d10.f8338n;
        if (mVar3 != null && (fVar = d10.f8339o) != null) {
            ((androidx.compose.foundation.interaction.n) mVar3).c(new androidx.compose.foundation.interaction.g(fVar));
        }
        d10.f8339o = null;
        d10.f8338n = mVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return kotlin.jvm.internal.h.b(this.f8348a, ((FocusableElement) obj).f8348a);
        }
        return false;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        androidx.compose.foundation.interaction.m mVar = this.f8348a;
        if (mVar != null) {
            return mVar.hashCode();
        }
        return 0;
    }
}
