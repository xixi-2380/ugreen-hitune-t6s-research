package androidx.compose.foundation.gestures;

import androidx.appcompat.widget.d1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/gestures/Y;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ScrollableElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f8462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Orientation f8463b;
    public final androidx.compose.foundation.d0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J f8466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.m f8467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC0431l f8468h;

    public ScrollableElement(Z z10, Orientation orientation, androidx.compose.foundation.d0 d0Var, boolean z11, boolean z12, J j, androidx.compose.foundation.interaction.m mVar, InterfaceC0431l interfaceC0431l) {
        this.f8462a = z10;
        this.f8463b = orientation;
        this.c = d0Var;
        this.f8464d = z11;
        this.f8465e = z12;
        this.f8466f = j;
        this.f8467g = mVar;
        this.f8468h = interfaceC0431l;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new Y(this.f8462a, this.f8463b, this.c, this.f8464d, this.f8465e, this.f8466f, this.f8467g, this.f8468h);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        Y y6 = (Y) oVar;
        boolean z10 = y6.f8482s;
        boolean z11 = this.f8464d;
        if (z10 != z11) {
            y6.f8487z.f8475b = z11;
            y6.f8477B.f8447n = z11;
        }
        J j = this.f8466f;
        J j2 = j == null ? y6.x : j;
        b0 b0Var = y6.f8486y;
        androidx.compose.ui.input.nestedscroll.b bVar = y6.w;
        Z z12 = this.f8462a;
        b0Var.f8502a = z12;
        Orientation orientation = this.f8463b;
        b0Var.f8503b = orientation;
        androidx.compose.foundation.d0 d0Var = this.c;
        b0Var.c = d0Var;
        boolean z13 = this.f8465e;
        b0Var.f8504d = z13;
        b0Var.f8505e = j2;
        b0Var.f8506f = bVar;
        S s10 = y6.f8478C;
        H h10 = s10.f8461u;
        P p3 = s10.f8458r;
        p051dc.a aVar = s10.f8459s;
        p051dc.o oVar2 = W.f8470b;
        p051dc.o oVar3 = s10.f8460t;
        Function1 function1 = W.f8469a;
        androidx.compose.foundation.interaction.m mVar = this.f8467g;
        h10.S0(p3, function1, orientation, z11, mVar, aVar, oVar2, oVar3, false);
        C0434o c0434o = y6.f8476A;
        c0434o.f8538n = orientation;
        c0434o.f8539o = z12;
        c0434o.f8540p = z13;
        c0434o.f8541q = this.f8468h;
        y6.f8479p = z12;
        y6.f8480q = orientation;
        y6.f8481r = d0Var;
        y6.f8482s = z11;
        y6.f8483t = z13;
        y6.f8484u = j;
        y6.f8485v = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return kotlin.jvm.internal.h.b(this.f8462a, scrollableElement.f8462a) && this.f8463b == scrollableElement.f8463b && kotlin.jvm.internal.h.b(this.c, scrollableElement.c) && this.f8464d == scrollableElement.f8464d && this.f8465e == scrollableElement.f8465e && kotlin.jvm.internal.h.b(this.f8466f, scrollableElement.f8466f) && kotlin.jvm.internal.h.b(this.f8467g, scrollableElement.f8467g) && kotlin.jvm.internal.h.b(this.f8468h, scrollableElement.f8468h);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iHashCode = (this.f8463b.hashCode() + (this.f8462a.hashCode() * 31)) * 31;
        androidx.compose.foundation.d0 d0Var = this.c;
        int iE = d1.e(d1.e((iHashCode + (d0Var != null ? d0Var.hashCode() : 0)) * 31, 31, this.f8464d), 31, this.f8465e);
        J j = this.f8466f;
        int iHashCode2 = (iE + (j != null ? j.hashCode() : 0)) * 31;
        androidx.compose.foundation.interaction.m mVar = this.f8467g;
        return this.f8468h.hashCode() + ((iHashCode2 + (mVar != null ? mVar.hashCode() : 0)) * 31);
    }
}
