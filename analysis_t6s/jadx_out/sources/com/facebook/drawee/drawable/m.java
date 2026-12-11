package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m extends Drawable implements h, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f19993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19994b = false;
    public boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f19995d = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f19996e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19997f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19998g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f19999h = new Path();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f20000i = new float[8];
    public final float[] j = new float[8];
    public final RectF k = new RectF();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f20001l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f20002m = new RectF();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RectF f20003n = new RectF();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Matrix f20004o = new Matrix();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Matrix f20005p = new Matrix();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Matrix f20006q = new Matrix();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Matrix f20007r = new Matrix();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Matrix f20008s = new Matrix();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Matrix f20009t = new Matrix();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f20010u = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f20011v = false;
    public boolean w = true;
    public t x;

    public m(Drawable drawable) {
        this.f19993a = drawable;
    }

    @Override // com.facebook.drawee.drawable.h
    public final void a(boolean z10) {
        this.f19994b = z10;
        this.w = true;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.h
    public final void b(float f10) {
        if (this.f20010u != f10) {
            this.f20010u = f10;
            this.w = true;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.h
    public final void c() {
        Arrays.fill(this.f20000i, CropImageView.DEFAULT_ASPECT_RATIO);
        this.c = false;
        this.w = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void clearColorFilter() {
        this.f19993a.clearColorFilter();
    }

    @Override // com.facebook.drawee.drawable.h
    public final void d(boolean z10) {
        if (this.f20011v != z10) {
            this.f20011v = z10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        p058e3.a.s();
        this.f19993a.draw(canvas);
        p058e3.a.s();
    }

    @Override // com.facebook.drawee.drawable.h
    public final void g(float[] fArr) {
        float[] fArr2 = this.f20000i;
        if (fArr == null) {
            Arrays.fill(fArr2, CropImageView.DEFAULT_ASPECT_RATIO);
            this.c = false;
        } else {
            p242t2.g.b(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, fArr2, 0, 8);
            this.c = false;
            for (int i3 = 0; i3 < 8; i3++) {
                this.c |= fArr[i3] > CropImageView.DEFAULT_ASPECT_RATIO;
            }
        }
        this.w = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f19993a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f19993a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f19993a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f19993a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f19993a.getOpacity();
    }

    public final void h() {
        float[] fArr;
        if (this.w) {
            Path path = this.f19999h;
            path.reset();
            float f10 = this.f19995d / 2.0f;
            RectF rectF = this.k;
            rectF.inset(f10, f10);
            boolean z10 = this.f19994b;
            float[] fArr2 = this.f20000i;
            if (z10) {
                path.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
            } else {
                int i3 = 0;
                while (true) {
                    fArr = this.j;
                    if (i3 >= fArr.length) {
                        break;
                    }
                    fArr[i3] = (fArr2[i3] + this.f20010u) - (this.f19995d / 2.0f);
                    i3++;
                }
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
            }
            float f11 = (-this.f19995d) / 2.0f;
            rectF.inset(f11, f11);
            Path path2 = this.f19996e;
            path2.reset();
            float f12 = this.f20010u + CropImageView.DEFAULT_ASPECT_RATIO;
            rectF.inset(f12, f12);
            if (this.f19994b) {
                path2.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
            } else {
                path2.addRoundRect(rectF, fArr2, Path.Direction.CW);
            }
            float f13 = -f12;
            rectF.inset(f13, f13);
            path2.setFillType(Path.FillType.WINDING);
            this.w = false;
        }
    }

    public void i() {
        t tVar = this.x;
        Matrix matrix = this.f20006q;
        RectF rectF = this.k;
        if (tVar != null) {
            tVar.getTransform(matrix);
            this.x.getRootBounds(rectF);
        } else {
            matrix.reset();
            rectF.set(getBounds());
        }
        Drawable drawable = this.f19993a;
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        RectF rectF2 = this.f20002m;
        rectF2.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, intrinsicWidth, intrinsicHeight);
        Rect bounds = drawable.getBounds();
        RectF rectF3 = this.f20003n;
        rectF3.set(bounds);
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        Matrix matrix2 = this.f20004o;
        matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
        Matrix matrix3 = this.f20007r;
        boolean zEquals = matrix.equals(matrix3);
        Matrix matrix4 = this.f20005p;
        if (!zEquals || !matrix2.equals(matrix4)) {
            this.f19997f = true;
            matrix.invert(this.f20008s);
            Matrix matrix5 = this.f20009t;
            matrix5.set(matrix);
            matrix5.preConcat(matrix2);
            matrix3.set(matrix);
            matrix4.set(matrix2);
        }
        RectF rectF4 = this.f20001l;
        if (rectF.equals(rectF4)) {
            return;
        }
        this.w = true;
        rectF4.set(rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f19993a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f19993a.setAlpha(i3);
    }

    @Override // com.facebook.drawee.drawable.h
    public final void setBorder(int i3, float f10) {
        if (this.f19998g == i3 && this.f19995d == f10) {
            return;
        }
        this.f19998g = i3;
        this.f19995d = f10;
        this.w = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(int i3, PorterDuff.Mode mode) {
        this.f19993a.setColorFilter(i3, mode);
    }

    @Override // com.facebook.drawee.drawable.s
    public final void setTransformCallback(t tVar) {
        this.x = tVar;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19993a.setColorFilter(colorFilter);
    }

    public void e() {
    }

    @Override // com.facebook.drawee.drawable.h
    public final void f() {
    }
}
