package V7;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5352b;

    public b(int i3, boolean z10) {
        this.f5351a = i3;
        this.f5352b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5351a == bVar.f5351a && this.f5352b == bVar.f5352b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5352b) + (Integer.hashCode(this.f5351a) * 31);
    }

    public final String toString() {
        return "CacheKey(fontSize=" + this.f5351a + ", isTitleEmpty=" + this.f5352b + ")";
    }
}
