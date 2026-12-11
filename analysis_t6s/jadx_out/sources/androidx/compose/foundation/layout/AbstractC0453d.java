package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0453d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f8699a = new float[101];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f8700b = new float[101];

    static {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20 = CropImageView.DEFAULT_ASPECT_RATIO;
        int i3 = 0;
        float f21 = 0.0f;
        while (true) {
            float f22 = 1.0f;
            if (i3 >= 100) {
                f8700b[100] = 1.0f;
                f8699a[100] = 1.0f;
                return;
            }
            float f23 = i3 / 100;
            float f24 = 1.0f;
            while (true) {
                f10 = ((f24 - f20) / 2.0f) + f20;
                f11 = f22 - f10;
                f12 = f10 * 3.0f * f11;
                f13 = f10 * f10 * f10;
                float f25 = (((f10 * 0.35000002f) + (f11 * 0.175f)) * f12) + f13;
                f14 = f22;
                f15 = f23;
                if (Math.abs(f25 - f23) < 1.0E-5d) {
                    break;
                }
                if (f25 > f15) {
                    f24 = f10;
                } else {
                    f20 = f10;
                }
                f22 = f14;
                f23 = f15;
            }
            f8699a[i3] = (((f11 * 0.5f) + f10) * f12) + f13;
            float f26 = f14;
            while (true) {
                f16 = ((f26 - f21) / 2.0f) + f21;
                f17 = f14 - f16;
                f18 = f16 * 3.0f * f17;
                f19 = f16 * f16 * f16;
                float f27 = (((f17 * 0.5f) + f16) * f18) + f19;
                if (Math.abs(f27 - f15) >= 1.0E-5d) {
                    if (f27 > f15) {
                        f26 = f16;
                    } else {
                        f21 = f16;
                    }
                }
            }
            f8700b[i3] = (((f16 * 0.35000002f) + (f17 * 0.175f)) * f18) + f19;
            i3++;
        }
    }

    public static long a(float f10) {
        float fA;
        float f11;
        float f12 = 100;
        int i3 = (int) (f12 * f10);
        if (i3 < 100) {
            float f13 = i3 / f12;
            int i10 = i3 + 1;
            float f14 = i10 / f12;
            float[] fArr = f8699a;
            float f15 = fArr[i3];
            f11 = (fArr[i10] - f15) / (f14 - f13);
            fA = d1.a(f10, f13, f11, f15);
        } else {
            fA = 1.0f;
            f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        }
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32);
    }
}
