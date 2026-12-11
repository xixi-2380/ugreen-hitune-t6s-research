package androidx.compose.foundation.gestures;

import androidx.appcompat.widget.d1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/DraggableElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/gestures/H;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DraggableElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f8432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f8433b;
    public final Orientation c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.m f8435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p051dc.a f8436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p051dc.o f8437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p051dc.o f8438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8439i;

    public DraggableElement(I i3, Function1 function1, Orientation orientation, boolean z10, androidx.compose.foundation.interaction.m mVar, p051dc.a aVar, p051dc.o oVar, p051dc.o oVar2, boolean z11) {
        this.f8432a = i3;
        this.f8433b = function1;
        this.c = orientation;
        this.f8434d = z10;
        this.f8435e = mVar;
        this.f8436f = aVar;
        this.f8437g = oVar;
        this.f8438h = oVar2;
        this.f8439i = z11;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new H(this.f8432a, this.f8433b, this.c, this.f8434d, this.f8435e, this.f8436f, this.f8437g, this.f8438h, this.f8439i);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        ((H) oVar).S0(this.f8432a, this.f8433b, this.c, this.f8434d, this.f8435e, this.f8436f, this.f8437g, this.f8438h, this.f8439i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DraggableElement.class != obj.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) obj;
        return kotlin.jvm.internal.h.b(this.f8432a, draggableElement.f8432a) && kotlin.jvm.internal.h.b(this.f8433b, draggableElement.f8433b) && this.c == draggableElement.c && this.f8434d == draggableElement.f8434d && kotlin.jvm.internal.h.b(this.f8435e, draggableElement.f8435e) && kotlin.jvm.internal.h.b(this.f8436f, draggableElement.f8436f) && kotlin.jvm.internal.h.b(this.f8437g, draggableElement.f8437g) && kotlin.jvm.internal.h.b(this.f8438h, draggableElement.f8438h) && this.f8439i == draggableElement.f8439i;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iE = d1.e((this.c.hashCode() + ((this.f8433b.hashCode() + (this.f8432a.hashCode() * 31)) * 31)) * 31, 31, this.f8434d);
        androidx.compose.foundation.interaction.m mVar = this.f8435e;
        return Boolean.hashCode(this.f8439i) + ((this.f8438h.hashCode() + ((this.f8437g.hashCode() + ((this.f8436f.hashCode() + ((iE + (mVar != null ? mVar.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
