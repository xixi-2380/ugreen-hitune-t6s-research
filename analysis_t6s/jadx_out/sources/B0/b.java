package B0;

import android.view.animation.Interpolator;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f196b;

    public b(float[] fArr) {
        this.f195a = fArr;
        this.f196b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        if (f10 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float[] fArr = this.f195a;
        int iMin = Math.min((int) ((fArr.length - 1) * f10), fArr.length - 2);
        float f11 = this.f196b;
        float fA = o.a(iMin, f11, f10, f11);
        float f12 = fArr[iMin];
        return d1.a(fArr[iMin + 1], f12, fA, f12);
    }
}
