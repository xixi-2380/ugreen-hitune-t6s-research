package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class A0 extends C1366x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f22302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f22303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f22304i;
    public String j;
    public int k;

    @Override // com.horcrux.svg.C1366x, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f10) {
        saveDefinition();
    }

    public final void i(Canvas canvas, Paint paint, float f10, float f11, float f12) {
        if (this.j != null) {
            float f13 = this.f22301f;
            float f14 = this.mScale;
            float f15 = this.f22302g;
            canvas.concat(F.e(new RectF(f13 * f14, f15 * f14, (f13 + this.f22303h) * f14, (f15 + this.f22304i) * f14), new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f11, f12), this.j, this.k));
            super.draw(canvas, paint, f10);
        }
    }
}
