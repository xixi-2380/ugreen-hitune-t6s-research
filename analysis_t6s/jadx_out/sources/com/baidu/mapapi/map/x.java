package com.baidu.mapapi.map;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class x extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ViewGroup.LayoutParams f17900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f17901b;
    final /* synthetic */ SwipeDismissTouchListener c;

    public x(SwipeDismissTouchListener swipeDismissTouchListener, ViewGroup.LayoutParams layoutParams, int i3) {
        this.c = swipeDismissTouchListener;
        this.f17900a = layoutParams;
        this.f17901b = i3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.c.f17729f.onDismiss(this.c.f17728e, this.c.f17733l);
        this.c.f17728e.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
        this.f17900a.height = this.f17901b;
        this.c.f17728e.setLayoutParams(this.f17900a);
    }
}
