package Z2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f6497d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6499b;
    public boolean c;

    static {
        j jVar = new j();
        jVar.f6498a = Integer.MAX_VALUE;
        jVar.f6499b = true;
        jVar.c = true;
        f6497d = jVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f6498a == jVar.f6498a && this.f6499b == jVar.f6499b && this.c == jVar.c;
    }

    public final int hashCode() {
        return (this.f6498a ^ (this.f6499b ? 4194304 : 0)) ^ (this.c ? 8388608 : 0);
    }
}
