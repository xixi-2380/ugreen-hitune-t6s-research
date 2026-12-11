package p140kb;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f33812b;

    public c(boolean z10, double d10) {
        this.f33811a = z10;
        this.f33812b = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f33811a == cVar.f33811a && Double.compare(this.f33812b, cVar.f33812b) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        boolean z10 = this.f33811a;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return Double.hashCode(this.f33812b) + (r3 * 31);
    }

    public final String toString() {
        return "DenoiserModuleState(isEnabled=" + this.f33811a + ", intensity=" + this.f33812b + ')';
    }
}
