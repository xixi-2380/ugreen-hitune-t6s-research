package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.layout.AbstractC0744a;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/AlignmentLineOffsetDpElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/layout/c;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AlignmentLineOffsetDpElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0744a f8597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8598b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f8599d;

    public AlignmentLineOffsetDpElement(AbstractC0744a abstractC0744a, float f10, float f11, Function1 function1) {
        this.f8597a = abstractC0744a;
        this.f8598b = f10;
        this.c = f11;
        this.f8599d = function1;
        if ((f10 < CropImageView.DEFAULT_ASPECT_RATIO && !T.e.a(f10, Float.NaN)) || (f11 < CropImageView.DEFAULT_ASPECT_RATIO && !T.e.a(f11, Float.NaN))) {
            throw new IllegalArgumentException("Padding from alignment line must be a non-negative number");
        }
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        C0452c c0452c = new C0452c();
        c0452c.f8694n = this.f8597a;
        c0452c.f8695o = this.f8598b;
        c0452c.f8696p = this.c;
        return c0452c;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        C0452c c0452c = (C0452c) oVar;
        c0452c.f8694n = this.f8597a;
        c0452c.f8695o = this.f8598b;
        c0452c.f8696p = this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AlignmentLineOffsetDpElement alignmentLineOffsetDpElement = obj instanceof AlignmentLineOffsetDpElement ? (AlignmentLineOffsetDpElement) obj : null;
        return alignmentLineOffsetDpElement != null && kotlin.jvm.internal.h.b(this.f8597a, alignmentLineOffsetDpElement.f8597a) && T.e.a(this.f8598b, alignmentLineOffsetDpElement.f8598b) && T.e.a(this.c, alignmentLineOffsetDpElement.c);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Float.hashCode(this.c) + d1.b(this.f8597a.hashCode() * 31, this.f8598b, 31);
    }
}
