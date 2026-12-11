package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.node.S;
import androidx.compose.ui.o;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/input/nestedscroll/d;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class NestedScrollElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f11367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f11368b;

    public NestedScrollElement(a aVar, b bVar) {
        this.f11367a = aVar;
        this.f11368b = bVar;
    }

    @Override // androidx.compose.ui.node.S
    public final o a() {
        return new d(this.f11367a, this.f11368b);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(o oVar) {
        d dVar = (d) oVar;
        dVar.f11371n = this.f11367a;
        b bVar = dVar.f11372o;
        if (bVar.f11369a == dVar) {
            bVar.f11369a = null;
        }
        b bVar2 = this.f11368b;
        if (bVar2 == null) {
            dVar.f11372o = new b();
        } else if (!bVar2.equals(bVar)) {
            dVar.f11372o = bVar2;
        }
        if (dVar.f11766m) {
            b bVar3 = dVar.f11372o;
            bVar3.f11369a = dVar;
            bVar3.f11370b = new NestedScrollNode$updateDispatcherFields$1(dVar);
            dVar.f11372o.c = dVar.B0();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return h.b(nestedScrollElement.f11367a, this.f11367a) && h.b(nestedScrollElement.f11368b, this.f11368b);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iHashCode = this.f11367a.hashCode() * 31;
        b bVar = this.f11368b;
        return iHashCode + (bVar != null ? bVar.hashCode() : 0);
    }
}
