package X3;

import C4.AbstractC0166a;
import C4.G;
import R3.r;
import R3.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5665b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f5668f;

    public g(long j, int i3, long j2, long j3, long[] jArr) {
        this.f5664a = j;
        this.f5665b = i3;
        this.c = j2;
        this.f5668f = jArr;
        this.f5666d = j3;
        this.f5667e = j3 != -1 ? j + j3 : -1L;
    }

    @Override // R3.s
    public final r c(long j) {
        double d10;
        double d11;
        boolean zE = e();
        int i3 = this.f5665b;
        long j2 = this.f5664a;
        if (!zE) {
            t tVar = new t(0L, j2 + ((long) i3));
            return new r(tVar, tVar);
        }
        long jH = G.h(j, 0L, this.c);
        double d12 = (jH * 100.0d) / this.c;
        double d13 = 0.0d;
        if (d12 <= 0.0d) {
            d10 = 256.0d;
        } else if (d12 >= 100.0d) {
            d10 = 256.0d;
            d13 = 256.0d;
        } else {
            int i10 = (int) d12;
            long[] jArr = this.f5668f;
            AbstractC0166a.j(jArr);
            double d14 = jArr[i10];
            if (i10 == 99) {
                d10 = 256.0d;
                d11 = 256.0d;
            } else {
                d10 = 256.0d;
                d11 = jArr[i10 + 1];
            }
            d13 = ((d11 - d14) * (d12 - ((double) i10))) + d14;
        }
        long j3 = this.f5666d;
        t tVar2 = new t(jH, j2 + G.h(Math.round((d13 / d10) * j3), i3, j3 - 1));
        return new r(tVar2, tVar2);
    }

    @Override // X3.e
    public final long d() {
        return this.f5667e;
    }

    @Override // R3.s
    public final boolean e() {
        return this.f5668f != null;
    }

    @Override // X3.e
    public final long f(long j) {
        long j2 = j - this.f5664a;
        if (!e() || j2 <= this.f5665b) {
            return 0L;
        }
        long[] jArr = this.f5668f;
        AbstractC0166a.j(jArr);
        double d10 = (j2 * 256.0d) / this.f5666d;
        int iD = G.d(jArr, (long) d10, true);
        long j3 = this.c;
        long j9 = (((long) iD) * j3) / 100;
        long j10 = jArr[iD];
        int i3 = iD + 1;
        long j11 = (j3 * ((long) i3)) / 100;
        long j12 = iD == 99 ? 256L : jArr[i3];
        return Math.round((j10 == j12 ? 0.0d : (d10 - j10) / (j12 - j10)) * (j11 - j9)) + j9;
    }

    @Override // R3.s
    public final long i() {
        return this.c;
    }
}
