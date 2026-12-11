package p285y;

import androidx.compose.animation.core.C0388p;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0388p f38524a = new C0388p(0.2f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0388p f38525b;
    public static final C0388p c;

    static {
        if (Float.isNaN(0.3f) || Float.isNaN(CropImageView.DEFAULT_ASPECT_RATIO) || Float.isNaN(0.8f) || Float.isNaN(0.15f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: 0.3, 0.0, 0.8, 0.15.".toString());
        }
        f38525b = new C0388p(0.05f, 0.7f, 0.1f, 1.0f);
        if (Float.isNaN(0.4f) || Float.isNaN(CropImageView.DEFAULT_ASPECT_RATIO) || Float.isNaN(0.2f) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: 0.4, 0.0, 0.2, 1.0.".toString());
        }
        if (Float.isNaN(0.4f) || Float.isNaN(CropImageView.DEFAULT_ASPECT_RATIO) || Float.isNaN(1.0f) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: 0.4, 0.0, 1.0, 1.0.".toString());
        }
        if (Float.isNaN(CropImageView.DEFAULT_ASPECT_RATIO) || Float.isNaN(CropImageView.DEFAULT_ASPECT_RATIO) || Float.isNaN(0.2f) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: 0.0, 0.0, 0.2, 1.0.".toString());
        }
        c = new C0388p(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f);
        if (Float.isNaN(0.2f) || Float.isNaN(CropImageView.DEFAULT_ASPECT_RATIO) || Float.isNaN(CropImageView.DEFAULT_ASPECT_RATIO) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: 0.2, 0.0, 0.0, 1.0.".toString());
        }
        if (Float.isNaN(0.3f) || Float.isNaN(CropImageView.DEFAULT_ASPECT_RATIO) || Float.isNaN(1.0f) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: 0.3, 0.0, 1.0, 1.0.".toString());
        }
        if (Float.isNaN(CropImageView.DEFAULT_ASPECT_RATIO) || Float.isNaN(CropImageView.DEFAULT_ASPECT_RATIO) || Float.isNaN(CropImageView.DEFAULT_ASPECT_RATIO) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: 0.0, 0.0, 0.0, 1.0.".toString());
        }
    }
}
