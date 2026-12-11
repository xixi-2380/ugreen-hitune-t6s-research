package Z3;

import C4.AbstractC0166a;
import C4.G;
import R3.s;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f6501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6502b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f6503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f6508i;
    public long j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6509l;

    public b(j jVar, long j, long j2, long j3, long j9, boolean z10) {
        AbstractC0166a.e(j >= 0 && j2 > j);
        this.f6503d = jVar;
        this.f6502b = j;
        this.c = j2;
        if (j3 == j2 - j || z10) {
            this.f6505f = j9;
            this.f6504e = 4;
        } else {
            this.f6504e = 0;
        }
        this.f6501a = new g();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    @Override // Z3.h
    public final long c(R3.k kVar) throws IOException {
        long j;
        long j2;
        long jH;
        int i3 = this.f6504e;
        long j3 = this.c;
        g gVar = this.f6501a;
        if (i3 == 0) {
            j = 0;
            long position = kVar.getPosition();
            this.f6506g = position;
            this.f6504e = 1;
            long j9 = j3 - 65307;
            if (j9 > position) {
                return j9;
            }
        } else if (i3 != 1) {
            if (i3 == 2) {
                if (this.f6508i == this.j) {
                    jH = -1;
                } else {
                    long position2 = kVar.getPosition();
                    if (gVar.b(kVar, this.j)) {
                        gVar.a(kVar, false);
                        kVar.f();
                        long j10 = this.f6507h;
                        long j11 = gVar.f6522b;
                        long j12 = j10 - j11;
                        j2 = 2;
                        int i10 = gVar.f6523d + gVar.f6524e;
                        if (0 > j12 || j12 >= 72000) {
                            if (j12 < 0) {
                                this.j = position2;
                                this.f6509l = j11;
                            } else {
                                this.f6508i = kVar.getPosition() + ((long) i10);
                                this.k = gVar.f6522b;
                            }
                            long j13 = this.j;
                            long j14 = this.f6508i;
                            if (j13 - j14 < 100000) {
                                this.j = j14;
                                jH = j14;
                            } else {
                                long position3 = kVar.getPosition() - (((long) i10) * (j12 <= 0 ? 2L : 1L));
                                long j15 = this.j;
                                long j16 = this.f6508i;
                                jH = G.h((((j15 - j16) * j12) / (this.f6509l - this.k)) + position3, j16, j15 - 1);
                            }
                        } else {
                            jH = -1;
                        }
                    } else {
                        jH = this.f6508i;
                        if (jH == position2) {
                            throw new IOException("No ogg page can be found.");
                        }
                    }
                    if (jH != -1) {
                        return jH;
                    }
                    this.f6504e = 3;
                }
                j2 = 2;
                if (jH != -1) {
                    return jH;
                }
                this.f6504e = 3;
            } else {
                if (i3 != 3) {
                    if (i3 == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                j2 = 2;
            }
            while (true) {
                gVar.b(kVar, -1L);
                gVar.a(kVar, false);
                if (gVar.f6522b > this.f6507h) {
                    kVar.f();
                    this.f6504e = 4;
                    return -(this.k + j2);
                }
                kVar.m(gVar.f6523d + gVar.f6524e);
                this.f6508i = kVar.getPosition();
                this.k = gVar.f6522b;
            }
        } else {
            j = 0;
        }
        gVar.f6521a = 0;
        gVar.f6522b = j;
        gVar.c = 0;
        gVar.f6523d = 0;
        gVar.f6524e = 0;
        if (!gVar.b(kVar, -1L)) {
            throw new EOFException();
        }
        gVar.a(kVar, false);
        kVar.m(gVar.f6523d + gVar.f6524e);
        long j17 = gVar.f6522b;
        while ((gVar.f6521a & 4) != 4 && gVar.b(kVar, -1L) && kVar.getPosition() < j3 && gVar.a(kVar, true)) {
            try {
                kVar.m(gVar.f6523d + gVar.f6524e);
                j17 = gVar.f6522b;
            } catch (EOFException unused) {
            }
        }
        this.f6505f = j17;
        this.f6504e = 4;
        return this.f6506g;
    }

    @Override // Z3.h
    public final s e() {
        if (this.f6505f != 0) {
            return new a(this);
        }
        return null;
    }

    @Override // Z3.h
    public final void f(long j) {
        this.f6507h = G.h(j, 0L, this.f6505f - 1);
        this.f6504e = 2;
        this.f6508i = this.f6502b;
        this.j = this.c;
        this.k = 0L;
        this.f6509l = this.f6505f;
    }
}
