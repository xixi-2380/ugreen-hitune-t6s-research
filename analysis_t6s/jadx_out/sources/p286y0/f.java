package p286y0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f39122b;

    public f(long j, long j2) {
        if (j2 == 0) {
            this.f39121a = 0L;
            this.f39122b = 1L;
        } else {
            this.f39121a = j;
            this.f39122b = j2;
        }
    }

    public final String toString() {
        return this.f39121a + "/" + this.f39122b;
    }
}
