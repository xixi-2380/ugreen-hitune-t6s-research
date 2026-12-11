package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.fragment.app.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0915g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f12988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f12989b;
    public final /* synthetic */ boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J0 f12990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0917h f12991e;

    public C0915g(ViewGroup viewGroup, View view, boolean z10, J0 j2, C0917h c0917h) {
        this.f12988a = viewGroup;
        this.f12989b = view;
        this.c = z10;
        this.f12990d = j2;
        this.f12991e = c0917h;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator anim) {
        kotlin.jvm.internal.h.g(anim, "anim");
        ViewGroup viewGroup = this.f12988a;
        View viewToAnimate = this.f12989b;
        viewGroup.endViewTransition(viewToAnimate);
        boolean z10 = this.c;
        J0 j2 = this.f12990d;
        if (z10) {
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State = j2.f12924a;
            kotlin.jvm.internal.h.f(viewToAnimate, "viewToAnimate");
            specialEffectsController$Operation$State.applyState(viewToAnimate, viewGroup);
        }
        C0917h c0917h = this.f12991e;
        c0917h.c.f13001a.c(c0917h);
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Animator from operation " + j2 + " has ended.");
        }
    }
}
