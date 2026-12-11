package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.C;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i3, int i10, String str, long j) {
        super(str, j, i3);
        this.f11202d = i10;
    }

    public static float g(float f10) {
        return p000a.a.o(f10, -2.0f, 2.0f);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final float a(int i3) {
        switch (this.f11202d) {
            case 0:
                return i3 == 0 ? 100.0f : 128.0f;
            default:
                return 2.0f;
        }
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final float b(int i3) {
        switch (this.f11202d) {
            case 0:
                if (i3 == 0) {
                    return CropImageView.DEFAULT_ASPECT_RATIO;
                }
                return -128.0f;
            default:
                return -2.0f;
        }
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final long d(float f10, float f11, float f12) {
        long jFloatToRawIntBits;
        int iFloatToRawIntBits;
        switch (this.f11202d) {
            case 0:
                float fO = (p000a.a.o(f10, CropImageView.DEFAULT_ASPECT_RATIO, 100.0f) + 16.0f) / 116.0f;
                float fO2 = (p000a.a.o(f11, -128.0f, 128.0f) * 0.002f) + fO;
                float f13 = fO2 > 0.20689656f ? fO2 * fO2 * fO2 : (fO2 - 0.13793103f) * 0.12841855f;
                float f14 = fO > 0.20689656f ? fO * fO * fO : (fO - 0.13793103f) * 0.12841855f;
                float[] fArr = i.f11201e;
                float f15 = f13 * fArr[0];
                float f16 = f14 * fArr[1];
                jFloatToRawIntBits = Float.floatToRawIntBits(f15);
                iFloatToRawIntBits = Float.floatToRawIntBits(f16);
                break;
            default:
                float fG = g(f10);
                float fG2 = g(f11);
                jFloatToRawIntBits = Float.floatToRawIntBits(fG);
                iFloatToRawIntBits = Float.floatToRawIntBits(fG2);
                break;
        }
        return (((long) iFloatToRawIntBits) & 4294967295L) | (jFloatToRawIntBits << 32);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final float e(float f10, float f11, float f12) {
        switch (this.f11202d) {
            case 0:
                float fO = ((p000a.a.o(f10, CropImageView.DEFAULT_ASPECT_RATIO, 100.0f) + 16.0f) / 116.0f) - (p000a.a.o(f12, -128.0f, 128.0f) * 0.005f);
                return (fO > 0.20689656f ? fO * fO * fO : 0.12841855f * (fO - 0.13793103f)) * i.f11201e[2];
            default:
                return g(f12);
        }
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public final long f(float f10, float f11, float f12, float f13, c cVar) {
        switch (this.f11202d) {
            case 0:
                float[] fArr = i.f11201e;
                float f14 = f10 / fArr[0];
                float f15 = f11 / fArr[1];
                float f16 = f12 / fArr[2];
                float fPow = f14 > 0.008856452f ? (float) Math.pow(f14, 0.33333334f) : (f14 * 7.787037f) + 0.13793103f;
                float fPow2 = f15 > 0.008856452f ? (float) Math.pow(f15, 0.33333334f) : (f15 * 7.787037f) + 0.13793103f;
                return C.b(p000a.a.o((116.0f * fPow2) - 16.0f, CropImageView.DEFAULT_ASPECT_RATIO, 100.0f), p000a.a.o((fPow - fPow2) * 500.0f, -128.0f, 128.0f), p000a.a.o((fPow2 - (f16 > 0.008856452f ? (float) Math.pow(f16, 0.33333334f) : (f16 * 7.787037f) + 0.13793103f)) * 200.0f, -128.0f, 128.0f), f13, cVar);
            default:
                return C.b(g(f10), g(f11), g(f12), f13, cVar);
        }
    }
}
