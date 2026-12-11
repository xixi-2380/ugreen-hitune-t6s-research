package R3;

import C4.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4445b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4446d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4450h;

    public b(long j, long j2, long j3, long j9, long j10, long j11) {
        this.f4444a = j;
        this.f4445b = j2;
        this.f4447e = j3;
        this.f4448f = j9;
        this.f4449g = j10;
        this.c = j11;
        this.f4450h = a(j2, 0L, j3, j9, j10, j11);
    }

    public static long a(long j, long j2, long j3, long j9, long j10, long j11) {
        if (j9 + 1 >= j10 || j2 + 1 >= j3) {
            return j9;
        }
        long j12 = (long) ((j - j2) * ((j10 - j9) / (j3 - j2)));
        return G.h(((j12 + j9) - j11) - (j12 / 20), j9, j10 - 1);
    }
}
