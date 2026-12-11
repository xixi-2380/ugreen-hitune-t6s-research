package Z3;

import C4.AbstractC0166a;
import C4.G;
import R3.n;
import R3.o;
import R3.s;
import androidx.compose.animation.core.AbstractC0385m;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.c0;
import androidx.compose.animation.core.e0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements h, c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6511b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6512d;

    @Override // androidx.compose.animation.core.c0
    public boolean a() {
        return true;
    }

    @Override // androidx.compose.animation.core.c0
    public long b(AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return Long.MAX_VALUE;
    }

    @Override // Z3.h
    public long c(R3.k kVar) {
        long j = this.f6511b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.f6511b = -1L;
        return j2;
    }

    public long d(long j) {
        long j2 = this.f6511b;
        if (j + j2 <= 0) {
            return 0L;
        }
        long j3 = j + j2;
        long j9 = this.f6510a;
        long j10 = j3 / j9;
        return (((RepeatMode) this.f6512d) == RepeatMode.Restart || j10 % ((long) 2) == 0) ? j3 - (j10 * j9) : ((j10 + 1) * j9) - j3;
    }

    @Override // Z3.h
    public s e() {
        AbstractC0166a.i(this.f6510a != -1);
        return new n((o) this.c, this.f6510a);
    }

    @Override // Z3.h
    public void f(long j) {
        long[] jArr = (long[]) ((A3.a) this.f6512d).f49b;
        this.f6511b = jArr[G.d(jArr, j, true)];
    }

    public AbstractC0385m g(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        long j2 = this.f6511b;
        long j3 = j + j2;
        long j9 = this.f6510a;
        return j3 > j9 ? ((e0) this.c).r(j9 - j2, abstractC0385m, abstractC0385m3, abstractC0385m2) : abstractC0385m2;
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m r(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return ((e0) this.c).r(d(j), abstractC0385m, abstractC0385m2, g(j, abstractC0385m, abstractC0385m3, abstractC0385m2));
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m w(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return ((e0) this.c).w(d(j), abstractC0385m, abstractC0385m2, g(j, abstractC0385m, abstractC0385m3, abstractC0385m2));
    }
}
