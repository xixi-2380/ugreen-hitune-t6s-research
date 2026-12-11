package com.facebook.shimmer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.yalantis.ucrop.view.CropImageView;
import p277x3.a;
import p277x3.b;
import p277x3.c;
import p277x3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ShimmerFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f20401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f20402b;
    public final boolean c;

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        b bVar;
        super(context, attributeSet);
        this.f20401a = new Paint();
        d dVar = new d();
        this.f20402b = dVar;
        this.c = true;
        setWillNotDraw(false);
        dVar.setCallback(this);
        if (attributeSet == null) {
            a(new b(0).V0());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f38369a, 0, 0);
        try {
            if (typedArrayObtainStyledAttributes.hasValue(4) && typedArrayObtainStyledAttributes.getBoolean(4, false)) {
                bVar = new b(1);
                ((c) bVar.f158b).f38382p = false;
            } else {
                bVar = new b(0);
            }
            a(bVar.X0(typedArrayObtainStyledAttributes).V0());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void a(c cVar) {
        boolean zIsStarted;
        d dVar = this.f20402b;
        dVar.f38391f = cVar;
        if (cVar != null) {
            dVar.f38388b.setXfermode(new PorterDuffXfermode(dVar.f38391f.f38382p ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        }
        dVar.b();
        if (dVar.f38391f != null) {
            ValueAnimator valueAnimator = dVar.f38390e;
            if (valueAnimator != null) {
                zIsStarted = valueAnimator.isStarted();
                dVar.f38390e.cancel();
                dVar.f38390e.removeAllUpdateListeners();
            } else {
                zIsStarted = false;
            }
            c cVar2 = dVar.f38391f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, (cVar2.f38386t / cVar2.f38385s) + 1.0f);
            dVar.f38390e = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setRepeatMode(dVar.f38391f.f38384r);
            dVar.f38390e.setRepeatCount(dVar.f38391f.f38383q);
            ValueAnimator valueAnimator2 = dVar.f38390e;
            c cVar3 = dVar.f38391f;
            valueAnimator2.setDuration(cVar3.f38385s + cVar3.f38386t);
            dVar.f38390e.addUpdateListener(dVar.f38387a);
            if (zIsStarted) {
                dVar.f38390e.start();
            }
        }
        dVar.invalidateSelf();
        if (cVar == null || !cVar.f38380n) {
            setLayerType(0, null);
        } else {
            setLayerType(2, this.f20401a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.c) {
            this.f20402b.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f20402b.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d dVar = this.f20402b;
        ValueAnimator valueAnimator = dVar.f38390e;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            return;
        }
        dVar.f38390e.cancel();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        this.f20402b.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f20402b;
    }
}
