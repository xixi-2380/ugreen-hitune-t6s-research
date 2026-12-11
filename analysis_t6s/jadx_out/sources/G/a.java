package G;

import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T.b f2089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutDirection f2090b;
    public InterfaceC0735s c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2091d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f2089a, aVar.f2089a) && this.f2090b == aVar.f2090b && kotlin.jvm.internal.h.b(this.c, aVar.c) && F.f.a(this.f2091d, aVar.f2091d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.f2090b.hashCode() + (this.f2089a.hashCode() * 31)) * 31)) * 31;
        long j = this.f2091d;
        int i3 = F.f.f1566d;
        return Long.hashCode(j) + iHashCode;
    }

    public final String toString() {
        return "DrawParams(density=" + this.f2089a + ", layoutDirection=" + this.f2090b + ", canvas=" + this.c + ", size=" + ((Object) F.f.f(this.f2091d)) + ')';
    }
}
