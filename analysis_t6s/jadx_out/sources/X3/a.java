package X3;

import C4.G;
import R3.r;
import R3.s;
import R3.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements e, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5643b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5646f;

    public a(int i3, int i10, long j, long j2) {
        this.f5642a = j;
        this.f5643b = j2;
        this.c = i10 == -1 ? 1 : i10;
        this.f5645e = i3;
        if (j == -1) {
            this.f5644d = -1L;
            this.f5646f = -9223372036854775807L;
        } else {
            long j3 = j - j2;
            this.f5644d = j3;
            this.f5646f = (Math.max(0L, j3) * 8000000) / ((long) i3);
        }
    }

    @Override // R3.s
    public final r c(long j) {
        long j2 = this.f5644d;
        long j3 = this.f5643b;
        if (j2 == -1) {
            t tVar = new t(0L, j3);
            return new r(tVar, tVar);
        }
        int i3 = this.f5645e;
        long j9 = this.c;
        long jH = G.h((((((long) i3) * j) / 8000000) / j9) * j9, 0L, j2 - j9) + j3;
        long jMax = (Math.max(0L, jH - j3) * 8000000) / ((long) i3);
        t tVar2 = new t(jMax, jH);
        if (jMax < j) {
            long j10 = jH + j9;
            if (j10 < this.f5642a) {
                return new r(tVar2, new t((Math.max(0L, j10 - j3) * 8000000) / ((long) i3), j10));
            }
        }
        return new r(tVar2, tVar2);
    }

    @Override // X3.e
    public final long d() {
        return -1L;
    }

    @Override // R3.s
    public final boolean e() {
        return this.f5644d != -1;
    }

    @Override // X3.e
    public final long f(long j) {
        return (Math.max(0L, j - this.f5643b) * 8000000) / ((long) this.f5645e);
    }

    @Override // R3.s
    public final long i() {
        return this.f5646f;
    }
}
