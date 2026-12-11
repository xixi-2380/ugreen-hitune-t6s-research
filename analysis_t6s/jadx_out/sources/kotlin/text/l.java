package kotlin.text;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p119ic.i f35026b;

    public l(String str, p119ic.i iVar) {
        this.f35025a = str;
        this.f35026b = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.h.b(this.f35025a, lVar.f35025a) && kotlin.jvm.internal.h.b(this.f35026b, lVar.f35026b);
    }

    public final int hashCode() {
        return this.f35026b.hashCode() + (this.f35025a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f35025a + ", range=" + this.f35026b + ')';
    }
}
