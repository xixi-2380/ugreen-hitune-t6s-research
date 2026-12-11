package androidx.compose.ui.focus;

import androidx.compose.ui.node.S;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusRequesterElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/focus/r;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class FocusRequesterElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f11065a;

    public FocusRequesterElement(p pVar) {
        this.f11065a = pVar;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        r rVar = new r();
        rVar.f11093n = this.f11065a;
        return rVar;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        r rVar = (r) oVar;
        rVar.f11093n.f11092a.l(rVar);
        p pVar = this.f11065a;
        rVar.f11093n = pVar;
        pVar.f11092a.b(rVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && kotlin.jvm.internal.h.b(this.f11065a, ((FocusRequesterElement) obj).f11065a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f11065a.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f11065a + ')';
    }
}
