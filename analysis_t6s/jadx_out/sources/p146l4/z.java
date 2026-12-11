package p146l4;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35634b;

    public z(int i3, boolean z10) {
        this.f35633a = i3;
        this.f35634b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z.class != obj.getClass()) {
            return false;
        }
        z zVar = (z) obj;
        return this.f35633a == zVar.f35633a && this.f35634b == zVar.f35634b;
    }

    public final int hashCode() {
        return (this.f35633a * 31) + (this.f35634b ? 1 : 0);
    }
}
