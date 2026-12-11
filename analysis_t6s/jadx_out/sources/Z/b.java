package Z;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f6378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorMatrix f6379b;
    public ColorMatrix c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f6383g;

    public final void a(ImageFilterView imageFilterView) {
        boolean z10;
        float f10;
        char c;
        float fLog;
        float fPow;
        float f11;
        float fLog2;
        float[] fArr = this.f6378a;
        ColorMatrix colorMatrix = this.c;
        ColorMatrix colorMatrix2 = this.f6379b;
        colorMatrix2.reset();
        float f12 = this.f6381e;
        char c10 = 18;
        char c11 = 17;
        char c12 = 16;
        char c13 = 15;
        char c14 = StringUtil.CARRIAGE_RETURN;
        boolean z11 = true;
        if (f12 != 1.0f) {
            float f13 = 1.0f - f12;
            float f14 = 0.2999f * f13;
            float f15 = 0.587f * f13;
            float f16 = f13 * 0.114f;
            fArr[0] = f14 + f12;
            fArr[1] = f15;
            fArr[2] = f16;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f14;
            fArr[6] = f15 + f12;
            fArr[7] = f16;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f14;
            fArr[11] = f15;
            fArr[12] = f16 + f12;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix2.set(fArr);
            z10 = true;
        } else {
            z10 = false;
        }
        float f17 = this.f6382f;
        if (f17 != 1.0f) {
            colorMatrix.setScale(f17, f17, f17, 1.0f);
            colorMatrix2.postConcat(colorMatrix);
            z10 = true;
        }
        float f18 = this.f6383g;
        if (f18 != 1.0f) {
            if (f18 <= CropImageView.DEFAULT_ASPECT_RATIO) {
                f18 = 0.01f;
            }
            float f19 = (5000.0f / f18) / 100.0f;
            f10 = 1.0f;
            if (f19 > 66.0f) {
                double d10 = f19 - 60.0f;
                fPow = ((float) Math.pow(d10, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d10, 0.07551485300064087d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f19)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            if (f19 >= 1115947008) {
                f11 = 305.0448f;
                fLog2 = 255.0f;
            } else if (f19 > 19.0f) {
                f11 = 305.0448f;
                fLog2 = (((float) Math.log(f19 - 10.0f)) * 138.51773f) - 305.0448f;
            } else {
                f11 = 305.0448f;
                fLog2 = 0.0f;
            }
            float fMin = Math.min(255.0f, Math.max(fPow, CropImageView.DEFAULT_ASPECT_RATIO));
            float fMin2 = Math.min(255.0f, Math.max(fLog, CropImageView.DEFAULT_ASPECT_RATIO));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, CropImageView.DEFAULT_ASPECT_RATIO));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            c = 14;
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - f11;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, CropImageView.DEFAULT_ASPECT_RATIO));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, CropImageView.DEFAULT_ASPECT_RATIO));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, CropImageView.DEFAULT_ASPECT_RATIO));
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = fMin6;
            fArr[c14] = 0.0f;
            fArr[14] = 0.0f;
            fArr[c13] = 0.0f;
            fArr[c12] = 0.0f;
            fArr[c11] = 0.0f;
            fArr[c10] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix.set(fArr);
            colorMatrix2.postConcat(colorMatrix);
            z10 = true;
        } else {
            f10 = 1.0f;
            c10 = 18;
            c11 = 17;
            c12 = 16;
            c13 = 15;
            c = 14;
            c14 = '\r';
        }
        float f20 = this.f6380d;
        if (f20 != f10) {
            fArr[0] = f20;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f20;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f20;
            fArr[c14] = 0.0f;
            fArr[c] = 0.0f;
            fArr[c13] = 0.0f;
            fArr[c12] = 0.0f;
            fArr[c11] = 0.0f;
            fArr[c10] = f10;
            fArr[19] = 0.0f;
            colorMatrix.set(fArr);
            colorMatrix2.postConcat(colorMatrix);
        } else {
            z11 = z10;
        }
        if (z11) {
            imageFilterView.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        } else {
            imageFilterView.clearColorFilter();
        }
    }
}
