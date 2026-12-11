package p184o7;

import Z0.g;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends g implements Animatable, ValueAnimator.AnimatorUpdateListener {
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f36295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Path f36296g;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint = (Paint) this.f6399b;
        Path path = this.f36296g;
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        float f10 = iWidth;
        float fMax = Math.max(1.0f, f10 / 22.0f);
        if (this.c != iWidth || this.f36293d != iHeight) {
            path.reset();
            float f11 = f10 - fMax;
            float f12 = iHeight / 2.0f;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f11, f12, fMax, direction);
            float f13 = f10 - (5.0f * fMax);
            path.addRect(f13, f12 - fMax, f11, f12 + fMax, direction);
            path.addCircle(f13, f12, fMax, direction);
            this.c = iWidth;
            this.f36293d = iHeight;
        }
        canvas.save();
        float f14 = f10 / 2.0f;
        float f15 = iHeight / 2.0f;
        canvas.rotate(this.f36294e, f14, f15);
        for (int i3 = 0; i3 < 12; i3++) {
            paint.setAlpha((i3 + 5) * 17);
            canvas.rotate(30.0f, f14, f15);
            canvas.drawPath(path, paint);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f36295f.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f36294e = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.f36295f;
        if (valueAnimator.isRunning()) {
            return;
        }
        valueAnimator.addUpdateListener(this);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        ValueAnimator valueAnimator = this.f36295f;
        if (valueAnimator.isRunning()) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
    }
}
