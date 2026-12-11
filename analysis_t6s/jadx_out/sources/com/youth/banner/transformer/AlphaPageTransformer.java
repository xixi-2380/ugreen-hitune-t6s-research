package com.youth.banner.transformer;

import android.view.View;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class AlphaPageTransformer extends BasePageTransformer {
    private static final float DEFAULT_MIN_ALPHA = 0.5f;
    private float mMinAlpha;

    public AlphaPageTransformer() {
        this.mMinAlpha = 0.5f;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(View view, float f10) {
        view.setScaleX(0.999f);
        if (f10 < -1.0f) {
            view.setAlpha(this.mMinAlpha);
            return;
        }
        if (f10 > 1.0f) {
            view.setAlpha(this.mMinAlpha);
            return;
        }
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            float f11 = this.mMinAlpha;
            view.setAlpha(((f10 + 1.0f) * (1.0f - f11)) + f11);
        } else {
            float f12 = this.mMinAlpha;
            view.setAlpha(((1.0f - f10) * (1.0f - f12)) + f12);
        }
    }

    public AlphaPageTransformer(float f10) {
        this.mMinAlpha = f10;
    }
}
