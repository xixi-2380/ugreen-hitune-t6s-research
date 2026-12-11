package Y4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6214b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6217f;

    public final void b(Canvas canvas, Paint paint, float f10, float f11, int i3, int i10, int i11) {
        float f12;
        float fM = com.facebook.imagepipeline.nativecode.b.m(f10, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        float fM2 = com.facebook.imagepipeline.nativecode.b.m(f11, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        float fM3 = F0.a.M(1.0f - this.f6217f, 1.0f, fM);
        float fM4 = F0.a.M(1.0f - this.f6217f, 1.0f, fM2);
        int iM = (int) ((com.facebook.imagepipeline.nativecode.b.m(fM3, CropImageView.DEFAULT_ASPECT_RATIO, 0.01f) * i10) / 0.01f);
        float fM5 = 1.0f - com.facebook.imagepipeline.nativecode.b.m(fM4, 0.99f, 1.0f);
        float f13 = this.f6214b;
        int i12 = (int) ((fM3 * f13) + iM);
        int i13 = (int) ((fM4 * f13) - ((int) ((fM5 * i11) / 0.01f)));
        float f14 = (-f13) / 2.0f;
        if (i12 <= i13) {
            float f15 = this.f6215d;
            float f16 = i12 + f15;
            float f17 = i13 - f15;
            float f18 = f15 * 2.0f;
            paint.setColor(i3);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.c);
            if (f16 >= f17) {
                c(canvas, paint, new PointF(f16 + f14, CropImageView.DEFAULT_ASPECT_RATIO), new PointF(f17 + f14, CropImageView.DEFAULT_ASPECT_RATIO), f18, this.c);
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(this.f6216e ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            float f19 = f16 + f14;
            float f20 = f17 + f14;
            canvas.drawLine(f19, CropImageView.DEFAULT_ASPECT_RATIO, f20, CropImageView.DEFAULT_ASPECT_RATIO, paint);
            if (this.f6216e || this.f6215d <= CropImageView.DEFAULT_ASPECT_RATIO) {
                return;
            }
            paint.setStyle(Paint.Style.FILL);
            if (f16 > CropImageView.DEFAULT_ASPECT_RATIO) {
                f12 = f18;
                c(canvas, paint, new PointF(f19, CropImageView.DEFAULT_ASPECT_RATIO), null, f12, this.c);
            } else {
                f12 = f18;
            }
            if (f17 < this.f6214b) {
                c(canvas, paint, new PointF(f20, CropImageView.DEFAULT_ASPECT_RATIO), null, f12, this.c);
            }
        }
    }

    public final void c(Canvas canvas, Paint paint, PointF pointF, PointF pointF2, float f10, float f11) {
        float fMin = Math.min(f11, this.c);
        float f12 = f10 / 2.0f;
        float fMin2 = Math.min(f12, (this.f6215d * fMin) / this.c);
        RectF rectF = new RectF((-f10) / 2.0f, (-fMin) / 2.0f, f12, fMin / 2.0f);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (pointF2 != null) {
            canvas.translate(pointF2.x, pointF2.y);
            Path path = new Path();
            path.addRoundRect(rectF, fMin2, fMin2, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.translate(-pointF2.x, -pointF2.y);
        }
        canvas.translate(pointF.x, pointF.y);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    public final void d(Canvas canvas, Paint paint, float f10, float f11, int i3, int i10, int i11) {
        b(canvas, paint, f10, f11, J.c.o(i3, i10), i11, i11);
    }
}
