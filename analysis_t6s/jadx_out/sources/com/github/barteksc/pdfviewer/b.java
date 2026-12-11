package com.github.barteksc.pdfviewer;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f20468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f20469b;
    public final /* synthetic */ p222ra.c c;

    public b(p222ra.c cVar, float f10, float f11) {
        this.c = cVar;
        this.f20468a = f10;
        this.f20469b = f11;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        p222ra.c cVar = this.c;
        ((f) cVar.c).o();
        cVar.f();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        p222ra.c cVar = this.c;
        ((f) cVar.c).o();
        ((f) cVar.c).q();
        cVar.f();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((f) this.c.c).u(((Float) valueAnimator.getAnimatedValue()).floatValue(), new PointF(this.f20468a, this.f20469b));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
