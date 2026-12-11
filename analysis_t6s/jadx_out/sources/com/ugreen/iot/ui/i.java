package com.ugreen.iot.ui;

import android.animation.Animator;
import android.widget.ImageView;
import androidx.p011lifecycle.A;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SplashActivity f28787a;

    public i(SplashActivity splashActivity) {
        this.f28787a = splashActivity;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.h.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.h.g(animation, "animation");
        SplashActivity splashActivity = this.f28787a;
        D.A(A.h(splashActivity), null, null, new SplashActivity$onCreate$2$onAnimationEnd$1(splashActivity, null), 3);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.h.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.h.g(animation, "animation");
        Eb.b bVar = this.f28787a.f28453i;
        if (bVar == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ImageView lottiePre = (ImageView) bVar.c;
        kotlin.jvm.internal.h.f(lottiePre, "lottiePre");
        lottiePre.setVisibility(8);
    }
}
