package androidx.compose.ui.text;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f12460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f12461b;
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T.b f12465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LayoutDirection f12466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.text.font.j f12467i;
    public final long j;

    public y(f fVar, B b10, List list, int i3, boolean z10, int i10, T.b bVar, LayoutDirection layoutDirection, androidx.compose.ui.text.font.j jVar, long j) {
        this.f12460a = fVar;
        this.f12461b = b10;
        this.c = list;
        this.f12462d = i3;
        this.f12463e = z10;
        this.f12464f = i10;
        this.f12465g = bVar;
        this.f12466h = layoutDirection;
        this.f12467i = jVar;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.h.b(this.f12460a, yVar.f12460a) && kotlin.jvm.internal.h.b(this.f12461b, yVar.f12461b) && kotlin.jvm.internal.h.b(this.c, yVar.c) && this.f12462d == yVar.f12462d && this.f12463e == yVar.f12463e && this.f12464f == yVar.f12464f && kotlin.jvm.internal.h.b(this.f12465g, yVar.f12465g) && this.f12466h == yVar.f12466h && kotlin.jvm.internal.h.b(this.f12467i, yVar.f12467i) && T.a.c(this.j, yVar.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.f12467i.hashCode() + ((this.f12466h.hashCode() + ((this.f12465g.hashCode() + androidx.compose.foundation.text.o.c(this.f12464f, d1.e((androidx.compose.foundation.text.o.e(this.c, (this.f12461b.hashCode() + (this.f12460a.hashCode() * 31)) * 31, 31) + this.f12462d) * 31, 31, this.f12463e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TextLayoutInput(text=");
        sb2.append((Object) this.f12460a);
        sb2.append(", style=");
        sb2.append(this.f12461b);
        sb2.append(", placeholders=");
        sb2.append(this.c);
        sb2.append(", maxLines=");
        sb2.append(this.f12462d);
        sb2.append(", softWrap=");
        sb2.append(this.f12463e);
        sb2.append(", overflow=");
        int i3 = this.f12464f;
        if (i3 == 1) {
            str = "Clip";
        } else if (i3 == 2) {
            str = "Ellipsis";
        } else {
            str = i3 == 3 ? "Visible" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", density=");
        sb2.append(this.f12465g);
        sb2.append(", layoutDirection=");
        sb2.append(this.f12466h);
        sb2.append(", fontFamilyResolver=");
        sb2.append(this.f12467i);
        sb2.append(", constraints=");
        sb2.append((Object) T.a.l(this.j));
        sb2.append(')');
        return sb2.toString();
    }
}
