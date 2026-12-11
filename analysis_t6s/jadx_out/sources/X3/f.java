package X3;

import C4.G;
import R3.r;
import R3.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f5661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f5662b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5663d;

    public f(long[] jArr, long[] jArr2, long j, long j2) {
        this.f5661a = jArr;
        this.f5662b = jArr2;
        this.c = j;
        this.f5663d = j2;
    }

    @Override // R3.s
    public final r c(long j) {
        long[] jArr = this.f5661a;
        int iD = G.d(jArr, j, true);
        long j2 = jArr[iD];
        long[] jArr2 = this.f5662b;
        t tVar = new t(j2, jArr2[iD]);
        if (j2 >= j || iD == jArr.length - 1) {
            return new r(tVar, tVar);
        }
        int i3 = iD + 1;
        return new r(tVar, new t(jArr[i3], jArr2[i3]));
    }

    @Override // X3.e
    public final long d() {
        return this.f5663d;
    }

    @Override // R3.s
    public final boolean e() {
        return true;
    }

    @Override // X3.e
    public final long f(long j) {
        return this.f5661a[G.d(this.f5662b, j, true)];
    }

    @Override // R3.s
    public final long i() {
        return this.c;
    }
}
