package P3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4008b;

    public a(int i3, int i10) {
        this.f4007a = i3;
        this.f4008b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f4007a == aVar.f4007a && this.f4008b == aVar.f4008b;
    }

    public final int hashCode() {
        return ((16337 + this.f4007a) * 31) + this.f4008b;
    }
}
