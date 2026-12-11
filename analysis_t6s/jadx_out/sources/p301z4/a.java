package p301z4;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f39492b;

    public a(long j, long j2) {
        this.f39491a = j;
        this.f39492b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f39491a == aVar.f39491a && this.f39492b == aVar.f39492b;
    }

    public final int hashCode() {
        return (((int) this.f39491a) * 31) + ((int) this.f39492b);
    }
}
