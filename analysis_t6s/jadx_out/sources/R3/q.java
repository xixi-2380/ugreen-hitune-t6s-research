package R3;

import C4.AbstractC0166a;
import C4.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f4483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f4484b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4485d;

    public q(long j, long[] jArr, long[] jArr2) {
        AbstractC0166a.e(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z10 = length > 0;
        this.f4485d = z10;
        if (!z10 || jArr2[0] <= 0) {
            this.f4483a = jArr;
            this.f4484b = jArr2;
        } else {
            int i3 = length + 1;
            long[] jArr3 = new long[i3];
            this.f4483a = jArr3;
            long[] jArr4 = new long[i3];
            this.f4484b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.c = j;
    }

    @Override // R3.s
    public final r c(long j) {
        if (!this.f4485d) {
            t tVar = t.c;
            return new r(tVar, tVar);
        }
        long[] jArr = this.f4484b;
        int iD = G.d(jArr, j, true);
        long j2 = jArr[iD];
        long[] jArr2 = this.f4483a;
        t tVar2 = new t(j2, jArr2[iD]);
        if (j2 == j || iD == jArr.length - 1) {
            return new r(tVar2, tVar2);
        }
        int i3 = iD + 1;
        return new r(tVar2, new t(jArr[i3], jArr2[i3]));
    }

    @Override // R3.s
    public final boolean e() {
        return this.f4485d;
    }

    @Override // R3.s
    public final long i() {
        return this.c;
    }
}
