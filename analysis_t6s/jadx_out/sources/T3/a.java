package T3;

import C4.AbstractC0166a;
import R3.c;
import R3.d;
import R3.e;
import R3.k;
import R3.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R3.a f4818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f4819b;
    public R3.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4820d;

    public a(c cVar, e eVar, long j, long j2, long j3, long j9, long j10, int i3) {
        this.f4819b = eVar;
        this.f4820d = i3;
        this.f4818a = new R3.a(cVar, j, j2, j3, j9, j10);
    }

    public static int a(int i3, byte[] bArr) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }

    public static int c(k kVar, long j, m mVar) {
        if (j == kVar.getPosition()) {
            return 0;
        }
        mVar.f4469a = j;
        return 1;
    }

    public final int b(k kVar, m mVar) {
        while (true) {
            R3.b bVar = this.c;
            AbstractC0166a.j(bVar);
            long j = bVar.f4448f;
            long j2 = bVar.f4449g;
            long j3 = bVar.f4450h;
            long j9 = j2 - j;
            long j10 = this.f4820d;
            e eVar = this.f4819b;
            if (j9 <= j10) {
                this.c = null;
                eVar.p();
                return c(kVar, j, mVar);
            }
            long position = j3 - kVar.getPosition();
            if (position < 0 || position > 262144) {
                return c(kVar, j3, mVar);
            }
            kVar.m((int) position);
            kVar.f();
            d dVarJ = eVar.j(kVar, bVar.f4445b);
            int i3 = dVarJ.f4452a;
            long j11 = dVarJ.f4453b;
            long j12 = dVarJ.c;
            if (i3 == -3) {
                this.c = null;
                eVar.p();
                return c(kVar, j3, mVar);
            }
            if (i3 == -2) {
                bVar.f4446d = j11;
                bVar.f4448f = j12;
                bVar.f4450h = R3.b.a(bVar.f4445b, j11, bVar.f4447e, j12, bVar.f4449g, bVar.c);
            } else {
                if (i3 != -1) {
                    if (i3 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long position2 = j12 - kVar.getPosition();
                    if (position2 >= 0 && position2 <= 262144) {
                        kVar.m((int) position2);
                    }
                    this.c = null;
                    eVar.p();
                    return c(kVar, j12, mVar);
                }
                bVar.f4447e = j11;
                bVar.f4449g = j12;
                bVar.f4450h = R3.b.a(bVar.f4445b, bVar.f4446d, j11, bVar.f4448f, j12, bVar.c);
            }
        }
    }

    public final void d(long j) {
        R3.b bVar = this.c;
        if (bVar == null || bVar.f4444a != j) {
            R3.a aVar = this.f4818a;
            this.c = new R3.b(j, aVar.f4439a.c(j), aVar.c, aVar.f4441d, aVar.f4442e, aVar.f4443f);
        }
    }
}
