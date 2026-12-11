package p146l4;

import C4.AbstractC0166a;
import C4.G;
import com.google.android.exoplayer2.Z;
import p301z4.b;

/* JADX INFO: renamed from: l4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2139c implements o, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2145i f35566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f35567b;
    public C2138b[] c = new C2138b[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f35568d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f35569e;

    public C2139c(C2145i c2145i, long j) {
        this.f35566a = c2145i;
        this.f35569e = j;
    }

    @Override // p146l4.o
    public final boolean a() {
        return this.f35566a.a();
    }

    @Override // p146l4.o
    public final long b() {
        long jB = this.f35566a.b();
        if (jB != Long.MIN_VALUE) {
            long j = this.f35569e;
            if (j == Long.MIN_VALUE || jB < j) {
                return jB;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p146l4.o
    public final void c(n nVar, long j) {
        this.f35567b = nVar;
        this.f35566a.c(this, j);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // p146l4.o
    public final long d(long j) {
        this.f35568d = -9223372036854775807L;
        boolean z10 = false;
        for (C2138b c2138b : this.c) {
            if (c2138b != null) {
                c2138b.f35565b = false;
            }
        }
        long jD = this.f35566a.d(j);
        if (jD == j) {
            z10 = true;
        } else if (jD >= 0) {
            long j2 = this.f35569e;
            if (j2 == Long.MIN_VALUE || jD <= j2) {
                z10 = true;
            }
        }
        AbstractC0166a.i(z10);
        return jD;
    }

    @Override // p146l4.o
    public final long e(long j, Z z10) {
        if (j == 0) {
            return 0L;
        }
        long jH = G.h(z10.f20719a, 0L, j);
        long j2 = z10.f20720b;
        long j3 = this.f35569e;
        long jH2 = G.h(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        if (jH != z10.f20719a || jH2 != z10.f20720b) {
            z10 = new Z(jH, jH2);
        }
        return this.f35566a.e(j, z10);
    }

    @Override // p146l4.o
    public final long f() {
        if (n()) {
            long j = this.f35568d;
            this.f35568d = -9223372036854775807L;
            long jF = f();
            return jF != -9223372036854775807L ? jF : j;
        }
        long jF2 = this.f35566a.f();
        if (jF2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        AbstractC0166a.i(jF2 >= 0);
        long j2 = this.f35569e;
        AbstractC0166a.i(j2 == Long.MIN_VALUE || jF2 <= j2);
        return jF2;
    }

    @Override // p146l4.o
    public final void g() {
        this.f35566a.g();
    }

    @Override // p146l4.o
    public final void h(long j) {
        this.f35566a.h(j);
    }

    @Override // p146l4.o
    public final boolean i(long j) {
        return this.f35566a.i(j);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    @Override // p146l4.o
    public final long j(b[] bVarArr, boolean[] zArr, H[] hArr, boolean[] zArr2, long j) {
        boolean z10;
        this.c = new C2138b[hArr.length];
        H[] hArr2 = new H[hArr.length];
        int i3 = 0;
        while (true) {
            H h10 = null;
            if (i3 >= hArr.length) {
                break;
            }
            C2138b[] c2138bArr = this.c;
            C2138b c2138b = (C2138b) hArr[i3];
            c2138bArr[i3] = c2138b;
            if (c2138b != null) {
                h10 = c2138b.f35564a;
            }
            hArr2[i3] = h10;
            i3++;
        }
        long j2 = this.f35566a.j(bVarArr, zArr, hArr2, zArr2, j);
        this.f35568d = -9223372036854775807L;
        if (j2 != j) {
            if (j2 >= 0) {
                long j3 = this.f35569e;
                z10 = j3 == Long.MIN_VALUE || j2 <= j3;
            }
        }
        AbstractC0166a.i(z10);
        for (int i10 = 0; i10 < hArr.length; i10++) {
            H h11 = hArr2[i10];
            if (h11 == null) {
                this.c[i10] = null;
            } else {
                C2138b[] c2138bArr2 = this.c;
                C2138b c2138b2 = c2138bArr2[i10];
                if (c2138b2 == null || c2138b2.f35564a != h11) {
                    c2138bArr2[i10] = new C2138b(this, h11);
                }
            }
            hArr[i10] = this.c[i10];
        }
        return j2;
    }

    @Override // p146l4.n
    public final void k(o oVar) {
        n nVar = this.f35567b;
        nVar.getClass();
        nVar.k(this);
    }

    @Override // p146l4.n
    public final void l(o oVar) {
        n nVar = this.f35567b;
        nVar.getClass();
        nVar.l(this);
    }

    @Override // p146l4.o
    public final L m() {
        return this.f35566a.m();
    }

    public final boolean n() {
        return this.f35568d != -9223372036854775807L;
    }

    @Override // p146l4.o
    public final long o() {
        long jO = this.f35566a.o();
        if (jO != Long.MIN_VALUE) {
            long j = this.f35569e;
            if (j == Long.MIN_VALUE || jO < j) {
                return jO;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p146l4.o
    public final void p(long j) {
        this.f35566a.p(j);
    }
}
