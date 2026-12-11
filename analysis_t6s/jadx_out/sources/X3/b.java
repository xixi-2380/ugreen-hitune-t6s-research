package X3;

import C4.G;
import R3.r;
import R3.t;
import android.util.Pair;
import com.google.android.exoplayer2.AbstractC1137f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f5647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f5648b;
    public final long c;

    public b(long j, long[] jArr, long[] jArr2) {
        this.f5647a = jArr;
        this.f5648b = jArr2;
        this.c = j == -9223372036854775807L ? AbstractC1137f.b(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair a(long j, long[] jArr, long[] jArr2) {
        int iD = G.d(jArr, j, true);
        long j2 = jArr[iD];
        long j3 = jArr2[iD];
        int i3 = iD + 1;
        if (i3 == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j9 = jArr[i3];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j9 == j2 ? 0.0d : (j - j2) / (j9 - j2)) * (jArr2[i3] - j3))) + j3));
    }

    @Override // R3.s
    public final r c(long j) {
        Pair pairA = a(AbstractC1137f.c(G.h(j, 0L, this.c)), this.f5648b, this.f5647a);
        t tVar = new t(AbstractC1137f.b(((Long) pairA.first).longValue()), ((Long) pairA.second).longValue());
        return new r(tVar, tVar);
    }

    @Override // X3.e
    public final long d() {
        return -1L;
    }

    @Override // R3.s
    public final boolean e() {
        return true;
    }

    @Override // X3.e
    public final long f(long j) {
        return AbstractC1137f.b(((Long) a(j, this.f5647a, this.f5648b).second).longValue());
    }

    @Override // R3.s
    public final long i() {
        return this.c;
    }
}
