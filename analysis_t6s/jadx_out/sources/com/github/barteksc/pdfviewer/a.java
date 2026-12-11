package com.github.barteksc.pdfviewer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p222ra.c f20467b;

    public /* synthetic */ a(p222ra.c cVar, int i3) {
        this.f20466a = i3;
        this.f20467b = cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f20466a) {
            case 0:
                p222ra.c cVar = this.f20467b;
                ((f) cVar.c).o();
                cVar.f37528b = false;
                cVar.f();
                break;
            default:
                p222ra.c cVar2 = this.f20467b;
                ((f) cVar2.c).o();
                cVar2.f37528b = false;
                cVar2.f();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f20466a) {
            case 0:
                p222ra.c cVar = this.f20467b;
                ((f) cVar.c).o();
                cVar.f37528b = false;
                cVar.f();
                break;
            default:
                p222ra.c cVar2 = this.f20467b;
                ((f) cVar2.c).o();
                cVar2.f37528b = false;
                cVar2.f();
                break;
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f20466a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f fVar = (f) this.f20467b.c;
                fVar.p(fFloatValue, fVar.getCurrentYOffset());
                fVar.n();
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f fVar2 = (f) this.f20467b.c;
                fVar2.p(fVar2.getCurrentXOffset(), fFloatValue2);
                fVar2.n();
                break;
        }
    }
}
