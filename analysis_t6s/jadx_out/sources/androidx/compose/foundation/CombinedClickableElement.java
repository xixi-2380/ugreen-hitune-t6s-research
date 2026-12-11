package androidx.compose.foundation;

import androidx.appcompat.widget.d1;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/CombinedClickableElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/x;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class CombinedClickableElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.m f8331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8332b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.semantics.h f8333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p051dc.a f8334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p051dc.a f8336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p051dc.a f8337h;

    public CombinedClickableElement(androidx.compose.foundation.interaction.m mVar, androidx.compose.ui.semantics.h hVar, p051dc.a aVar, p051dc.a aVar2, p051dc.a aVar3, String str, String str2, boolean z10) {
        this.f8331a = mVar;
        this.f8332b = z10;
        this.c = str;
        this.f8333d = hVar;
        this.f8334e = aVar;
        this.f8335f = str2;
        this.f8336g = aVar2;
        this.f8337h = aVar3;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        String str = this.c;
        return new C0533x(this.f8331a, this.f8333d, this.f8334e, this.f8336g, this.f8337h, this.f8335f, str, this.f8332b);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        boolean z10;
        C0533x c0533x = (C0533x) oVar;
        boolean z11 = c0533x.f9721t == null;
        p051dc.a aVar = this.f8336g;
        if (z11 != (aVar == null)) {
            c0533x.O0();
        }
        c0533x.f9721t = aVar;
        androidx.compose.foundation.interaction.m mVar = this.f8331a;
        boolean z12 = this.f8332b;
        p051dc.a aVar2 = this.f8334e;
        c0533x.Q0(mVar, z12, aVar2);
        C0493t c0493t = c0533x.f9722u;
        c0493t.f9166n = z12;
        c0493t.f9167o = this.c;
        c0493t.f9168p = this.f8333d;
        c0493t.f9169q = aVar2;
        c0493t.f9170r = this.f8335f;
        c0493t.f9171s = aVar;
        C0534y c0534y = c0533x.f9723v;
        c0534y.f8401r = aVar2;
        c0534y.f8400q = mVar;
        if (c0534y.f8399p != z12) {
            c0534y.f8399p = z12;
            z10 = true;
        } else {
            z10 = false;
        }
        if ((c0534y.f9724v == null) != (aVar == null)) {
            z10 = true;
        }
        c0534y.f9724v = aVar;
        boolean z13 = c0534y.w == null;
        p051dc.a aVar3 = this.f8337h;
        boolean z14 = z13 == (aVar3 == null) ? z10 : true;
        c0534y.w = aVar3;
        if (z14) {
            c0534y.f8404u.P0();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CombinedClickableElement.class != obj.getClass()) {
            return false;
        }
        CombinedClickableElement combinedClickableElement = (CombinedClickableElement) obj;
        return kotlin.jvm.internal.h.b(this.f8331a, combinedClickableElement.f8331a) && this.f8332b == combinedClickableElement.f8332b && kotlin.jvm.internal.h.b(this.c, combinedClickableElement.c) && kotlin.jvm.internal.h.b(this.f8333d, combinedClickableElement.f8333d) && kotlin.jvm.internal.h.b(this.f8334e, combinedClickableElement.f8334e) && kotlin.jvm.internal.h.b(this.f8335f, combinedClickableElement.f8335f) && kotlin.jvm.internal.h.b(this.f8336g, combinedClickableElement.f8336g) && kotlin.jvm.internal.h.b(this.f8337h, combinedClickableElement.f8337h);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iE = d1.e(this.f8331a.hashCode() * 31, 31, this.f8332b);
        String str = this.c;
        int iHashCode = (iE + (str != null ? str.hashCode() : 0)) * 31;
        androidx.compose.ui.semantics.h hVar = this.f8333d;
        int iHashCode2 = (this.f8334e.hashCode() + ((iHashCode + (hVar != null ? Integer.hashCode(hVar.f12103a) : 0)) * 31)) * 31;
        String str2 = this.f8335f;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        p051dc.a aVar = this.f8336g;
        int iHashCode4 = (iHashCode3 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        p051dc.a aVar2 = this.f8337h;
        return iHashCode4 + (aVar2 != null ? aVar2.hashCode() : 0);
    }
}
