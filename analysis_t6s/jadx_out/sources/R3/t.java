package R3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class t {
    public static final t c = new t(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4489b;

    public t(long j, long j2) {
        this.f4488a = j;
        this.f4489b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            t tVar = (t) obj;
            if (this.f4488a == tVar.f4488a && this.f4489b == tVar.f4489b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f4488a) * 31) + ((int) this.f4489b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append("[timeUs=");
        sb2.append(this.f4488a);
        sb2.append(", position=");
        return D0.c.n(sb2, "]", this.f4489b);
    }
}
