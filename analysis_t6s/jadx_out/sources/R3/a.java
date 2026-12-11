package R3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4440b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4443f;

    public a(c cVar, long j, long j2, long j3, long j9, long j10) {
        this.f4439a = cVar;
        this.f4440b = j;
        this.c = j2;
        this.f4441d = j3;
        this.f4442e = j9;
        this.f4443f = j10;
    }

    @Override // R3.s
    public final r c(long j) {
        t tVar = new t(j, b.a(this.f4439a.c(j), 0L, this.c, this.f4441d, this.f4442e, this.f4443f));
        return new r(tVar, tVar);
    }

    @Override // R3.s
    public final boolean e() {
        return true;
    }

    @Override // R3.s
    public final long i() {
        return this.f4440b;
    }
}
