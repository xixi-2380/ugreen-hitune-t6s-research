package com.google.android.exoplayer2;

/* JADX INFO: renamed from: com.google.android.exoplayer2.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1138g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20786b;
    public long c = -9223372036854775807L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f20787d = -9223372036854775807L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f20789f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f20790g = -9223372036854775807L;
    public float j = 0.97f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f20792i = 1.03f;
    public float k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f20793l = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f20788e = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f20791h = -9223372036854775807L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f20794m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f20795n = -9223372036854775807L;

    public C1138g(long j, long j2) {
        this.f20785a = j;
        this.f20786b = j2;
    }

    public final void a() {
        long j = this.c;
        if (j != -9223372036854775807L) {
            long j2 = this.f20787d;
            if (j2 != -9223372036854775807L) {
                j = j2;
            }
            long j3 = this.f20789f;
            if (j3 != -9223372036854775807L && j < j3) {
                j = j3;
            }
            long j9 = this.f20790g;
            if (j9 != -9223372036854775807L && j > j9) {
                j = j9;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.f20788e == j) {
            return;
        }
        this.f20788e = j;
        this.f20791h = j;
        this.f20794m = -9223372036854775807L;
        this.f20795n = -9223372036854775807L;
        this.f20793l = -9223372036854775807L;
    }
}
