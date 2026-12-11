package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.internal.k;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ValueAnimator f21481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21482b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f21484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f21485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f21486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f21487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f21488i;
    public boolean j;
    public double k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21489l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f21490m;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f21481a = new ValueAnimator();
        this.c = new ArrayList();
        Paint paint = new Paint();
        this.f21485f = paint;
        this.f21486g = new RectF();
        this.f21490m = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F4.a.j, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        p000a.a.o0(context, R.attr.motionDurationLong2, 200);
        p000a.a.p0(context, R.attr.motionEasingEmphasizedInterpolator, G4.a.f2124b);
        this.f21489l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f21483d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.f21487h = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f21484e = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(CropImageView.DEFAULT_ASPECT_RATIO);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(int i3) {
        return i3 == 2 ? Math.round(this.f21489l * 0.66f) : this.f21489l;
    }

    public final void b(float f10) {
        ValueAnimator valueAnimator = this.f21481a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f11 = f10 % 360.0f;
        this.f21488i = f11;
        this.k = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fA = a(this.f21490m);
        float fCos = (((float) Math.cos(this.k)) * fA) + width;
        float fSin = (fA * ((float) Math.sin(this.k))) + height;
        float f12 = this.f21483d;
        this.f21486g.set(fCos - f12, fSin - f12, fCos + f12, fSin + f12);
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ClockFaceView clockFaceView = (ClockFaceView) ((d) it.next());
            if (Math.abs(clockFaceView.f21474G - f11) > 0.001f) {
                clockFaceView.f21474G = f11;
                clockFaceView.h();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iA = a(this.f21490m);
        float f10 = width;
        float f11 = iA;
        float fCos = (((float) Math.cos(this.k)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.k))) + f12;
        Paint paint = this.f21485f;
        paint.setStrokeWidth(CropImageView.DEFAULT_ASPECT_RATIO);
        int i3 = this.f21483d;
        canvas.drawCircle(fCos, fSin, i3, paint);
        double dSin = Math.sin(this.k);
        double d10 = iA - i3;
        paint.setStrokeWidth(this.f21487h);
        canvas.drawLine(f10, f12, width + ((int) (Math.cos(this.k) * d10)), height + ((int) (d10 * dSin)), paint);
        canvas.drawCircle(f10, f12, this.f21484e, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        if (this.f21481a.isRunning()) {
            return;
        }
        b(this.f21488i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        boolean z12 = false;
        if (actionMasked == 0) {
            this.j = false;
            z10 = true;
            z11 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z11 = this.j;
            if (this.f21482b) {
                this.f21490m = ((float) Math.hypot((double) (x - ((float) (getWidth() / 2))), (double) (y6 - ((float) (getHeight() / 2))))) <= ((float) a(2)) + k.e(12, getContext()) ? 2 : 1;
            }
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
        }
        boolean z13 = this.j;
        int degrees = (int) Math.toDegrees(Math.atan2(y6 - (getHeight() / 2), x - (getWidth() / 2)));
        int i3 = degrees + 90;
        if (i3 < 0) {
            i3 = degrees + 450;
        }
        float f10 = i3;
        boolean z14 = this.f21488i != f10;
        if (z10 && z14) {
            z12 = true;
        } else if (z14 || z11) {
            b(f10);
            z12 = true;
        }
        this.j = z13 | z12;
        return true;
    }
}
