package com.youth.banner.transformer;

import android.view.View;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class RotateDownPageTransformer extends BasePageTransformer {
    private static final float DEFAULT_MAX_ROTATE = 15.0f;
    private float mMaxRotate;

    public RotateDownPageTransformer() {
        this.mMaxRotate = DEFAULT_MAX_ROTATE;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(View view, float f10) {
        if (f10 < -1.0f) {
            view.setRotation(this.mMaxRotate * (-1.0f));
            view.setPivotX(view.getWidth());
            view.setPivotY(view.getHeight());
            return;
        }
        if (f10 > 1.0f) {
            view.setRotation(this.mMaxRotate);
            view.getWidth();
            view.setPivotX(0);
            view.setPivotY(view.getHeight());
            return;
        }
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            view.setPivotX((((-f10) * 0.5f) + 0.5f) * view.getWidth());
            view.setPivotY(view.getHeight());
            view.setRotation(this.mMaxRotate * f10);
            return;
        }
        view.setPivotX((1.0f - f10) * view.getWidth() * 0.5f);
        view.setPivotY(view.getHeight());
        view.setRotation(this.mMaxRotate * f10);
    }

    public RotateDownPageTransformer(float f10) {
        this.mMaxRotate = f10;
    }
}
