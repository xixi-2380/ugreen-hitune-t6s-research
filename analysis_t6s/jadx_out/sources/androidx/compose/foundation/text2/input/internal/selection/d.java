package androidx.compose.foundation.text2.input.internal.selection;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.text.style.ResolvedTextDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f9643e = new d(false, F.c.f1551d, ResolvedTextDirection.Ltr, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9645b;
    public final ResolvedTextDirection c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9646d;

    public d(boolean z10, long j, ResolvedTextDirection resolvedTextDirection, boolean z11) {
        this.f9644a = z10;
        this.f9645b = j;
        this.c = resolvedTextDirection;
        this.f9646d = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f9644a == dVar.f9644a && F.c.b(this.f9645b, dVar.f9645b) && this.c == dVar.c && this.f9646d == dVar.f9646d;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f9644a) * 31;
        int i3 = F.c.f1552e;
        return Boolean.hashCode(this.f9646d) + ((this.c.hashCode() + d1.d(iHashCode, 31, this.f9645b)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextFieldHandleState(visible=");
        sb2.append(this.f9644a);
        sb2.append(", position=");
        sb2.append((Object) F.c.i(this.f9645b));
        sb2.append(", direction=");
        sb2.append(this.c);
        sb2.append(", handlesCrossed=");
        return d1.u(sb2, this.f9646d, ')');
    }
}
