package R3;

import C4.AbstractC0166a;
import C4.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class n implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4470a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4471b;
    public final Object c;

    public n(o oVar, long j) {
        this.c = oVar;
        this.f4471b = j;
    }

    @Override // R3.s
    public final r c(long j) {
        switch (this.f4470a) {
            case 0:
                o oVar = (o) this.c;
                AbstractC0166a.j(oVar.k);
                A3.a aVar = oVar.k;
                long[] jArr = (long[]) aVar.f49b;
                long[] jArr2 = (long[]) aVar.c;
                int iD = G.d(jArr, G.h((((long) oVar.f4475e) * j) / 1000000, 0L, oVar.j - 1), false);
                long j2 = iD == -1 ? 0L : jArr[iD];
                long j3 = iD != -1 ? jArr2[iD] : 0L;
                int i3 = oVar.f4475e;
                long j9 = (j2 * 1000000) / ((long) i3);
                long j10 = this.f4471b;
                t tVar = new t(j9, j3 + j10);
                if (j9 == j || iD == jArr.length - 1) {
                    return new r(tVar, tVar);
                }
                int i10 = iD + 1;
                return new r(tVar, new t((jArr[i10] * 1000000) / ((long) i3), j10 + jArr2[i10]));
            default:
                return (r) this.c;
        }
    }

    @Override // R3.s
    public final boolean e() {
        switch (this.f4470a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // R3.s
    public final long i() {
        switch (this.f4470a) {
            case 0:
                return ((o) this.c).c();
            default:
                return this.f4471b;
        }
    }

    public n(long j) {
        this(j, 0L);
    }

    public n(long j, long j2) {
        this.f4471b = j;
        t tVar = j2 == 0 ? t.c : new t(0L, j2);
        this.c = new r(tVar, tVar);
    }
}
