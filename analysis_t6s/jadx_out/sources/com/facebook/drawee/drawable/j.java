package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends Drawable implements h {
    public final int k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f19971a = new float[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f19972b = new float[8];
    public final Paint c = new Paint(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19973d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f19974e = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f19975f = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19976g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19977h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f19978i = new Path();
    public final Path j = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f19979l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19980m = 255;

    public j(int i3) {
        this.k = 0;
        if (this.k != i3) {
            this.k = i3;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.h
    public final void a(boolean z10) {
        this.f19973d = z10;
        h();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.h
    public final void b(float f10) {
        if (this.f19975f != f10) {
            this.f19975f = f10;
            h();
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.h
    public final void c() {
        Arrays.fill(this.f19971a, CropImageView.DEFAULT_ASPECT_RATIO);
        h();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.h
    public final void d(boolean z10) {
        if (this.f19977h != z10) {
            this.f19977h = z10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int iB = com.bumptech.glide.e.B(this.k, this.f19980m);
        Paint paint = this.c;
        paint.setColor(iB);
        paint.setStyle(Paint.Style.FILL);
        paint.setFilterBitmap(this.f19977h);
        canvas.drawPath(this.f19978i, paint);
        if (this.f19974e != CropImageView.DEFAULT_ASPECT_RATIO) {
            paint.setColor(com.bumptech.glide.e.B(this.f19976g, this.f19980m));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.f19974e);
            canvas.drawPath(this.j, paint);
        }
    }

    @Override // com.facebook.drawee.drawable.h
    public final void g(float[] fArr) {
        float[] fArr2 = this.f19971a;
        if (fArr == null) {
            Arrays.fill(fArr2, CropImageView.DEFAULT_ASPECT_RATIO);
        } else {
            p242t2.g.b(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, fArr2, 0, 8);
        }
        h();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f19980m;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int iB = com.bumptech.glide.e.B(this.k, this.f19980m) >>> 24;
        if (iB != 0) {
            return iB != 255 ? -3 : -1;
        }
        return -2;
    }

    public final void h() {
        float[] fArr;
        Path path = this.f19978i;
        path.reset();
        Path path2 = this.j;
        path2.reset();
        Rect bounds = getBounds();
        RectF rectF = this.f19979l;
        rectF.set(bounds);
        float f10 = this.f19974e / 2.0f;
        rectF.inset(f10, f10);
        boolean z10 = this.f19973d;
        float[] fArr2 = this.f19971a;
        if (z10) {
            path2.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i3 = 0;
            while (true) {
                fArr = this.f19972b;
                if (i3 >= fArr.length) {
                    break;
                }
                fArr[i3] = (fArr2[i3] + this.f19975f) - (this.f19974e / 2.0f);
                i3++;
            }
            path2.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
        float f11 = (-this.f19974e) / 2.0f;
        rectF.inset(f11, f11);
        float f12 = this.f19975f + CropImageView.DEFAULT_ASPECT_RATIO;
        rectF.inset(f12, f12);
        if (this.f19973d) {
            path.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
        } else {
            path.addRoundRect(rectF, fArr2, Path.Direction.CW);
        }
        float f13 = -f12;
        rectF.inset(f13, f13);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        h();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        if (i3 != this.f19980m) {
            this.f19980m = i3;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.h
    public final void setBorder(int i3, float f10) {
        if (this.f19976g != i3) {
            this.f19976g = i3;
            invalidateSelf();
        }
        if (this.f19974e != f10) {
            this.f19974e = f10;
            h();
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.h
    public final void e() {
    }

    @Override // com.facebook.drawee.drawable.h
    public final void f() {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
