package androidx.compose.ui.text;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12363b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.style.o f12364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f12365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.text.style.g f12366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.text.style.p f12369i;

    public n(int i3, int i10, long j, androidx.compose.ui.text.style.o oVar, p pVar, androidx.compose.ui.text.style.g gVar, int i11, int i12, androidx.compose.ui.text.style.p pVar2) {
        this.f12362a = i3;
        this.f12363b = i10;
        this.c = j;
        this.f12364d = oVar;
        this.f12365e = pVar;
        this.f12366f = gVar;
        this.f12367g = i11;
        this.f12368h = i12;
        this.f12369i = pVar2;
        if (T.m.a(j, T.m.c) || T.m.c(j) >= CropImageView.DEFAULT_ASPECT_RATIO) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + T.m.c(j) + ')').toString());
    }

    public final n a(n nVar) {
        return nVar == null ? this : o.a(this, nVar.f12362a, nVar.f12363b, nVar.c, nVar.f12364d, nVar.f12365e, nVar.f12366f, nVar.f12367g, nVar.f12368h, nVar.f12369i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f12362a == nVar.f12362a && this.f12363b == nVar.f12363b && T.m.a(this.c, nVar.c) && kotlin.jvm.internal.h.b(this.f12364d, nVar.f12364d) && kotlin.jvm.internal.h.b(this.f12365e, nVar.f12365e) && kotlin.jvm.internal.h.b(this.f12366f, nVar.f12366f) && this.f12367g == nVar.f12367g && this.f12368h == nVar.f12368h && kotlin.jvm.internal.h.b(this.f12369i, nVar.f12369i);
    }

    public final int hashCode() {
        int iC = androidx.compose.foundation.text.o.c(this.f12363b, Integer.hashCode(this.f12362a) * 31, 31);
        T.n[] nVarArr = T.m.f4798b;
        int iD = d1.d(iC, 31, this.c);
        androidx.compose.ui.text.style.o oVar = this.f12364d;
        int iHashCode = (iD + (oVar != null ? oVar.hashCode() : 0)) * 31;
        p pVar = this.f12365e;
        int iHashCode2 = (iHashCode + (pVar != null ? pVar.hashCode() : 0)) * 31;
        androidx.compose.ui.text.style.g gVar = this.f12366f;
        int iC2 = androidx.compose.foundation.text.o.c(this.f12368h, androidx.compose.foundation.text.o.c(this.f12367g, (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31, 31), 31);
        androidx.compose.ui.text.style.p pVar2 = this.f12369i;
        return iC2 + (pVar2 != null ? pVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) androidx.compose.ui.text.style.h.a(this.f12362a)) + ", textDirection=" + ((Object) androidx.compose.ui.text.style.j.a(this.f12363b)) + ", lineHeight=" + ((Object) T.m.d(this.c)) + ", textIndent=" + this.f12364d + ", platformStyle=" + this.f12365e + ", lineHeightStyle=" + this.f12366f + ", lineBreak=" + ((Object) androidx.compose.ui.text.style.e.a(this.f12367g)) + ", hyphens=" + ((Object) androidx.compose.ui.text.style.d.a(this.f12368h)) + ", textMotion=" + this.f12369i + ')';
    }
}
