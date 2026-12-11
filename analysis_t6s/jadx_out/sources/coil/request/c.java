package coil.request;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil.p039size.g f14357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p228s1.d f14358b;
    public final Boolean c;

    public c(coil.p039size.g gVar, p228s1.d dVar, Boolean bool) {
        this.f14357a = gVar;
        this.f14358b = dVar;
        this.c = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.h.b(this.f14357a, cVar.f14357a) && kotlin.jvm.internal.h.b(this.f14358b, cVar.f14358b) && kotlin.jvm.internal.h.b(this.c, cVar.c);
    }

    public final int hashCode() {
        coil.p039size.g gVar = this.f14357a;
        int iHashCode = (gVar != null ? gVar.hashCode() : 0) * 887503681;
        p228s1.d dVar = this.f14358b;
        int iHashCode2 = (iHashCode + (dVar != null ? dVar.hashCode() : 0)) * 29791;
        Boolean bool = this.c;
        return (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 923521;
    }
}
