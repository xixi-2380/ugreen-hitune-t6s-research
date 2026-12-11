package K2;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.facebook.drawee.drawable.q;
import com.quick.qt.analytics.pro.az;
import com.yalantis.ucrop.view.CropImageView;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3038b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f3040e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3043h;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3047n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3048o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3049p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3050q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3051r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f3052s;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f3041f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3044i = 80;
    public final Paint j = new Paint(1);
    public final Matrix k = new Matrix();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f3045l = new Rect();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f3046m = new RectF();

    public a() {
        b();
    }

    public final void a(Canvas canvas, String str, String str2, int i3) {
        String strM = o.m(str, ": ");
        Paint paint = this.j;
        float fMeasureText = paint.measureText(strM);
        float fMeasureText2 = paint.measureText(str2);
        paint.setColor(1711276032);
        int i10 = this.f3050q;
        int i11 = this.f3051r;
        canvas.drawRect(i10 - 4, i11 + 8, i10 + fMeasureText + fMeasureText2 + 4.0f, i11 + this.f3049p + 8, paint);
        paint.setColor(-1);
        canvas.drawText(strM, this.f3050q, this.f3051r, paint);
        paint.setColor(i3);
        canvas.drawText(str2, this.f3050q + fMeasureText, this.f3051r, paint);
        this.f3051r += this.f3049p;
    }

    public final void b() {
        this.f3038b = -1;
        this.c = -1;
        this.f3039d = -1;
        this.f3041f = new HashMap();
        this.f3042g = -1;
        this.f3043h = -1;
        this.f3037a = "none";
        invalidateSelf();
        this.f3052s = -1L;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.j;
        paint.setStyle(style);
        paint.setStrokeWidth(2.0f);
        paint.setColor(-26624);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, paint);
        Paint.Style style2 = Paint.Style.FILL;
        paint.setStyle(style2);
        paint.setColor(0);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, paint);
        paint.setStyle(style2);
        paint.setStrokeWidth(CropImageView.DEFAULT_ASPECT_RATIO);
        paint.setColor(-1);
        this.f3050q = this.f3047n;
        this.f3051r = this.f3048o;
        a(canvas, "ID", this.f3037a, -1);
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        Locale locale = Locale.US;
        a(canvas, "D", iWidth + "x" + iHeight, -1);
        if (bounds.height() > 0) {
            a(canvas, "DAR", String.valueOf(Float.valueOf(bounds.width() / bounds.height())), -1);
        }
        int i3 = this.f3038b;
        int i10 = this.c;
        q qVar = this.f3040e;
        int iWidth2 = getBounds().width();
        int iHeight2 = getBounds().height();
        int i11 = -65536;
        if (iWidth2 > 0 && iHeight2 > 0 && i3 > 0 && i10 > 0) {
            if (qVar != null) {
                Rect rect = this.f3045l;
                rect.top = 0;
                rect.left = 0;
                rect.right = iWidth2;
                rect.bottom = iHeight2;
                Matrix matrix = this.k;
                matrix.reset();
                qVar.getTransform(matrix, this.f3045l, i3, i10, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                RectF rectF = this.f3046m;
                rectF.top = CropImageView.DEFAULT_ASPECT_RATIO;
                rectF.left = CropImageView.DEFAULT_ASPECT_RATIO;
                rectF.right = i3;
                rectF.bottom = i10;
                matrix.mapRect(rectF);
                int iWidth3 = (int) rectF.width();
                int iHeight3 = (int) rectF.height();
                iWidth2 = Math.min(iWidth2, iWidth3);
                iHeight2 = Math.min(iHeight2, iHeight3);
            }
            float f10 = iWidth2;
            float f11 = f10 * 0.1f;
            float f12 = f10 * 0.5f;
            float f13 = iHeight2;
            float f14 = 0.1f * f13;
            float f15 = f13 * 0.5f;
            int iAbs = Math.abs(i3 - iWidth2);
            int iAbs2 = Math.abs(i10 - iHeight2);
            float f16 = iAbs;
            if (f16 < f11 && iAbs2 < f14) {
                i11 = -16711936;
            } else if (f16 < f12 && iAbs2 < f15) {
                i11 = -256;
            }
        }
        a(canvas, "I", this.f3038b + "x" + this.c, i11);
        int i12 = this.c;
        if (i12 > 0) {
            a(canvas, "IAR", String.valueOf(Float.valueOf(this.f3038b / i12)), -1);
        }
        a(canvas, "I", (this.f3039d / 1024) + " KiB", -1);
        int i13 = this.f3042g;
        if (i13 > 0) {
            a(canvas, "anim", d1.k(i13, this.f3043h, "f ", ", l "), -1);
        }
        q qVar2 = this.f3040e;
        if (qVar2 != null) {
            a(canvas, "scale", String.valueOf(qVar2), -1);
        }
        long j = this.f3052s;
        if (j >= 0) {
            a(canvas, az.aH, j + " ms", -1);
        }
        for (Map.Entry entry : this.f3041f.entrySet()) {
            a(canvas, (String) entry.getKey(), (String) entry.getValue(), -1);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int iMin = Math.min(40, Math.max(10, Math.min(rect.width() / 8, rect.height() / 9)));
        this.j.setTextSize(iMin);
        int i3 = iMin + 8;
        this.f3049p = i3;
        int i10 = this.f3044i;
        if (i10 == 80) {
            this.f3049p = i3 * (-1);
        }
        this.f3047n = rect.left + 10;
        this.f3048o = i10 == 80 ? rect.bottom - 10 : rect.top + 20;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
