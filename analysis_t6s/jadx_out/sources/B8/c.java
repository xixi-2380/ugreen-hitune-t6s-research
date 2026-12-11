package B8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f357b;
    public final int c;

    public c(boolean z10, int i3, int i10) {
        this.f356a = z10;
        this.f357b = i3;
        this.c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f356a == cVar.f356a && this.f357b == cVar.f357b && this.c == cVar.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final int hashCode() {
        boolean z10 = this.f356a;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return Integer.hashCode(this.c) + G2.a.a(this.f357b, r3 * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FcBatteryStatus(isCharging=");
        sb2.append(this.f356a);
        sb2.append(", batteryCount=");
        sb2.append(this.f357b);
        sb2.append(", percentage=");
        return D0.c.m(sb2, this.c, ')');
    }
}
