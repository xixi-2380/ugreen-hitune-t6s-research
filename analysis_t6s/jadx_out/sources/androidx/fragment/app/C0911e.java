package androidx.fragment.app;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* JADX INFO: renamed from: androidx.fragment.app.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0911e extends I0 {
    public final C0913f c;

    public C0911e(C0913f c0913f) {
        this.c = c0913f;
    }

    @Override // androidx.fragment.app.I0
    public final void b(ViewGroup container) {
        kotlin.jvm.internal.h.g(container, "container");
        C0913f c0913f = this.c;
        J0 j2 = c0913f.f13001a;
        View view = j2.c.mView;
        view.clearAnimation();
        container.endViewTransition(view);
        c0913f.f13001a.c(this);
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Animation from operation " + j2 + " has been cancelled.");
        }
    }

    @Override // androidx.fragment.app.I0
    public final void c(ViewGroup container) {
        kotlin.jvm.internal.h.g(container, "container");
        C0913f c0913f = this.c;
        J0 j2 = c0913f.f13001a;
        if (c0913f.a()) {
            j2.c(this);
            return;
        }
        Context context = container.getContext();
        View view = j2.c.mView;
        kotlin.jvm.internal.h.f(context, "context");
        N nB = c0913f.b(context);
        if (nB == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Animation animation = (Animation) nB.f12937a;
        if (animation == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (j2.f12924a != SpecialEffectsController$Operation$State.REMOVED) {
            view.startAnimation(animation);
            j2.c(this);
            return;
        }
        container.startViewTransition(view);
        O o3 = new O(animation, container, view);
        o3.setAnimationListener(new AnimationAnimationListenerC0909d(j2, container, view, this));
        view.startAnimation(o3);
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Animation from operation " + j2 + " has started.");
        }
    }
}
