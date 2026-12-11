package com.baidu.mapapi.map;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class ak extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f17847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ WearMapView f17848b;

    public ak(WearMapView wearMapView, View view) {
        this.f17848b = wearMapView;
        this.f17847a = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f17847a.setVisibility(4);
        super.onAnimationEnd(animator);
    }
}
