package com.ugreen.uikit.drawable;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p023ba.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/uikit/drawable/UCardDrawable;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UCardDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f29787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f29788b;
    public final RectF c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f29789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f29793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f29794i;
    public int j;
    public boolean k;

    public UCardDrawable() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f29787a = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.f29788b = paint2;
        this.c = new RectF();
        this.f29789d = new RectF();
        this.j = 255;
        this.k = true;
    }

    public final int a(int i3) {
        return Color.argb((Color.alpha(i3) * this.j) / 255, Color.red(i3), Color.green(i3), Color.blue(i3));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        h.g(canvas, "canvas");
        if (getBounds().isEmpty()) {
            return;
        }
        int iA = a(this.f29790e);
        Paint paint = this.f29787a;
        paint.setColor(iA);
        RectF rectF = this.c;
        float f10 = this.f29794i;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        float f11 = this.f29793h;
        float f12 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (f11 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return;
        }
        boolean z10 = this.k;
        Paint paint2 = this.f29788b;
        if (z10) {
            paint2.setShader(new LinearGradient(CropImageView.DEFAULT_ASPECT_RATIO, getBounds().top, CropImageView.DEFAULT_ASPECT_RATIO, getBounds().bottom, a(this.f29791f), a(this.f29792g), Shader.TileMode.CLAMP));
            this.k = false;
        }
        float f13 = this.f29794i - (this.f29793h / 2.0f);
        if (f13 >= CropImageView.DEFAULT_ASPECT_RATIO) {
            f12 = f13;
        }
        canvas.drawRoundRect(this.f29789d, f12, f12, paint2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser parser, AttributeSet attrs, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes;
        h.g(resources, "resources");
        h.g(parser, "parser");
        h.g(attrs, "attrs");
        super.inflate(resources, parser, attrs, theme);
        int[] iArr = a.c;
        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attrs, iArr, 0, 0)) == null) {
            typedArrayObtainAttributes = resources.obtainAttributes(attrs, iArr);
        }
        try {
            this.f29790e = typedArrayObtainAttributes.getColor(4, 0);
            this.f29791f = typedArrayObtainAttributes.getColor(1, 0);
            this.f29792g = typedArrayObtainAttributes.getColor(0, 0);
            this.f29793h = typedArrayObtainAttributes.getDimension(2, CropImageView.DEFAULT_ASPECT_RATIO);
            this.f29794i = typedArrayObtainAttributes.getDimension(3, CropImageView.DEFAULT_ASPECT_RATIO);
            typedArrayObtainAttributes.recycle();
            this.f29788b.setStrokeWidth(this.f29793h);
            this.k = true;
        } catch (Throwable th) {
            typedArrayObtainAttributes.recycle();
            throw th;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        h.g(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.c.set(bounds);
        float f10 = this.f29793h / 2.0f;
        RectF rectF = this.f29789d;
        rectF.set(bounds);
        rectF.inset(f10, f10);
        this.k = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        int iP = p000a.a.p(i3, 0, 255);
        if (this.j == iP) {
            return;
        }
        this.j = iP;
        this.k = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f29787a.setColorFilter(colorFilter);
        this.f29788b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
