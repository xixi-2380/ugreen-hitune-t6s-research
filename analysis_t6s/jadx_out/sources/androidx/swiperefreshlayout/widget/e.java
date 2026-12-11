package androidx.swiperefreshlayout.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends Drawable implements Animatable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinearInterpolator f13709g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final B0.a f13710h = new B0.a(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f13711i = {-16777216};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f13712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f13713b;
    public final Resources c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ValueAnimator f13714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f13715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13716f;

    public e(Context context) {
        context.getClass();
        this.c = context.getResources();
        d dVar = new d();
        this.f13712a = dVar;
        dVar.f13698i = f13711i;
        dVar.a(0);
        dVar.f13697h = 2.5f;
        dVar.f13692b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this, dVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f13709g);
        valueAnimatorOfFloat.addListener(new c(this, dVar));
        this.f13714d = valueAnimatorOfFloat;
    }

    public static void d(float f10, d dVar) {
        if (f10 <= 0.75f) {
            dVar.f13708u = dVar.f13698i[dVar.j];
            return;
        }
        float f11 = (f10 - 0.75f) / 0.25f;
        int[] iArr = dVar.f13698i;
        int i3 = dVar.j;
        int i10 = iArr[i3];
        int i11 = iArr[(i3 + 1) % iArr.length];
        int i12 = (i10 >> 24) & 255;
        int i13 = (i10 >> 16) & 255;
        int i14 = (i10 >> 8) & 255;
        int i15 = i10 & 255;
        dVar.f13708u = ((i12 + ((int) ((((i11 >> 24) & 255) - i12) * f11))) << 24) | ((i13 + ((int) ((((i11 >> 16) & 255) - i13) * f11))) << 16) | ((i14 + ((int) ((((i11 >> 8) & 255) - i14) * f11))) << 8) | (i15 + ((int) (f11 * ((i11 & 255) - i15))));
    }

    public final void a(float f10, d dVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f13716f) {
            d(f10, dVar);
            float fFloor = (float) (Math.floor(dVar.f13700m / 0.8f) + 1.0d);
            float f11 = dVar.k;
            float f12 = dVar.f13699l;
            dVar.f13694e = (((f12 - 0.01f) - f11) * f10) + f11;
            dVar.f13695f = f12;
            float f13 = dVar.f13700m;
            dVar.f13696g = d1.a(fFloor, f13, f10, f13);
            return;
        }
        if (f10 != 1.0f || z10) {
            float f14 = dVar.f13700m;
            B0.a aVar = f13710h;
            if (f10 < 0.5f) {
                interpolation = dVar.k;
                interpolation2 = (aVar.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f15 = dVar.k + 0.79f;
                interpolation = f15 - (((1.0f - aVar.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = f15;
            }
            float f16 = (0.20999998f * f10) + f14;
            float f17 = (f10 + this.f13715e) * 216.0f;
            dVar.f13694e = interpolation;
            dVar.f13695f = interpolation2;
            dVar.f13696g = f16;
            this.f13713b = f17;
        }
    }

    public final void b(float f10, float f11, float f12, float f13) {
        float f14 = this.c.getDisplayMetrics().density;
        float f15 = f11 * f14;
        d dVar = this.f13712a;
        dVar.f13697h = f15;
        dVar.f13692b.setStrokeWidth(f15);
        dVar.f13704q = f10 * f14;
        dVar.a(0);
        dVar.f13705r = (int) (f12 * f14);
        dVar.f13706s = (int) (f13 * f14);
    }

    public final void c(int i3) {
        if (i3 == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f13713b, bounds.exactCenterX(), bounds.exactCenterY());
        d dVar = this.f13712a;
        Paint paint = dVar.f13692b;
        RectF rectF = dVar.f13691a;
        float f10 = dVar.f13704q;
        float fMin = (dVar.f13697h / 2.0f) + f10;
        if (f10 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((dVar.f13705r * dVar.f13703p) / 2.0f, dVar.f13697h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f11 = dVar.f13694e;
        float f12 = dVar.f13696g;
        float f13 = (f11 + f12) * 360.0f;
        float f14 = ((dVar.f13695f + f12) * 360.0f) - f13;
        paint.setColor(dVar.f13708u);
        paint.setAlpha(dVar.f13707t);
        float f15 = dVar.f13697h / 2.0f;
        rectF.inset(f15, f15);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, dVar.f13693d);
        float f16 = -f15;
        rectF.inset(f16, f16);
        canvas.drawArc(rectF, f13, f14, false, paint);
        Paint paint2 = dVar.c;
        if (dVar.f13701n) {
            Path path = dVar.f13702o;
            if (path == null) {
                Path path2 = new Path();
                dVar.f13702o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f17 = (dVar.f13705r * dVar.f13703p) / 2.0f;
            dVar.f13702o.moveTo(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            dVar.f13702o.lineTo(dVar.f13705r * dVar.f13703p, CropImageView.DEFAULT_ASPECT_RATIO);
            Path path3 = dVar.f13702o;
            float f18 = dVar.f13705r;
            float f19 = dVar.f13703p;
            path3.lineTo((f18 * f19) / 2.0f, dVar.f13706s * f19);
            dVar.f13702o.offset((rectF.centerX() + fMin2) - f17, (dVar.f13697h / 2.0f) + rectF.centerY());
            dVar.f13702o.close();
            paint2.setColor(dVar.f13708u);
            paint2.setAlpha(dVar.f13707t);
            canvas.save();
            canvas.rotate(f13 + f14, rectF.centerX(), rectF.centerY());
            canvas.drawPath(dVar.f13702o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f13712a.f13707t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f13714d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        this.f13712a.f13707t = i3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f13712a.f13692b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f13714d.cancel();
        d dVar = this.f13712a;
        float f10 = dVar.f13694e;
        dVar.k = f10;
        float f11 = dVar.f13695f;
        dVar.f13699l = f11;
        dVar.f13700m = dVar.f13696g;
        if (f11 != f10) {
            this.f13716f = true;
            this.f13714d.setDuration(666L);
            this.f13714d.start();
            return;
        }
        dVar.a(0);
        dVar.k = CropImageView.DEFAULT_ASPECT_RATIO;
        dVar.f13699l = CropImageView.DEFAULT_ASPECT_RATIO;
        dVar.f13700m = CropImageView.DEFAULT_ASPECT_RATIO;
        dVar.f13694e = CropImageView.DEFAULT_ASPECT_RATIO;
        dVar.f13695f = CropImageView.DEFAULT_ASPECT_RATIO;
        dVar.f13696g = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f13714d.setDuration(1332L);
        this.f13714d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f13714d.cancel();
        this.f13713b = CropImageView.DEFAULT_ASPECT_RATIO;
        d dVar = this.f13712a;
        if (dVar.f13701n) {
            dVar.f13701n = false;
        }
        dVar.a(0);
        dVar.k = CropImageView.DEFAULT_ASPECT_RATIO;
        dVar.f13699l = CropImageView.DEFAULT_ASPECT_RATIO;
        dVar.f13700m = CropImageView.DEFAULT_ASPECT_RATIO;
        dVar.f13694e = CropImageView.DEFAULT_ASPECT_RATIO;
        dVar.f13695f = CropImageView.DEFAULT_ASPECT_RATIO;
        dVar.f13696g = CropImageView.DEFAULT_ASPECT_RATIO;
        invalidateSelf();
    }
}
