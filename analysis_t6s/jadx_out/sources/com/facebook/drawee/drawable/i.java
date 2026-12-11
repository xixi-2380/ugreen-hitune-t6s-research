package com.facebook.drawee.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends m {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final /* synthetic */ int f19965D = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Bitmap f19966A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public WeakReference f19967B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public RectF f19968C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Paint f19969y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Paint f19970z;

    public i(Resources resources, Bitmap bitmap, Paint paint) {
        super(new BitmapDrawable(resources, bitmap));
        Paint paint2 = new Paint();
        this.f19969y = paint2;
        Paint paint3 = new Paint(1);
        this.f19970z = paint3;
        this.f19968C = null;
        this.f19966A = bitmap;
        if (paint != null) {
            paint2.set(paint);
        }
        paint2.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Shader shader;
        p058e3.a.s();
        if (!((this.f19994b || this.c || this.f19995d > CropImageView.DEFAULT_ASPECT_RATIO) && this.f19966A != null)) {
            super.draw(canvas);
            p058e3.a.s();
            return;
        }
        i();
        h();
        WeakReference weakReference = this.f19967B;
        Paint paint = this.f19969y;
        Bitmap bitmap = this.f19966A;
        if (weakReference == null || weakReference.get() != bitmap) {
            this.f19967B = new WeakReference(bitmap);
            if (bitmap != null) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                this.f19997f = true;
            }
        }
        if (this.f19997f && (shader = paint.getShader()) != null) {
            shader.setLocalMatrix(this.f20009t);
            this.f19997f = false;
        }
        paint.setFilterBitmap(this.f20011v);
        int iSave = canvas.save();
        canvas.concat(this.f20008s);
        RectF rectF = this.f19968C;
        Path path = this.f19996e;
        if (rectF != null) {
            int iSave2 = canvas.save();
            canvas.clipRect(this.f19968C);
            canvas.drawPath(path, paint);
            canvas.restoreToCount(iSave2);
        } else {
            canvas.drawPath(path, paint);
        }
        float f10 = this.f19995d;
        if (f10 > CropImageView.DEFAULT_ASPECT_RATIO) {
            Paint paint2 = this.f19970z;
            paint2.setStrokeWidth(f10);
            paint2.setColor(com.bumptech.glide.e.B(this.f19998g, paint.getAlpha()));
            canvas.drawPath(this.f19999h, paint2);
        }
        canvas.restoreToCount(iSave);
        p058e3.a.s();
    }

    @Override // com.facebook.drawee.drawable.m
    public final void i() {
        super.i();
        if (this.f19968C == null) {
            this.f19968C = new RectF();
        }
        this.f20009t.mapRect(this.f19968C, this.f20002m);
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        super.setAlpha(i3);
        Paint paint = this.f19969y;
        if (i3 != paint.getAlpha()) {
            paint.setAlpha(i3);
            super.setAlpha(i3);
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f19969y.setColorFilter(colorFilter);
    }

    @Override // com.facebook.drawee.drawable.m, com.facebook.drawee.drawable.h
    public final void e() {
    }
}
