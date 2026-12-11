package com.baidu.mapapi.map;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class y implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ViewGroup.LayoutParams f17902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ SwipeDismissTouchListener f17903b;

    public y(SwipeDismissTouchListener swipeDismissTouchListener, ViewGroup.LayoutParams layoutParams) {
        this.f17903b = swipeDismissTouchListener;
        this.f17902a = layoutParams;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17902a.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.f17903b.f17728e.setLayoutParams(this.f17902a);
    }
}
