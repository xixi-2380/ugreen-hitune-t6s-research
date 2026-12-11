package p003a4;

import C4.AbstractC0166a;
import C4.E;
import C4.v;
import C4.w;
import R3.l;
import android.util.Log;
import androidx.media3.common.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class u implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f7312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f7313b = new v(new byte[10], 10);
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E f7315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7319i;
    public int j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7320l;

    public u(g gVar) {
        this.f7312a = gVar;
    }

    @Override // p003a4.E
    public final void a() {
        this.c = 0;
        this.f7314d = 0;
        this.f7318h = false;
        this.f7312a.a();
    }

    @Override // p003a4.E
    public final void b(int i3, w wVar) {
        int i10;
        int i11;
        int i12;
        AbstractC0166a.j(this.f7315e);
        int i13 = i3 & 1;
        g gVar = this.f7312a;
        int i14 = 2;
        int i15 = 0;
        if (i13 != 0) {
            int i16 = this.c;
            if (i16 != 0 && i16 != 1) {
                if (i16 == 2) {
                    Log.w("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i16 != 3) {
                        throw new IllegalStateException();
                    }
                    int i17 = this.j;
                    if (i17 != -1) {
                        StringBuilder sb2 = new StringBuilder(59);
                        sb2.append("Unexpected start indicator: expected ");
                        sb2.append(i17);
                        sb2.append(" more bytes");
                        Log.w("PesReader", sb2.toString());
                    }
                    gVar.d();
                }
            }
            this.c = 1;
            this.f7314d = 0;
        }
        int i18 = i3;
        while (wVar.b() > 0) {
            int i19 = this.c;
            if (i19 != 0) {
                v vVar = this.f7313b;
                if (i19 != 1) {
                    if (i19 == i14) {
                        if (d(wVar, vVar.f642b, Math.min(10, this.f7319i)) && d(wVar, null, this.f7319i)) {
                            vVar.n(i15);
                            this.f7320l = -9223372036854775807L;
                            if (this.f7316f) {
                                vVar.q(4);
                                long jH = ((long) vVar.h(3)) << 30;
                                vVar.q(1);
                                long jH2 = ((long) (vVar.h(15) << 15)) | jH;
                                vVar.q(1);
                                long jH3 = jH2 | ((long) vVar.h(15));
                                vVar.q(1);
                                if (!this.f7318h && this.f7317g) {
                                    vVar.q(4);
                                    long jH4 = ((long) vVar.h(3)) << 30;
                                    vVar.q(1);
                                    long jH5 = jH4 | ((long) (vVar.h(15) << 15));
                                    vVar.q(1);
                                    long jH6 = jH5 | ((long) vVar.h(15));
                                    vVar.q(1);
                                    this.f7315e.b(jH6);
                                    this.f7318h = true;
                                }
                                this.f7320l = this.f7315e.b(jH3);
                            }
                            i18 |= this.k ? 4 : 0;
                            gVar.e(i18, this.f7320l);
                            this.c = 3;
                            this.f7314d = 0;
                            i15 = 0;
                            i14 = 2;
                        }
                    } else {
                        if (i19 != 3) {
                            throw new IllegalStateException();
                        }
                        int iB = wVar.b();
                        int i20 = this.j;
                        int i21 = i20 == -1 ? i15 : iB - i20;
                        if (i21 > 0) {
                            iB -= i21;
                            wVar.z(wVar.c + iB);
                        }
                        gVar.b(wVar);
                        int i22 = this.j;
                        if (i22 != -1) {
                            int i23 = i22 - iB;
                            this.j = i23;
                            if (i23 == 0) {
                                gVar.d();
                                this.c = 1;
                                this.f7314d = i15;
                            }
                        }
                    }
                    i10 = i14;
                    i11 = i15;
                } else {
                    i11 = i15;
                    if (d(wVar, vVar.f642b, 9)) {
                        vVar.n(i11);
                        int iH = vVar.h(24);
                        if (iH != 1) {
                            d.t(41, iH, "Unexpected start code prefix: ", "PesReader");
                            this.j = -1;
                            i12 = 0;
                            i10 = 2;
                        } else {
                            vVar.q(8);
                            int iH2 = vVar.h(16);
                            vVar.q(5);
                            this.k = vVar.g();
                            i10 = 2;
                            vVar.q(2);
                            this.f7316f = vVar.g();
                            this.f7317g = vVar.g();
                            vVar.q(6);
                            int iH3 = vVar.h(8);
                            this.f7319i = iH3;
                            if (iH2 == 0) {
                                this.j = -1;
                            } else {
                                int i24 = (iH2 - 3) - iH3;
                                this.j = i24;
                                if (i24 < 0) {
                                    d.t(47, i24, "Found negative packet payload size: ", "PesReader");
                                    this.j = -1;
                                }
                            }
                            i12 = 2;
                        }
                        this.c = i12;
                        i11 = 0;
                        this.f7314d = 0;
                    } else {
                        i10 = 2;
                    }
                }
            } else {
                i10 = i14;
                i11 = i15;
                wVar.B(wVar.b());
            }
            i15 = i11;
            i14 = i10;
        }
    }

    @Override // p003a4.E
    public final void c(E e10, l lVar, D d10) {
        this.f7315e = e10;
        this.f7312a.c(lVar, d10);
    }

    public final boolean d(w wVar, byte[] bArr, int i3) {
        int iMin = Math.min(wVar.b(), i3 - this.f7314d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            wVar.B(iMin);
        } else {
            wVar.e(this.f7314d, iMin, bArr);
        }
        int i10 = this.f7314d + iMin;
        this.f7314d = i10;
        return i10 == i3;
    }
}
