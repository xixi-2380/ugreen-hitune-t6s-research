package androidx.compose.foundation.text.modifiers;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.node.S;
import androidx.compose.ui.o;
import androidx.compose.ui.text.B;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/text/modifiers/l;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextAnnotatedStringElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.f f9259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f9260b;
    public final androidx.compose.ui.text.font.j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f9261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f9266i;
    public final Function1 j;

    public TextAnnotatedStringElement(androidx.compose.ui.text.f fVar, B b10, androidx.compose.ui.text.font.j jVar, Function1 function1, int i3, boolean z10, int i10, int i11, List list, Function1 function2) {
        this.f9259a = fVar;
        this.f9260b = b10;
        this.c = jVar;
        this.f9261d = function1;
        this.f9262e = i3;
        this.f9263f = z10;
        this.f9264g = i10;
        this.f9265h = i11;
        this.f9266i = list;
        this.j = function2;
    }

    @Override // androidx.compose.ui.node.S
    public final o a() {
        return new l(this.f9259a, this.f9260b, this.c, this.f9261d, this.f9262e, this.f9263f, this.f9264g, this.f9265h, this.f9266i, this.j, null);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    @Override // androidx.compose.ui.node.S
    public final void b(o oVar) {
        boolean z10;
        androidx.compose.ui.text.f fVar;
        androidx.compose.ui.text.f fVar2;
        boolean z11;
        l lVar = (l) oVar;
        B b10 = lVar.f9334o;
        B b11 = this.f9260b;
        if (b11 != b10) {
            if (!b11.f12170a.b(b10.f12170a)) {
                z10 = true;
            }
            fVar = lVar.f9333n;
            fVar2 = this.f9259a;
            if (kotlin.jvm.internal.h.b(fVar, fVar2)) {
                z11 = false;
            } else {
                lVar.f9333n = fVar2;
                lVar.f9332B.setValue(null);
                z11 = true;
            }
            lVar.M0(z10, z11, lVar.S0(this.f9260b, this.f9266i, this.f9265h, this.f9264g, this.f9263f, this.c, this.f9262e), lVar.R0(this.f9261d, this.j, null));
        }
        b11.getClass();
        z10 = false;
        fVar = lVar.f9333n;
        fVar2 = this.f9259a;
        if (kotlin.jvm.internal.h.b(fVar, fVar2)) {
            z11 = false;
        } else {
            lVar.f9333n = fVar2;
            lVar.f9332B.setValue(null);
            z11 = true;
        }
        lVar.M0(z10, z11, lVar.S0(this.f9260b, this.f9266i, this.f9265h, this.f9264g, this.f9263f, this.c, this.f9262e), lVar.R0(this.f9261d, this.j, null));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return kotlin.jvm.internal.h.b(this.f9259a, textAnnotatedStringElement.f9259a) && kotlin.jvm.internal.h.b(this.f9260b, textAnnotatedStringElement.f9260b) && kotlin.jvm.internal.h.b(this.f9266i, textAnnotatedStringElement.f9266i) && kotlin.jvm.internal.h.b(this.c, textAnnotatedStringElement.c) && kotlin.jvm.internal.h.b(this.f9261d, textAnnotatedStringElement.f9261d) && this.f9262e == textAnnotatedStringElement.f9262e && this.f9263f == textAnnotatedStringElement.f9263f && this.f9264g == textAnnotatedStringElement.f9264g && this.f9265h == textAnnotatedStringElement.f9265h && kotlin.jvm.internal.h.b(this.j, textAnnotatedStringElement.j);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.f9260b.hashCode() + (this.f9259a.hashCode() * 31)) * 31)) * 31;
        Function1 function1 = this.f9261d;
        int iE = (((d1.e(androidx.compose.foundation.text.o.c(this.f9262e, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.f9263f) + this.f9264g) * 31) + this.f9265h) * 31;
        List list = this.f9266i;
        int iHashCode2 = (iE + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function2 = this.j;
        return (iHashCode2 + (function2 != null ? function2.hashCode() : 0)) * 961;
    }
}
