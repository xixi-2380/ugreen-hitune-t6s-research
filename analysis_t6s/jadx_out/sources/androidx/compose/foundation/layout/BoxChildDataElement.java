package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/BoxChildDataElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/layout/l;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class BoxChildDataElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.i f8602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8603b;
    public final Function1 c;

    public BoxChildDataElement(androidx.compose.ui.i iVar, boolean z10, Function1 function1) {
        this.f8602a = iVar;
        this.f8603b = z10;
        this.c = function1;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        C0461l c0461l = new C0461l();
        c0461l.f8734n = this.f8602a;
        c0461l.f8735o = this.f8603b;
        return c0461l;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        C0461l c0461l = (C0461l) oVar;
        c0461l.f8734n = this.f8602a;
        c0461l.f8735o = this.f8603b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        BoxChildDataElement boxChildDataElement = obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null;
        return boxChildDataElement != null && this.f8602a.equals(boxChildDataElement.f8602a) && this.f8603b == boxChildDataElement.f8603b;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Boolean.hashCode(this.f8603b) + (this.f8602a.hashCode() * 31);
    }
}
