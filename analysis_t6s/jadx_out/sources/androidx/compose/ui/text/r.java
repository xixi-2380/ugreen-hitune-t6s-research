package androidx.compose.ui.text;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f12399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f12400b;

    public r(q qVar, p pVar) {
        this.f12399a = qVar;
        this.f12400b = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.h.b(this.f12400b, rVar.f12400b) && kotlin.jvm.internal.h.b(this.f12399a, rVar.f12399a);
    }

    public final int hashCode() {
        q qVar = this.f12399a;
        int iHashCode = (qVar != null ? qVar.hashCode() : 0) * 31;
        p pVar = this.f12400b;
        return iHashCode + (pVar != null ? pVar.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f12399a + ", paragraphSyle=" + this.f12400b + ')';
    }
}
