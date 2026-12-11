package L8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.bumptech.glide.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3219e;

    public f(boolean z10, int i3) {
        super(4);
        this.f3218d = z10;
        this.f3219e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f3218d == fVar.f3218d && this.f3219e == fVar.f3219e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        boolean z10 = this.f3218d;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return Integer.hashCode(this.f3219e) + (r3 * 31);
    }

    @Override // com.bumptech.glide.e
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ActiveDisconnect(allowAutoReconnect=");
        sb2.append(this.f3218d);
        sb2.append(", customType=");
        return D0.c.m(sb2, this.f3219e, ')');
    }
}
