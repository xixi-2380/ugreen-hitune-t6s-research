package N3;

import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3717b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f3721g;

    public z(p208q5.b bVar, int i3, int i10, int i11) throws NotFoundException {
        this.f3721g = bVar;
        int i12 = bVar.f37402b;
        this.f3716a = i12;
        int i13 = bVar.f37401a;
        this.f3717b = i13;
        int i14 = i3 / 2;
        int i15 = i10 - i14;
        this.c = i15;
        int i16 = i10 + i14;
        this.f3718d = i16;
        int i17 = i11 - i14;
        this.f3720f = i17;
        int i18 = i11 + i14;
        this.f3719e = i18;
        if (i17 < 0 || i15 < 0 || i18 >= i12 || i16 >= i13) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public boolean a(int i3, int i10, int i11, boolean z10) {
        p208q5.b bVar = (p208q5.b) this.f3721g;
        if (z10) {
            while (i3 <= i10) {
                if (bVar.c(i3, i11)) {
                    return true;
                }
                i3++;
            }
            return false;
        }
        while (i3 <= i10) {
            if (bVar.c(i11, i3)) {
                return true;
            }
            i3++;
        }
        return false;
    }

    public com.google.zxing.g[] b() throws NotFoundException {
        int i3 = this.f3716a;
        int i10 = this.f3717b;
        int i11 = this.c;
        int i12 = this.f3718d;
        int i13 = this.f3720f;
        int i14 = this.f3719e;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = true;
        while (z15) {
            boolean z16 = false;
            boolean zA = true;
            while (true) {
                if ((!zA && z11) || i12 >= i10) {
                    break;
                }
                zA = a(i13, i14, i12, false);
                if (zA) {
                    i12++;
                    z11 = true;
                    z16 = true;
                } else if (!z11) {
                    i12++;
                }
            }
            if (i12 < i10) {
                boolean zA2 = true;
                while (true) {
                    if ((!zA2 && z12) || i14 >= i3) {
                        break;
                    }
                    zA2 = a(i11, i12, i14, true);
                    if (zA2) {
                        i14++;
                        z12 = true;
                        z16 = true;
                    } else if (!z12) {
                        i14++;
                    }
                }
                if (i14 < i3) {
                    boolean zA3 = true;
                    while (true) {
                        if ((!zA3 && z13) || i11 < 0) {
                            break;
                        }
                        zA3 = a(i13, i14, i11, false);
                        if (zA3) {
                            i11--;
                            z13 = true;
                            z16 = true;
                        } else if (!z13) {
                            i11--;
                        }
                    }
                    if (i11 >= 0) {
                        z15 = z16;
                        boolean zA4 = true;
                        while (true) {
                            if ((!zA4 && z14) || i13 < 0) {
                                break;
                            }
                            zA4 = a(i11, i12, i13, true);
                            if (zA4) {
                                i13--;
                                z15 = true;
                                z14 = true;
                            } else if (!z14) {
                                i13--;
                            }
                        }
                        if (i13 < 0) {
                        }
                    }
                }
            }
            z10 = true;
            break;
        }
        if (z10) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i15 = i12 - i11;
        com.google.zxing.g gVarC = null;
        com.google.zxing.g gVarC2 = null;
        for (int i16 = 1; gVarC2 == null && i16 < i15; i16++) {
            gVarC2 = c(i11, i14 - i16, i11 + i16, i14);
        }
        if (gVarC2 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        com.google.zxing.g gVarC3 = null;
        for (int i17 = 1; gVarC3 == null && i17 < i15; i17++) {
            gVarC3 = c(i11, i13 + i17, i11 + i17, i13);
        }
        if (gVarC3 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        com.google.zxing.g gVarC4 = null;
        for (int i18 = 1; gVarC4 == null && i18 < i15; i18++) {
            gVarC4 = c(i12, i13 + i18, i12 - i18, i13);
        }
        if (gVarC4 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        for (int i19 = 1; gVarC == null && i19 < i15; i19++) {
            gVarC = c(i12, i14 - i19, i12 - i19, i14);
        }
        if (gVarC == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float f10 = gVarC.f22156a;
        float f11 = gVarC.f22157b;
        float f12 = gVarC2.f22156a;
        float f13 = gVarC2.f22157b;
        float f14 = gVarC4.f22156a;
        float f15 = gVarC4.f22157b;
        float f16 = gVarC3.f22156a;
        float f17 = gVarC3.f22157b;
        return f10 < ((float) i10) / 2.0f ? new com.google.zxing.g[]{new com.google.zxing.g(f16 - 1.0f, f17 + 1.0f), new com.google.zxing.g(f12 + 1.0f, f13 + 1.0f), new com.google.zxing.g(f14 - 1.0f, f15 - 1.0f), new com.google.zxing.g(f10 + 1.0f, f11 - 1.0f)} : new com.google.zxing.g[]{new com.google.zxing.g(f16 + 1.0f, f17 + 1.0f), new com.google.zxing.g(f12 + 1.0f, f13 - 1.0f), new com.google.zxing.g(f14 - 1.0f, f15 + 1.0f), new com.google.zxing.g(f10 - 1.0f, f11 - 1.0f)};
    }

    public com.google.zxing.g c(float f10, float f11, float f12, float f13) {
        int iR = ve.a.R(ve.a.v(f10, f11, f12, f13));
        float f14 = iR;
        float f15 = (f12 - f10) / f14;
        float f16 = (f13 - f11) / f14;
        for (int i3 = 0; i3 < iR; i3++) {
            float f17 = i3;
            int iR2 = ve.a.R((f17 * f15) + f10);
            int iR3 = ve.a.R((f17 * f16) + f11);
            if (((p208q5.b) this.f3721g).c(iR2, iR3)) {
                return new com.google.zxing.g(iR2, iR3);
            }
        }
        return null;
    }

    public boolean d(int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        if ((i3 & (-2097152)) != -2097152 || (i10 = (i3 >>> 19) & 3) == 1 || (i11 = (i3 >>> 17) & 3) == 0 || (i12 = (i3 >>> 12) & 15) == 0 || i12 == 15 || (i13 = (i3 >>> 10) & 3) == 3) {
            return false;
        }
        this.f3716a = i10;
        this.f3721g = AbstractC0236a.f3572m[3 - i11];
        int i14 = AbstractC0236a.f3573n[i13];
        this.c = i14;
        if (i10 == 2) {
            this.c = i14 / 2;
        } else if (i10 == 0) {
            this.c = i14 / 4;
        }
        int i15 = (i3 >>> 9) & 1;
        int i16 = 1152;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalArgumentException();
                }
                i16 = 384;
            }
        } else if (i10 != 3) {
            i16 = 576;
        }
        this.f3720f = i16;
        if (i11 == 3) {
            int i17 = i10 == 3 ? AbstractC0236a.f3574o[i12 - 1] : AbstractC0236a.f3575p[i12 - 1];
            this.f3719e = i17;
            this.f3717b = (((i17 * 12) / this.c) + i15) * 4;
        } else {
            if (i10 == 3) {
                int i18 = i11 == 2 ? AbstractC0236a.f3576q[i12 - 1] : AbstractC0236a.f3577r[i12 - 1];
                this.f3719e = i18;
                this.f3717b = ((i18 * 144) / this.c) + i15;
            } else {
                int i19 = AbstractC0236a.f3578s[i12 - 1];
                this.f3719e = i19;
                this.f3717b = (((i11 == 1 ? 72 : 144) * i19) / this.c) + i15;
            }
        }
        this.f3718d = ((i3 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }

    public z(p208q5.b bVar) {
        this(bVar, 10, bVar.f37401a / 2, bVar.f37402b / 2);
    }
}
