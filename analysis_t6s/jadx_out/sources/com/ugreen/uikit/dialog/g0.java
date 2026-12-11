package com.ugreen.uikit.dialog;

import C4.C0171f;
import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0171f f29743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f29744b;

    public g0(C0171f c0171f, View view) {
        this.f29743a = c0171f;
        this.f29744b = view;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        C0171f c0171f = this.f29743a;
        C1703b c1703b = (C1703b) c0171f.c;
        if (c1703b == null) {
            return;
        }
        c0171f.c = null;
        c0171f.f600b = false;
        View view = this.f29744b;
        view.setVisibility(4);
        view.clearAnimation();
        c1703b.invoke();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
