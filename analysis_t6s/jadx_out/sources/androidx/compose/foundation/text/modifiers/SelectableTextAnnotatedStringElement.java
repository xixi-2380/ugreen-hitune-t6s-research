package androidx.compose.foundation.text.modifiers;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.S;
import androidx.compose.ui.o;
import androidx.compose.ui.text.B;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/text/modifiers/f;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SelectableTextAnnotatedStringElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.f f9251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f9252b;
    public final androidx.compose.ui.text.font.j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f9253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f9258i;
    public final Function1 j;
    public final g k;

    public SelectableTextAnnotatedStringElement(androidx.compose.ui.text.f fVar, B b10, androidx.compose.ui.text.font.j jVar, Function1 function1, int i3, boolean z10, int i10, int i11, List list, Function1 function2, g gVar) {
        this.f9251a = fVar;
        this.f9252b = b10;
        this.c = jVar;
        this.f9253d = function1;
        this.f9254e = i3;
        this.f9255f = z10;
        this.f9256g = i10;
        this.f9257h = i11;
        this.f9258i = list;
        this.j = function2;
        this.k = gVar;
    }

    @Override // androidx.compose.ui.node.S
    public final o a() {
        return new f(this.f9251a, this.f9252b, this.c, this.f9253d, this.f9254e, this.f9255f, this.f9256g, this.f9257h, this.f9258i, this.j, this.k);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    @Override // androidx.compose.ui.node.S
    public final void b(o oVar) {
        boolean z10;
        androidx.compose.ui.text.f fVar;
        androidx.compose.ui.text.f fVar2;
        f fVar3 = (f) oVar;
        l lVar = fVar3.f9313q;
        B b10 = lVar.f9334o;
        boolean z11 = false;
        B b11 = this.f9252b;
        if (b11 != b10) {
            if (!b11.f12170a.b(b10.f12170a)) {
                z10 = true;
            }
            fVar = lVar.f9333n;
            fVar2 = this.f9251a;
            if (!kotlin.jvm.internal.h.b(fVar, fVar2)) {
                lVar.f9333n = fVar2;
                lVar.f9332B.setValue(null);
                z11 = true;
            }
            boolean zS0 = fVar3.f9313q.S0(b11, this.f9258i, this.f9257h, this.f9256g, this.f9255f, this.c, this.f9254e);
            Function1 function1 = this.f9253d;
            Function1 function2 = this.j;
            g gVar = this.k;
            lVar.M0(z10, z11, zS0, lVar.R0(function1, function2, gVar));
            fVar3.f9312p = gVar;
            E.t(fVar3);
        }
        b11.getClass();
        z10 = false;
        fVar = lVar.f9333n;
        fVar2 = this.f9251a;
        if (!kotlin.jvm.internal.h.b(fVar, fVar2)) {
            lVar.f9333n = fVar2;
            lVar.f9332B.setValue(null);
            z11 = true;
        }
        boolean zS1 = fVar3.f9313q.S0(b11, this.f9258i, this.f9257h, this.f9256g, this.f9255f, this.c, this.f9254e);
        Function1 function3 = this.f9253d;
        Function1 function4 = this.j;
        g gVar2 = this.k;
        lVar.M0(z10, z11, zS1, lVar.R0(function3, function4, gVar2));
        fVar3.f9312p = gVar2;
        E.t(fVar3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) obj;
        return kotlin.jvm.internal.h.b(this.f9251a, selectableTextAnnotatedStringElement.f9251a) && kotlin.jvm.internal.h.b(this.f9252b, selectableTextAnnotatedStringElement.f9252b) && kotlin.jvm.internal.h.b(this.f9258i, selectableTextAnnotatedStringElement.f9258i) && kotlin.jvm.internal.h.b(this.c, selectableTextAnnotatedStringElement.c) && kotlin.jvm.internal.h.b(this.f9253d, selectableTextAnnotatedStringElement.f9253d) && this.f9254e == selectableTextAnnotatedStringElement.f9254e && this.f9255f == selectableTextAnnotatedStringElement.f9255f && this.f9256g == selectableTextAnnotatedStringElement.f9256g && this.f9257h == selectableTextAnnotatedStringElement.f9257h && kotlin.jvm.internal.h.b(this.j, selectableTextAnnotatedStringElement.j) && kotlin.jvm.internal.h.b(this.k, selectableTextAnnotatedStringElement.k);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.f9252b.hashCode() + (this.f9251a.hashCode() * 31)) * 31)) * 31;
        Function1 function1 = this.f9253d;
        int iE = (((d1.e(androidx.compose.foundation.text.o.c(this.f9254e, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.f9255f) + this.f9256g) * 31) + this.f9257h) * 31;
        List list = this.f9258i;
        int iHashCode2 = (iE + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function2 = this.j;
        int iHashCode3 = (iHashCode2 + (function2 != null ? function2.hashCode() : 0)) * 31;
        g gVar = this.k;
        return (iHashCode3 + (gVar != null ? gVar.hashCode() : 0)) * 31;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("SelectableTextAnnotatedStringElement(text=");
        sb2.append((Object) this.f9251a);
        sb2.append(", style=");
        sb2.append(this.f9252b);
        sb2.append(", fontFamilyResolver=");
        sb2.append(this.c);
        sb2.append(", onTextLayout=");
        sb2.append(this.f9253d);
        sb2.append(", overflow=");
        int i3 = this.f9254e;
        if (i3 == 1) {
            str = "Clip";
        } else if (i3 == 2) {
            str = "Ellipsis";
        } else {
            str = i3 == 3 ? "Visible" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", softWrap=");
        sb2.append(this.f9255f);
        sb2.append(", maxLines=");
        sb2.append(this.f9256g);
        sb2.append(", minLines=");
        sb2.append(this.f9257h);
        sb2.append(", placeholders=");
        sb2.append(this.f9258i);
        sb2.append(", onPlaceholderLayout=");
        sb2.append(this.j);
        sb2.append(", selectionController=");
        sb2.append(this.k);
        sb2.append(", color=null)");
        return sb2.toString();
    }
}
