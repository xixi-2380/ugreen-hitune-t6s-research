package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.C0740x;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0740x f11213r = new C0740x(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f11214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f11216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f11217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f11218h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f11219i;
    public final float[] j;
    public final h k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f11220l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f11221m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final h f11222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Function1 f11223o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final l f11224p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f11225q;

    public o(String str, float[] fArr, q qVar, final p pVar, int i3) {
        h hVar;
        h hVar2;
        double d10 = pVar.f11230f;
        double d11 = pVar.f11231g;
        if (d10 == 0.0d && d11 == 0.0d) {
            final int i10 = 0;
            hVar = new h() { // from class: androidx.compose.ui.graphics.colorspace.n
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double b(double d12) {
                    switch (i10) {
                        case 0:
                            p pVar2 = pVar;
                            double d13 = pVar2.f11227b;
                            double d14 = pVar2.c;
                            double d15 = pVar2.f11228d;
                            return d12 >= pVar2.f11229e * d15 ? (Math.pow(d12, 1.0d / pVar2.f11226a) - d14) / d13 : d12 / d15;
                        case 1:
                            p pVar3 = pVar;
                            double d16 = pVar3.f11227b;
                            double d17 = pVar3.c;
                            double d18 = pVar3.f11228d;
                            return d12 >= pVar3.f11229e * d18 ? (Math.pow(d12 - pVar3.f11230f, 1.0d / pVar3.f11226a) - d17) / d16 : (d12 - pVar3.f11231g) / d18;
                        case 2:
                            p pVar4 = pVar;
                            double d19 = pVar4.f11227b;
                            return d12 >= pVar4.f11229e ? Math.pow((d19 * d12) + pVar4.c, pVar4.f11226a) : d12 * pVar4.f11228d;
                        default:
                            p pVar5 = pVar;
                            double d20 = pVar5.f11227b;
                            double d21 = pVar5.c;
                            double d22 = pVar5.f11228d;
                            return d12 >= pVar5.f11229e ? Math.pow((d12 * d20) + d21, pVar5.f11226a) + pVar5.f11230f : (d22 * d12) + pVar5.f11231g;
                    }
                }
            };
        } else {
            final int i11 = 1;
            hVar = new h() { // from class: androidx.compose.ui.graphics.colorspace.n
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double b(double d12) {
                    switch (i11) {
                        case 0:
                            p pVar2 = pVar;
                            double d13 = pVar2.f11227b;
                            double d14 = pVar2.c;
                            double d15 = pVar2.f11228d;
                            return d12 >= pVar2.f11229e * d15 ? (Math.pow(d12, 1.0d / pVar2.f11226a) - d14) / d13 : d12 / d15;
                        case 1:
                            p pVar3 = pVar;
                            double d16 = pVar3.f11227b;
                            double d17 = pVar3.c;
                            double d18 = pVar3.f11228d;
                            return d12 >= pVar3.f11229e * d18 ? (Math.pow(d12 - pVar3.f11230f, 1.0d / pVar3.f11226a) - d17) / d16 : (d12 - pVar3.f11231g) / d18;
                        case 2:
                            p pVar4 = pVar;
                            double d19 = pVar4.f11227b;
                            return d12 >= pVar4.f11229e ? Math.pow((d19 * d12) + pVar4.c, pVar4.f11226a) : d12 * pVar4.f11228d;
                        default:
                            p pVar5 = pVar;
                            double d20 = pVar5.f11227b;
                            double d21 = pVar5.c;
                            double d22 = pVar5.f11228d;
                            return d12 >= pVar5.f11229e ? Math.pow((d12 * d20) + d21, pVar5.f11226a) + pVar5.f11230f : (d22 * d12) + pVar5.f11231g;
                    }
                }
            };
        }
        if (d10 == 0.0d && d11 == 0.0d) {
            final int i12 = 2;
            hVar2 = new h() { // from class: androidx.compose.ui.graphics.colorspace.n
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double b(double d12) {
                    switch (i12) {
                        case 0:
                            p pVar2 = pVar;
                            double d13 = pVar2.f11227b;
                            double d14 = pVar2.c;
                            double d15 = pVar2.f11228d;
                            return d12 >= pVar2.f11229e * d15 ? (Math.pow(d12, 1.0d / pVar2.f11226a) - d14) / d13 : d12 / d15;
                        case 1:
                            p pVar3 = pVar;
                            double d16 = pVar3.f11227b;
                            double d17 = pVar3.c;
                            double d18 = pVar3.f11228d;
                            return d12 >= pVar3.f11229e * d18 ? (Math.pow(d12 - pVar3.f11230f, 1.0d / pVar3.f11226a) - d17) / d16 : (d12 - pVar3.f11231g) / d18;
                        case 2:
                            p pVar4 = pVar;
                            double d19 = pVar4.f11227b;
                            return d12 >= pVar4.f11229e ? Math.pow((d19 * d12) + pVar4.c, pVar4.f11226a) : d12 * pVar4.f11228d;
                        default:
                            p pVar5 = pVar;
                            double d20 = pVar5.f11227b;
                            double d21 = pVar5.c;
                            double d22 = pVar5.f11228d;
                            return d12 >= pVar5.f11229e ? Math.pow((d12 * d20) + d21, pVar5.f11226a) + pVar5.f11230f : (d22 * d12) + pVar5.f11231g;
                    }
                }
            };
        } else {
            final int i13 = 3;
            hVar2 = new h() { // from class: androidx.compose.ui.graphics.colorspace.n
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double b(double d12) {
                    switch (i13) {
                        case 0:
                            p pVar2 = pVar;
                            double d13 = pVar2.f11227b;
                            double d14 = pVar2.c;
                            double d15 = pVar2.f11228d;
                            return d12 >= pVar2.f11229e * d15 ? (Math.pow(d12, 1.0d / pVar2.f11226a) - d14) / d13 : d12 / d15;
                        case 1:
                            p pVar3 = pVar;
                            double d16 = pVar3.f11227b;
                            double d17 = pVar3.c;
                            double d18 = pVar3.f11228d;
                            return d12 >= pVar3.f11229e * d18 ? (Math.pow(d12 - pVar3.f11230f, 1.0d / pVar3.f11226a) - d17) / d16 : (d12 - pVar3.f11231g) / d18;
                        case 2:
                            p pVar4 = pVar;
                            double d19 = pVar4.f11227b;
                            return d12 >= pVar4.f11229e ? Math.pow((d19 * d12) + pVar4.c, pVar4.f11226a) : d12 * pVar4.f11228d;
                        default:
                            p pVar5 = pVar;
                            double d20 = pVar5.f11227b;
                            double d21 = pVar5.c;
                            double d22 = pVar5.f11228d;
                            return d12 >= pVar5.f11229e ? Math.pow((d12 * d20) + d21, pVar5.f11226a) + pVar5.f11230f : (d22 * d12) + pVar5.f11231g;
                    }
                }
            };
        }
        this(str, fArr, qVar, null, hVar, hVar2, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, pVar, i3);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final float a(int i3) {
        return this.f11216f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final float b(int i3) {
        return this.f11215e;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final boolean c() {
        return this.f11225q;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final long d(float f10, float f11, float f12) {
        double d10 = f10;
        l lVar = this.f11224p;
        float fB = (float) lVar.b(d10);
        float fB2 = (float) lVar.b(f11);
        float fB3 = (float) lVar.b(f12);
        float[] fArr = this.f11219i;
        return (((long) Float.floatToRawIntBits(i.i(fB, fB2, fB3, fArr))) << 32) | (((long) Float.floatToRawIntBits(i.j(fB, fB2, fB3, fArr))) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final float e(float f10, float f11, float f12) {
        double d10 = f10;
        l lVar = this.f11224p;
        return i.k((float) lVar.b(d10), (float) lVar.b(f11), (float) lVar.b(f12), this.f11219i);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        o oVar = (o) obj;
        p pVar = oVar.f11217g;
        if (Float.compare(oVar.f11215e, this.f11215e) != 0 || Float.compare(oVar.f11216f, this.f11216f) != 0 || !kotlin.jvm.internal.h.b(this.f11214d, oVar.f11214d) || !Arrays.equals(this.f11218h, oVar.f11218h)) {
            return false;
        }
        p pVar2 = this.f11217g;
        if (pVar2 != null) {
            return kotlin.jvm.internal.h.b(pVar2, pVar);
        }
        if (pVar == null) {
            return true;
        }
        if (kotlin.jvm.internal.h.b(this.k, oVar.k)) {
            return kotlin.jvm.internal.h.b(this.f11222n, oVar.f11222n);
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final long f(float f10, float f11, float f12, float f13, c cVar) {
        float[] fArr = this.j;
        float fI = i.i(f10, f11, f12, fArr);
        float fJ = i.j(f10, f11, f12, fArr);
        float fK = i.k(f10, f11, f12, fArr);
        l lVar = this.f11221m;
        return C.b((float) lVar.b(fI), (float) lVar.b(fJ), (float) lVar.b(fK), f13, cVar);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f11218h) + ((this.f11214d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f10 = this.f11215e;
        int iFloatToIntBits = (iHashCode + (f10 == CropImageView.DEFAULT_ASPECT_RATIO ? 0 : Float.floatToIntBits(f10))) * 31;
        float f11 = this.f11216f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f11 == CropImageView.DEFAULT_ASPECT_RATIO ? 0 : Float.floatToIntBits(f11))) * 31;
        p pVar = this.f11217g;
        int iHashCode2 = iFloatToIntBits2 + (pVar != null ? pVar.hashCode() : 0);
        if (pVar == null) {
            return this.f11222n.hashCode() + ((this.k.hashCode() + (iHashCode2 * 31)) * 31);
        }
        return iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x020f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0214  */
    /* JADX WARN: Code duplicated, block: B:47:0x0218  */
    /* JADX WARN: Code duplicated, block: B:53:0x0236  */
    /* JADX WARN: Code duplicated, block: B:56:0x023f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0253  */
    /* JADX WARN: Code duplicated, block: B:65:0x026b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0285  */
    /* JADX WARN: Code duplicated, block: B:77:0x0236 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0288 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public o(String str, float[] fArr, q qVar, float[] fArr2, h hVar, h hVar2, float f10, float f11, p pVar, int i3) {
        int i10;
        char c;
        float f12;
        float f13;
        boolean z10;
        float[] fArr3;
        o oVar;
        double d10;
        int i11;
        super(str, b.f11166a, i3);
        this.f11214d = qVar;
        this.f11215e = f10;
        this.f11216f = f11;
        this.f11217g = pVar;
        this.k = hVar;
        this.f11220l = new Function1() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$oetf$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).doubleValue());
            }

            public final Double invoke(double d11) {
                double dB = this.this$0.k.b(d11);
                o oVar2 = this.this$0;
                return Double.valueOf(p000a.a.n(dB, oVar2.f11215e, oVar2.f11216f));
            }
        };
        this.f11221m = new l(this, 0);
        this.f11222n = hVar2;
        this.f11223o = new Function1() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$eotf$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).doubleValue());
            }

            public final Double invoke(double d11) {
                o oVar2 = this.this$0;
                return Double.valueOf(oVar2.f11222n.b(p000a.a.n(d11, oVar2.f11215e, oVar2.f11216f)));
            }
        };
        this.f11224p = new l(this, 1);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f10 < f11) {
            float[] fArr4 = new float[6];
            if (fArr.length == 9) {
                float f14 = fArr[0];
                float f15 = fArr[1];
                float f16 = f14 + f15 + fArr[2];
                fArr4[0] = f14 / f16;
                fArr4[1] = f15 / f16;
                float f17 = fArr[3];
                float f18 = fArr[4];
                float f19 = f17 + f18 + fArr[5];
                fArr4[2] = f17 / f19;
                fArr4[3] = f18 / f19;
                float f20 = fArr[6];
                float f21 = fArr[7];
                float f22 = f20 + f21 + fArr[8];
                fArr4[4] = f20 / f22;
                fArr4[5] = f21 / f22;
            } else {
                System.arraycopy(fArr, 0, fArr4, 0, 6);
            }
            this.f11218h = fArr4;
            if (fArr2 == null) {
                float f23 = fArr4[0];
                float f24 = fArr4[1];
                float f25 = fArr4[2];
                float f26 = fArr4[3];
                float f27 = fArr4[4];
                float f28 = fArr4[5];
                f12 = 1.0f;
                float f29 = qVar.f11232a;
                i10 = 0;
                float f30 = qVar.f11233b;
                float f31 = 1;
                float f32 = (f31 - f23) / f24;
                float f33 = (f31 - f25) / f26;
                float f34 = (f31 - f27) / f28;
                float f35 = (f31 - f29) / f30;
                float f36 = f23 / f24;
                float f37 = f29 / f30;
                float f38 = (f25 / f26) - f36;
                float f39 = f37 - f36;
                float f40 = f33 - f32;
                float f41 = ((f35 - f32) * f38) - (f39 * f40);
                float f42 = (f34 - f32) * f38;
                c = 1;
                float f43 = (f27 / f28) - f36;
                float f44 = f41 / (f42 - (f40 * f43));
                float fA = androidx.compose.foundation.text.o.a(f44, f43, f39, f38);
                float f45 = (1.0f - fA) - f44;
                float f46 = f45 / f24;
                float f47 = fA / f26;
                float f48 = f44 / f28;
                this.f11219i = new float[]{f46 * f23, f45, ((1.0f - f23) - f24) * f46, f47 * f25, fA, ((1.0f - f25) - f26) * f47, f48 * f27, f44, ((1.0f - f27) - f28) * f48};
            } else {
                i10 = 0;
                c = 1;
                f12 = 1.0f;
                if (fArr2.length == 9) {
                    this.f11219i = fArr2;
                } else {
                    throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
                }
            }
            this.j = i.f(this.f11219i);
            float fB = i.b(fArr4);
            float[] fArr5 = d.f11172a;
            if (fB / i.b(d.f11173b) > 0.9f) {
                float[] fArr6 = d.f11172a;
                float f49 = fArr4[i10];
                float f50 = fArr6[i10];
                float f51 = fArr4[c];
                float f52 = fArr6[c];
                float f53 = fArr4[2] - fArr6[2];
                float f54 = fArr4[3] - fArr6[3];
                float f55 = fArr4[4];
                float f56 = fArr6[4];
                float f57 = fArr4[5];
                float f58 = fArr6[5];
                f13 = CropImageView.DEFAULT_ASPECT_RATIO;
                float[] fArr7 = new float[6];
                fArr7[i10] = f49 - f50;
                fArr7[c] = f51 - f52;
                fArr7[2] = f53;
                fArr7[3] = f54;
                fArr7[4] = f55 - f56;
                fArr7[5] = f57 - f58;
                if (i.e(fArr7[i10], fArr7[c], f50 - f56, f52 - f58) < CropImageView.DEFAULT_ASPECT_RATIO || i.e(fArr6[i10] - fArr6[2], fArr6[c] - fArr6[3], fArr7[i10], fArr7[c]) < CropImageView.DEFAULT_ASPECT_RATIO || i.e(fArr7[2], fArr7[3], fArr6[2] - fArr6[i10], fArr6[3] - fArr6[c]) < CropImageView.DEFAULT_ASPECT_RATIO || i.e(fArr6[2] - fArr6[4], fArr6[3] - fArr6[5], fArr7[2], fArr7[3]) < CropImageView.DEFAULT_ASPECT_RATIO || i.e(fArr7[4], fArr7[5], fArr6[4] - fArr6[2], fArr6[5] - fArr6[3]) < CropImageView.DEFAULT_ASPECT_RATIO || i.e(fArr6[4] - fArr6[i10], fArr6[5] - fArr6[c], fArr7[4], fArr7[5]) < CropImageView.DEFAULT_ASPECT_RATIO) {
                }
                if (i3 != 0) {
                    fArr3 = d.f11172a;
                    if (fArr4 == fArr3) {
                        i11 = i10;
                        while (true) {
                            if (i11 < 6) {
                                if (Float.compare(fArr4[i11], fArr3[i11]) != 0 || Math.abs(fArr4[i11] - fArr3[i11]) <= 0.001f) {
                                    i11++;
                                }
                            } else if (i.d(qVar, i.f11200d)) {
                                float[] fArr8 = d.f11172a;
                                oVar = d.c;
                                d10 = 0.0d;
                                while (true) {
                                    if (d10 <= 1.0d) {
                                        z10 = c;
                                    } else if (Math.abs(hVar.b(d10) - oVar.k.b(d10)) > 0.001d) {
                                    }
                                    d10 += 0.00392156862745098d;
                                }
                            }
                        }
                    } else if (i.d(qVar, i.f11200d) && f10 == f13 && f11 == f12) {
                        float[] fArr9 = d.f11172a;
                        oVar = d.c;
                        d10 = 0.0d;
                        while (true) {
                            if (d10 <= 1.0d) {
                                z10 = c;
                            } else if (Math.abs(hVar.b(d10) - oVar.k.b(d10)) > 0.001d && Math.abs(hVar2.b(d10) - oVar.f11222n.b(d10)) <= 0.001d) {
                                d10 += 0.00392156862745098d;
                            }
                        }
                    }
                    z10 = i10;
                } else {
                    z10 = c;
                }
                this.f11225q = z10;
                return;
            }
            f13 = CropImageView.DEFAULT_ASPECT_RATIO;
            int i12 = (f10 > f13 ? 1 : (f10 == f13 ? 0 : -1));
            if (i3 != 0) {
                fArr3 = d.f11172a;
                if (fArr4 == fArr3) {
                    i11 = i10;
                    while (true) {
                        if (i11 < 6) {
                            if (Float.compare(fArr4[i11], fArr3[i11]) != 0) {
                            }
                            i11++;
                        } else if (i.d(qVar, i.f11200d)) {
                            float[] fArr10 = d.f11172a;
                            oVar = d.c;
                            d10 = 0.0d;
                            while (true) {
                                if (d10 <= 1.0d) {
                                    z10 = c;
                                } else if (Math.abs(hVar.b(d10) - oVar.k.b(d10)) > 0.001d) {
                                }
                                d10 += 0.00392156862745098d;
                            }
                        }
                    }
                } else if (i.d(qVar, i.f11200d)) {
                    float[] fArr11 = d.f11172a;
                    oVar = d.c;
                    d10 = 0.0d;
                    while (true) {
                        if (d10 <= 1.0d) {
                            z10 = c;
                        } else if (Math.abs(hVar.b(d10) - oVar.k.b(d10)) > 0.001d) {
                        }
                        d10 += 0.00392156862745098d;
                    }
                }
                z10 = i10;
            } else {
                z10 = c;
            }
            this.f11225q = z10;
            return;
        }
        throw new IllegalArgumentException("Invalid range: min=" + f10 + ", max=" + f11 + "; min must be strictly < max");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(String str, float[] fArr, q qVar, final double d10, float f10, float f11, int i3) {
        h hVar;
        h hVar2 = f11213r;
        if (d10 == 1.0d) {
            hVar = hVar2;
        } else {
            final int i10 = 0;
            hVar = new h() { // from class: androidx.compose.ui.graphics.colorspace.m
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double b(double d11) {
                    switch (i10) {
                        case 0:
                            if (d11 < 0.0d) {
                                d11 = 0.0d;
                            }
                            return Math.pow(d11, 1.0d / d10);
                        default:
                            if (d11 < 0.0d) {
                                d11 = 0.0d;
                            }
                            return Math.pow(d11, d10);
                    }
                }
            };
        }
        if (d10 != 1.0d) {
            final int i11 = 1;
            hVar2 = new h() { // from class: androidx.compose.ui.graphics.colorspace.m
                @Override // androidx.compose.ui.graphics.colorspace.h
                public final double b(double d11) {
                    switch (i11) {
                        case 0:
                            if (d11 < 0.0d) {
                                d11 = 0.0d;
                            }
                            return Math.pow(d11, 1.0d / d10);
                        default:
                            if (d11 < 0.0d) {
                                d11 = 0.0d;
                            }
                            return Math.pow(d11, d10);
                    }
                }
            };
        }
        this(str, fArr, qVar, null, hVar, hVar2, f10, f11, new p(d10, 1.0d, 0.0d, 0.0d, 0.0d), i3);
    }
}
