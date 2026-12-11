package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends Drawable implements Drawable.Callback, t, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f19944a;
    public final Drawable[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c[] f19946d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Drawable[] f19951i;
    public final int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19952l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f19953m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int[] f19954n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int[] f19955o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f19956p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean[] f19957q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f19958r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f19959s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f19960t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f19945b = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f19947e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19948f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19949g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19950h = false;

    public e(Drawable[] drawableArr) {
        Drawable[] drawableArr2;
        this.c = drawableArr;
        int i3 = 0;
        while (true) {
            drawableArr2 = this.c;
            if (i3 >= drawableArr2.length) {
                break;
            }
            com.bumptech.glide.e.P(drawableArr2[i3], this, this);
            i3++;
        }
        this.f19946d = new c[drawableArr2.length];
        this.f19960t = true;
        if (!(drawableArr.length >= 1)) {
            throw new IllegalStateException("At least one layer required!");
        }
        this.f19951i = drawableArr;
        int[] iArr = new int[drawableArr.length];
        this.f19954n = iArr;
        int[] iArr2 = new int[drawableArr.length];
        this.f19955o = iArr2;
        this.f19956p = 255;
        boolean[] zArr = new boolean[drawableArr.length];
        this.f19957q = zArr;
        this.f19958r = 0;
        this.j = 2;
        this.k = 2;
        Arrays.fill(iArr, 0);
        iArr[0] = 255;
        Arrays.fill(iArr2, 0);
        iArr2[0] = 255;
        Arrays.fill(zArr, false);
        zArr[0] = true;
    }

    public final void a() {
        this.f19958r--;
        invalidateSelf();
    }

    public final void b() {
        this.k = 2;
        for (int i3 = 0; i3 < this.f19951i.length; i3++) {
            this.f19955o[i3] = this.f19957q[i3] ? 255 : 0;
        }
        invalidateSelf();
    }

    public final Drawable c(int i3) {
        p242t2.g.a(Boolean.valueOf(i3 >= 0));
        Drawable[] drawableArr = this.c;
        p242t2.g.a(Boolean.valueOf(i3 < drawableArr.length));
        return drawableArr[i3];
    }

    public final Drawable d(Drawable drawable, int i3) {
        if (!(i3 >= 0)) {
            throw new IllegalArgumentException();
        }
        Drawable[] drawableArr = this.c;
        if (!(i3 < drawableArr.length)) {
            throw new IllegalArgumentException();
        }
        Drawable drawable2 = drawableArr[i3];
        if (drawable != drawable2) {
            if (drawable != null && this.f19950h) {
                drawable.mutate();
            }
            com.bumptech.glide.e.P(drawableArr[i3], null, null);
            com.bumptech.glide.e.P(drawable, null, null);
            com.bumptech.glide.e.Q(drawable, this.f19945b);
            com.bumptech.glide.e.l(drawable, this);
            com.bumptech.glide.e.P(drawable, this, this);
            this.f19949g = false;
            drawableArr[i3] = drawable;
            invalidateSelf();
        }
        return drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean zE;
        int i3;
        int i10 = this.k;
        Drawable[] drawableArr = this.f19951i;
        int[] iArr = this.f19955o;
        if (i10 == 0) {
            System.arraycopy(iArr, 0, this.f19954n, 0, drawableArr.length);
            this.f19953m = SystemClock.uptimeMillis();
            zE = e(this.f19952l == 0 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO);
            if (!this.f19959s && (i3 = this.j) >= 0) {
                boolean[] zArr = this.f19957q;
                if (i3 < zArr.length && zArr[i3]) {
                    this.f19959s = true;
                }
            }
            this.k = zE ? 2 : 1;
        } else if (i10 != 1) {
            zE = true;
        } else {
            p242t2.g.e(this.f19952l > 0);
            zE = e((SystemClock.uptimeMillis() - this.f19953m) / this.f19952l);
            this.k = zE ? 2 : 1;
        }
        for (int i11 = 0; i11 < drawableArr.length; i11++) {
            Drawable drawable = drawableArr[i11];
            int iCeil = (int) Math.ceil(((double) (iArr[i11] * this.f19956p)) / 255.0d);
            if (drawable != null && iCeil > 0) {
                this.f19958r++;
                if (this.f19960t) {
                    drawable.mutate();
                }
                drawable.setAlpha(iCeil);
                this.f19958r--;
                drawable.draw(canvas);
            }
        }
        if (!zE) {
            invalidateSelf();
        } else if (this.f19959s) {
            this.f19959s = false;
        }
    }

    public final boolean e(float f10) {
        boolean z10 = true;
        for (int i3 = 0; i3 < this.f19951i.length; i3++) {
            boolean z11 = this.f19957q[i3];
            int i10 = (int) (((z11 ? 1 : -1) * 255 * f10) + this.f19954n[i3]);
            int[] iArr = this.f19955o;
            iArr[i3] = i10;
            if (i10 < 0) {
                iArr[i3] = 0;
            }
            if (iArr[i3] > 255) {
                iArr[i3] = 255;
            }
            if (z11 && iArr[i3] < 255) {
                z10 = false;
            }
            if (!z11 && iArr[i3] > 0) {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f19956p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i3 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i3 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i3];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicHeight());
            }
            i3++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i3 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i3 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i3];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicWidth());
            }
            i3++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable[] drawableArr = this.c;
        if (drawableArr.length == 0) {
            return -2;
        }
        int iResolveOpacity = -1;
        for (int i3 = 1; i3 < drawableArr.length; i3++) {
            Drawable drawable = drawableArr[i3];
            if (drawable != null) {
                iResolveOpacity = Drawable.resolveOpacity(iResolveOpacity, drawable.getOpacity());
            }
        }
        return iResolveOpacity;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        int i3 = 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i3 >= drawableArr.length) {
                return true;
            }
            Drawable drawable = drawableArr[i3];
            if (drawable != null) {
                Rect rect2 = this.f19947e;
                drawable.getPadding(rect2);
                rect.left = Math.max(rect.left, rect2.left);
                rect.top = Math.max(rect.top, rect2.top);
                rect.right = Math.max(rect.right, rect2.right);
                rect.bottom = Math.max(rect.bottom, rect2.bottom);
            }
            i3++;
        }
    }

    @Override // com.facebook.drawee.drawable.t
    public final void getRootBounds(RectF rectF) {
        t tVar = this.f19944a;
        if (tVar != null) {
            tVar.getRootBounds(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // com.facebook.drawee.drawable.t
    public final void getTransform(Matrix matrix) {
        t tVar = this.f19944a;
        if (tVar != null) {
            tVar.getTransform(matrix);
        } else {
            matrix.reset();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.f19958r == 0) {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (!this.f19949g) {
            this.f19948f = false;
            int i3 = 0;
            while (true) {
                Drawable[] drawableArr = this.c;
                boolean z10 = true;
                if (i3 >= drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i3];
                boolean z11 = this.f19948f;
                if (drawable == null || !drawable.isStateful()) {
                    z10 = false;
                }
                this.f19948f = z11 | z10;
                i3++;
            }
            this.f19949g = true;
        }
        return this.f19948f;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        int i3 = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i3 >= drawableArr.length) {
                this.f19950h = true;
                return this;
            }
            Drawable drawable = drawableArr[i3];
            if (drawable != null) {
                drawable.mutate();
            }
            i3++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int i3 = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i3 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i3];
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            i3++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i3) {
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i10 >= drawableArr.length) {
                return z10;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null && drawable.setLevel(i3)) {
                z10 = true;
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int i3 = 0;
        boolean z10 = false;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i3 >= drawableArr.length) {
                return z10;
            }
            Drawable drawable = drawableArr[i3];
            if (drawable != null && drawable.setState(iArr)) {
                z10 = true;
            }
            i3++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        if (this.f19956p != i3) {
            this.f19956p = i3;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f19945b;
        dVar.c = colorFilter;
        int i3 = 0;
        dVar.f19941b = colorFilter != null;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i3 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i3];
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
            i3++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z10) {
        this.f19945b.f19942d = z10 ? 1 : 0;
        int i3 = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i3 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i3];
            if (drawable != null) {
                drawable.setDither(z10);
            }
            i3++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z10) {
        this.f19945b.f19943e = z10 ? 1 : 0;
        int i3 = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i3 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i3];
            if (drawable != null) {
                drawable.setFilterBitmap(z10);
            }
            i3++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f10, float f11) {
        int i3 = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i3 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i3];
            if (drawable != null) {
                drawable.setHotspot(f10, f11);
            }
            i3++;
        }
    }

    @Override // com.facebook.drawee.drawable.s
    public final void setTransformCallback(t tVar) {
        this.f19944a = tVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        int i3 = 0;
        while (true) {
            Drawable[] drawableArr = this.c;
            if (i3 >= drawableArr.length) {
                return visible;
            }
            Drawable drawable = drawableArr[i3];
            if (drawable != null) {
                drawable.setVisible(z10, z11);
            }
            i3++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
