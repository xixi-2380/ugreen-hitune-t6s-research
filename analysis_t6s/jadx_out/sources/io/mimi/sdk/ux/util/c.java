package io.mimi.sdk.ux.util;

import android.animation.Animator;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32610b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f32609a = i3;
        this.f32610b = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f32609a) {
            case 0:
                h.g(animator, "animator");
                break;
            default:
                h.g(animator, "animation");
                w1.f.a((LottieAnimationView) this.f32610b, true);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f32609a) {
            case 0:
                h.g(animator, "animator");
                d dVar = (d) this.f32610b;
                ActivityIndicator$State activityIndicator$State = dVar.c;
                if (activityIndicator$State != null) {
                    LottieAnimationView lottieAnimationView = dVar.f32611a;
                    if (dVar.f32613d) {
                        dVar.f32613d = false;
                        I1.f fVar = lottieAnimationView.f14580e.f14693b;
                        fVar.f2571d = -fVar.f2571d;
                        dVar.a(lottieAnimationView, activityIndicator$State);
                    }
                }
                break;
            default:
                h.g(animator, "animation");
                w1.f.a((LottieAnimationView) this.f32610b, false);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f32609a) {
            case 0:
                h.g(animator, "animator");
                break;
            default:
                h.g(animator, "animation");
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f32609a) {
            case 0:
                h.g(animator, "animator");
                break;
            default:
                h.g(animator, "animation");
                break;
        }
    }
}
