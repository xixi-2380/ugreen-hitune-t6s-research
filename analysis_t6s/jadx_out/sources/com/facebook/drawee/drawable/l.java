package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoundedCornersDrawable$Type f19982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f19983b;
    public final float[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f19984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f19985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f19987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19989i;
    public float j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Path f19990l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Path f19991m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RectF f19992n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Drawable drawable) {
        super(drawable);
        drawable.getClass();
        this.f19982a = RoundedCornersDrawable$Type.OVERLAY_COLOR;
        this.f19983b = new RectF();
        this.c = new float[8];
        this.f19984d = new float[8];
        this.f19985e = new Paint(1);
        this.f19986f = false;
        this.f19987g = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f19988h = 0;
        this.f19989i = 0;
        this.j = CropImageView.DEFAULT_ASPECT_RATIO;
        this.k = false;
        this.f19990l = new Path();
        this.f19991m = new Path();
        this.f19992n = new RectF();
    }

    @Override // com.facebook.drawee.drawable.h
    public final void a(boolean z10) {
        this.f19986f = z10;
        h();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.h
    public final void b(float f10) {
        this.j = f10;
        h();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.h
    public final void c() {
        Arrays.fill(this.c, CropImageView.DEFAULT_ASPECT_RATIO);
        h();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.h
    public final void d(boolean z10) {
        if (this.k != z10) {
            this.k = z10;
            invalidateSelf();
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        Rect bounds = getBounds();
        RectF rectF = this.f19983b;
        rectF.set(bounds);
        int i3 = k.f19981a[this.f19982a.ordinal()];
        Path path = this.f19990l;
        Paint paint = this.f19985e;
        if (i3 == 1) {
            canvas2 = canvas;
            int iSave = canvas2.save();
            canvas2.clipPath(path);
            super.draw(canvas2);
            canvas2.restoreToCount(iSave);
        } else if (i3 != 2) {
            canvas2 = canvas;
        } else {
            super.draw(canvas);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f19989i);
            paint.setStrokeWidth(CropImageView.DEFAULT_ASPECT_RATIO);
            paint.setFilterBitmap(this.k);
            path.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(path, paint);
            if (this.f19986f) {
                float fWidth = ((rectF.width() - rectF.height()) + this.f19987g) / 2.0f;
                float fHeight = ((rectF.height() - rectF.width()) + this.f19987g) / 2.0f;
                if (fWidth > CropImageView.DEFAULT_ASPECT_RATIO) {
                    float f10 = rectF.left;
                    canvas2 = canvas;
                    canvas2.drawRect(f10, rectF.top, f10 + fWidth, rectF.bottom, paint);
                    float f11 = rectF.right;
                    canvas2.drawRect(f11 - fWidth, rectF.top, f11, rectF.bottom, paint);
                } else {
                    canvas2 = canvas;
                }
                if (fHeight > CropImageView.DEFAULT_ASPECT_RATIO) {
                    float f12 = rectF.left;
                    float f13 = rectF.top;
                    canvas2.drawRect(f12, f13, rectF.right, f13 + fHeight, paint);
                    float f14 = rectF.left;
                    float f15 = rectF.bottom;
                    canvas2.drawRect(f14, f15 - fHeight, rectF.right, f15, paint);
                }
            } else {
                canvas2 = canvas;
            }
        }
        if (this.f19988h != 0) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(this.f19988h);
            paint.setStrokeWidth(this.f19987g);
            path.setFillType(Path.FillType.EVEN_ODD);
            canvas2.drawPath(this.f19991m, paint);
        }
    }

    @Override // com.facebook.drawee.drawable.h
    public final void f() {
        h();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.h
    public final void g(float[] fArr) {
        float[] fArr2 = this.c;
        if (fArr == null) {
            Arrays.fill(fArr2, CropImageView.DEFAULT_ASPECT_RATIO);
        } else {
            p242t2.g.b(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, fArr2, 0, 8);
        }
        h();
        invalidateSelf();
    }

    public final void h() {
        float[] fArr;
        Path path = this.f19990l;
        path.reset();
        Path path2 = this.f19991m;
        path2.reset();
        Rect bounds = getBounds();
        RectF rectF = this.f19992n;
        rectF.set(bounds);
        float f10 = this.j;
        rectF.inset(f10, f10);
        if (this.f19982a == RoundedCornersDrawable$Type.OVERLAY_COLOR) {
            path.addRect(rectF, Path.Direction.CW);
        }
        boolean z10 = this.f19986f;
        float[] fArr2 = this.c;
        if (z10) {
            path.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
        } else {
            path.addRoundRect(rectF, fArr2, Path.Direction.CW);
        }
        float f11 = this.j;
        rectF.inset(-f11, -f11);
        float f12 = this.f19987g;
        rectF.inset(f12 / 2.0f, f12 / 2.0f);
        if (this.f19986f) {
            path2.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i3 = 0;
            while (true) {
                fArr = this.f19984d;
                if (i3 >= fArr.length) {
                    break;
                }
                fArr[i3] = (fArr2[i3] + this.j) - (this.f19987g / 2.0f);
                i3++;
            }
            path2.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
        float f13 = this.f19987g;
        rectF.inset((-f13) / 2.0f, (-f13) / 2.0f);
    }

    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        h();
    }

    @Override // com.facebook.drawee.drawable.h
    public final void setBorder(int i3, float f10) {
        this.f19988h = i3;
        this.f19987g = f10;
        h();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.h
    public final void e() {
    }
}
