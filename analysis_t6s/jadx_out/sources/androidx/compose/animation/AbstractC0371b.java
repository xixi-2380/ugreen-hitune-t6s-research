package androidx.compose.animation;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.animation.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0371b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f8126a;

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
        float[] fArr = new float[101];
        f8126a = fArr;
        float[] fArr2 = new float[101];
        float f19 = CropImageView.DEFAULT_ASPECT_RATIO;
        int i3 = 0;
        float f20 = 0.0f;
        while (true) {
            float f21 = 1.0f;
            if (i3 >= 100) {
                fArr2[100] = 1.0f;
                fArr[100] = 1.0f;
                return;
            }
            float f22 = i3 / 100;
            float f23 = 1.0f;
            while (true) {
                f10 = ((f23 - f19) / 2.0f) + f19;
                f11 = f21 - f10;
                f12 = f10 * 3.0f * f11;
                f13 = f10 * f10 * f10;
                float f24 = (((f10 * 0.35000002f) + (f11 * 0.175f)) * f12) + f13;
                f14 = f21;
                if (Math.abs(f24 - f22) < 1.0E-5d) {
                    break;
                }
                if (f24 > f22) {
                    f23 = f10;
                } else {
                    f19 = f10;
                }
                f21 = f14;
            }
            float f25 = 0.5f;
            fArr[i3] = (((f11 * 0.5f) + f10) * f12) + f13;
            float f26 = f14;
            while (true) {
                f15 = ((f26 - f20) / 2.0f) + f20;
                f16 = f14 - f15;
                f17 = f15 * 3.0f * f16;
                f18 = f15 * f15 * f15;
                float f27 = (((f16 * f25) + f15) * f17) + f18;
                float f28 = f26;
                if (Math.abs(f27 - f22) >= 1.0E-5d) {
                    if (f27 > f22) {
                        f26 = f15;
                    } else {
                        f20 = f15;
                        f26 = f28;
                    }
                    f25 = 0.5f;
                }
            }
            fArr2[i3] = (((f15 * 0.35000002f) + (f16 * 0.175f)) * f17) + f18;
            i3++;
        }
    }

    public static C0370a a(float f10) {
        float fA;
        float f11;
        float f12 = 100;
        int i3 = (int) (f12 * f10);
        if (i3 < 100) {
            float f13 = i3 / f12;
            int i10 = i3 + 1;
            float f14 = i10 / f12;
            float[] fArr = f8126a;
            float f15 = fArr[i3];
            f11 = (fArr[i10] - f15) / (f14 - f13);
            fA = d1.a(f10, f13, f11, f15);
        } else {
            fA = 1.0f;
            f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        }
        return new C0370a(fA, f11);
    }
}
