package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.C;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f11203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[] f11204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float[] f11205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float[] f11206g;

    static {
        float[] fArrG = i.g(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, i.c(a.f11164b.f11165a, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f11203d = fArrG;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f11204e = fArr;
        f11205f = i.f(fArrG);
        f11206g = i.f(fArr);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final float a(int i3) {
        return i3 == 0 ? 1.0f : 0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final float b(int i3) {
        if (i3 == 0) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        return -0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final long d(float f10, float f11, float f12) {
        float fO = p000a.a.o(f10, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        float fO2 = p000a.a.o(f11, -0.5f, 0.5f);
        float fO3 = p000a.a.o(f12, -0.5f, 0.5f);
        float[] fArr = f11206g;
        float fI = i.i(fO, fO2, fO3, fArr);
        float fJ = i.j(fO, fO2, fO3, fArr);
        float fK = i.k(fO, fO2, fO3, fArr);
        float f13 = fI * fI * fI;
        float f14 = fJ * fJ * fJ;
        float f15 = fK * fK * fK;
        float[] fArr2 = f11205f;
        float fI2 = i.i(f13, f14, f15, fArr2);
        float fJ2 = i.j(f13, f14, f15, fArr2);
        return (((long) Float.floatToRawIntBits(fI2)) << 32) | (((long) Float.floatToRawIntBits(fJ2)) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final float e(float f10, float f11, float f12) {
        float fO = p000a.a.o(f10, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        float fO2 = p000a.a.o(f11, -0.5f, 0.5f);
        float fO3 = p000a.a.o(f12, -0.5f, 0.5f);
        float[] fArr = f11206g;
        float fI = i.i(fO, fO2, fO3, fArr);
        float fJ = i.j(fO, fO2, fO3, fArr);
        float fK = i.k(fO, fO2, fO3, fArr);
        return i.k(fI * fI * fI, fJ * fJ * fJ, fK * fK * fK, f11205f);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final long f(float f10, float f11, float f12, float f13, c cVar) {
        float[] fArr = f11203d;
        float fI = i.i(f10, f11, f12, fArr);
        float fJ = i.j(f10, f11, f12, fArr);
        float fK = i.k(f10, f11, f12, fArr);
        double d10 = 0.33333334f;
        float fSignum = Math.signum(fI) * ((float) Math.pow(Math.abs(fI), d10));
        float fSignum2 = Math.signum(fJ) * ((float) Math.pow(Math.abs(fJ), d10));
        float fSignum3 = Math.signum(fK) * ((float) Math.pow(Math.abs(fK), d10));
        float[] fArr2 = f11204e;
        return C.b(i.i(fSignum, fSignum2, fSignum3, fArr2), i.j(fSignum, fSignum2, fSignum3, fArr2), i.k(fSignum, fSignum2, fSignum3, fArr2), f13, cVar);
    }
}
