package androidx.compose.foundation;

import androidx.appcompat.widget.d1;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ClickableElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/r;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ClickableElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.m f8327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8328b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.semantics.h f8329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p051dc.a f8330e;

    public ClickableElement(androidx.compose.foundation.interaction.m mVar, boolean z10, String str, androidx.compose.ui.semantics.h hVar, p051dc.a aVar) {
        this.f8327a = mVar;
        this.f8328b = z10;
        this.c = str;
        this.f8329d = hVar;
        this.f8330e = aVar;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new r(this.f8327a, this.f8328b, this.c, this.f8329d, this.f8330e);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        r rVar = (r) oVar;
        androidx.compose.foundation.interaction.m mVar = this.f8327a;
        boolean z10 = this.f8328b;
        p051dc.a aVar = this.f8330e;
        rVar.Q0(mVar, z10, aVar);
        C0493t c0493t = rVar.f9155t;
        c0493t.f9166n = z10;
        c0493t.f9167o = this.c;
        c0493t.f9168p = this.f8329d;
        c0493t.f9169q = aVar;
        c0493t.f9170r = null;
        c0493t.f9171s = null;
        C0492s c0492s = rVar.f9156u;
        c0492s.f8399p = z10;
        c0492s.f8401r = aVar;
        c0492s.f8400q = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return kotlin.jvm.internal.h.b(this.f8327a, clickableElement.f8327a) && this.f8328b == clickableElement.f8328b && kotlin.jvm.internal.h.b(this.c, clickableElement.c) && kotlin.jvm.internal.h.b(this.f8329d, clickableElement.f8329d) && kotlin.jvm.internal.h.b(this.f8330e, clickableElement.f8330e);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iE = d1.e(this.f8327a.hashCode() * 31, 31, this.f8328b);
        String str = this.c;
        int iHashCode = (iE + (str != null ? str.hashCode() : 0)) * 31;
        androidx.compose.ui.semantics.h hVar = this.f8329d;
        return this.f8330e.hashCode() + ((iHashCode + (hVar != null ? Integer.hashCode(hVar.f12103a) : 0)) * 31);
    }
}
