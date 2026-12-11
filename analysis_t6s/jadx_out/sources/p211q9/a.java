package p211q9;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.ugreen.iot.R;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Drawable implements Animatable, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f37466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f37467b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f37468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f37469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37470f;

    public a(Context context) {
        Drawable drawable = context.getDrawable(R.drawable.ic_scan_loading);
        h.d(drawable);
        Drawable drawableMutate = drawable.mutate();
        h.f(drawableMutate, "mutate(...)");
        this.f37466a = drawableMutate;
        this.f37468d = 24.0f;
        this.f37469e = 22.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f37466a;
        h.g(canvas, "canvas");
        Rect bounds = getBounds();
        h.f(bounds, "getBounds(...)");
        float fExactCenterX = bounds.exactCenterX();
        float fExactCenterY = bounds.exactCenterY();
        float fMin = (this.f37469e * (Math.min(bounds.width(), bounds.height()) / this.f37468d)) / 2.0f;
        float f10 = this.f37467b;
        int iSave = canvas.save();
        canvas.rotate(f10, fExactCenterX, fExactCenterY);
        try {
            drawable.setBounds((int) (fExactCenterX - fMin), (int) (fExactCenterY - fMin), (int) (fExactCenterX + fMin), (int) (fExactCenterY + fMin));
            drawable.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f37470f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f37470f) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j = jUptimeMillis - this.c;
            this.c = jUptimeMillis;
            this.f37467b = (((j * 180.0f) / 1000.0f) + this.f37467b) % 360.0f;
            invalidateSelf();
            scheduleSelf(this, jUptimeMillis + 16);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        this.f37466a.setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f37466a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.f37470f) {
            return;
        }
        this.f37470f = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.c = jUptimeMillis;
        scheduleSelf(this, jUptimeMillis + 16);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.f37470f) {
            this.f37470f = false;
            unscheduleSelf(this);
        }
    }
}
