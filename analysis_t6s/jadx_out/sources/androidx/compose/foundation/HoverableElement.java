package androidx.compose.foundation;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/HoverableElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/M;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class HoverableElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.m f8352a;

    public HoverableElement(androidx.compose.foundation.interaction.m mVar) {
        this.f8352a = mVar;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        M m2 = new M();
        m2.f8361n = this.f8352a;
        return m2;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        M m2 = (M) oVar;
        androidx.compose.foundation.interaction.m mVar = m2.f8361n;
        androidx.compose.foundation.interaction.m mVar2 = this.f8352a;
        if (kotlin.jvm.internal.h.b(mVar, mVar2)) {
            return;
        }
        m2.P0();
        m2.f8361n = mVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HoverableElement) && kotlin.jvm.internal.h.b(((HoverableElement) obj).f8352a, this.f8352a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f8352a.hashCode() * 31;
    }
}
