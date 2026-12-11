package p030c4;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13984b;
    public long c;

    public synchronized long a() {
        return this.f13984b;
    }

    public synchronized void b(long j, long j2) {
        if (this.f13983a) {
            this.f13984b += j;
            this.c += j2;
        }
    }
}
