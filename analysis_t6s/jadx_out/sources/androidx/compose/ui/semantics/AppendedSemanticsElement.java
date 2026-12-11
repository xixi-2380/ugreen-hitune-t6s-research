package androidx.compose.ui.semantics;

import androidx.compose.ui.node.S;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/semantics/AppendedSemanticsElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/semantics/c;", "Landroidx/compose/ui/semantics/m;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AppendedSemanticsElement extends S implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f12087b;

    public AppendedSemanticsElement(boolean z10, Function1 function1) {
        this.f12086a = z10;
        this.f12087b = function1;
    }

    @Override // androidx.compose.ui.semantics.m
    public final k N0() {
        k kVar = new k();
        kVar.f12127b = this.f12086a;
        this.f12087b.invoke(kVar);
        return kVar;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new c(this.f12086a, false, this.f12087b);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        c cVar = (c) oVar;
        cVar.f12094n = this.f12086a;
        cVar.f12096p = this.f12087b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f12086a == appendedSemanticsElement.f12086a && kotlin.jvm.internal.h.b(this.f12087b, appendedSemanticsElement.f12087b);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f12087b.hashCode() + (Boolean.hashCode(this.f12086a) * 31);
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.f12086a + ", properties=" + this.f12087b + ')';
    }
}
