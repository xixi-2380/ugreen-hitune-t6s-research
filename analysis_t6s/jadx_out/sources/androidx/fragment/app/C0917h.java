package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.C0299b;

/* JADX INFO: renamed from: androidx.fragment.app.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0917h extends I0 {
    public final C0913f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AnimatorSet f12994d;

    public C0917h(C0913f c0913f) {
        this.c = c0913f;
    }

    @Override // androidx.fragment.app.I0
    public final void b(ViewGroup container) {
        kotlin.jvm.internal.h.g(container, "container");
        AnimatorSet animatorSet = this.f12994d;
        C0913f c0913f = this.c;
        if (animatorSet == null) {
            c0913f.f13001a.c(this);
            return;
        }
        J0 j2 = c0913f.f13001a;
        if (!j2.f12929g) {
            animatorSet.end();
        } else if (Build.VERSION.SDK_INT >= 26) {
            C0921j.f12999a.a(animatorSet);
        }
        if (AbstractC0924k0.N(2)) {
            StringBuilder sb2 = new StringBuilder("Animator from operation ");
            sb2.append(j2);
            sb2.append(" has been canceled");
            sb2.append(j2.f12929g ? " with seeking." : ".");
            sb2.append(' ');
            Log.v("FragmentManager", sb2.toString());
        }
    }

    @Override // androidx.fragment.app.I0
    public final void c(ViewGroup container) {
        kotlin.jvm.internal.h.g(container, "container");
        J0 j2 = this.c.f13001a;
        AnimatorSet animatorSet = this.f12994d;
        if (animatorSet == null) {
            j2.c(this);
            return;
        }
        animatorSet.start();
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Animator from operation " + j2 + " has started.");
        }
    }

    @Override // androidx.fragment.app.I0
    public final void d(C0299b c0299b, ViewGroup container) {
        kotlin.jvm.internal.h.g(container, "container");
        J0 j2 = this.c.f13001a;
        AnimatorSet animatorSet = this.f12994d;
        if (animatorSet == null) {
            j2.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !j2.c.mTransitioning) {
            return;
        }
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + j2);
        }
        long jA = C0919i.f12995a.a(animatorSet);
        long j = (long) (c0299b.c * jA);
        if (j == 0) {
            j = 1;
        }
        if (j == jA) {
            j = jA - 1;
        }
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Setting currentPlayTime to " + j + " for Animator " + animatorSet + " on operation " + j2);
        }
        C0921j.f12999a.b(animatorSet, j);
    }

    @Override // androidx.fragment.app.I0
    public final void e(ViewGroup container) {
        C0917h c0917h;
        kotlin.jvm.internal.h.g(container, "container");
        C0913f c0913f = this.c;
        if (c0913f.a()) {
            return;
        }
        Context context = container.getContext();
        kotlin.jvm.internal.h.f(context, "context");
        N nB = c0913f.b(context);
        this.f12994d = nB != null ? (AnimatorSet) nB.f12938b : null;
        J0 j2 = c0913f.f13001a;
        H h10 = j2.c;
        boolean z10 = j2.f12924a == SpecialEffectsController$Operation$State.GONE;
        View view = h10.mView;
        container.startViewTransition(view);
        AnimatorSet animatorSet = this.f12994d;
        if (animatorSet != null) {
            c0917h = this;
            animatorSet.addListener(new C0915g(container, view, z10, j2, c0917h));
        } else {
            c0917h = this;
        }
        AnimatorSet animatorSet2 = c0917h.f12994d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
