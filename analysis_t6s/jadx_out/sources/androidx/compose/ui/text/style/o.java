package androidx.compose.ui.text.style;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static final o c = new o(G2.a.w(0), G2.a.w(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12422b;

    public o(long j, long j2) {
        this.f12421a = j;
        this.f12422b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return T.m.a(this.f12421a, oVar.f12421a) && T.m.a(this.f12422b, oVar.f12422b);
    }

    public final int hashCode() {
        T.n[] nVarArr = T.m.f4798b;
        return Long.hashCode(this.f12422b) + (Long.hashCode(this.f12421a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) T.m.d(this.f12421a)) + ", restLine=" + ((Object) T.m.d(this.f12422b)) + ')';
    }
}
