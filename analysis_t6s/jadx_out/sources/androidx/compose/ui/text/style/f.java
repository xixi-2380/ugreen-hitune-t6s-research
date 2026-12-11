package androidx.compose.ui.text.style;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f12409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f12410b;
    public static final float c;

    static {
        a(CropImageView.DEFAULT_ASPECT_RATIO);
        a(0.5f);
        f12409a = 0.5f;
        a(-1.0f);
        f12410b = -1.0f;
        a(1.0f);
        c = 1.0f;
    }

    public static void a(float f10) {
        if ((CropImageView.DEFAULT_ASPECT_RATIO > f10 || f10 > 1.0f) && f10 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }
}
