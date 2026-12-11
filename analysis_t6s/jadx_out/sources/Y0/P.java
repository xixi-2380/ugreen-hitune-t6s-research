package Y0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P extends AnimatorListenerAdapter implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f5964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5965b;
    public final ViewGroup c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5968f = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5966d = true;

    public P(int i3, View view) {
        this.f5964a = view;
        this.f5965b = i3;
        this.c = (ViewGroup) view.getParent();
        g(true);
    }

    @Override // Y0.u
    public final void a(x xVar) {
        xVar.B(this);
    }

    @Override // Y0.u
    public final void b() {
        g(false);
        if (this.f5968f) {
            return;
        }
        I.b(this.f5964a, this.f5965b);
    }

    @Override // Y0.u
    public final void d() {
        g(true);
        if (this.f5968f) {
            return;
        }
        I.b(this.f5964a, 0);
    }

    public final void g(boolean z10) {
        ViewGroup viewGroup;
        if (!this.f5966d || this.f5967e == z10 || (viewGroup = this.c) == null) {
            return;
        }
        this.f5967e = z10;
        p078fc.b.Z(viewGroup, z10);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f5968f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f5968f) {
            I.b(this.f5964a, this.f5965b);
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        g(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z10) {
        if (z10) {
            I.b(this.f5964a, 0);
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z10) {
        if (z10) {
            return;
        }
        if (!this.f5968f) {
            I.b(this.f5964a, this.f5965b);
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        g(false);
    }

    @Override // Y0.u
    public final void c(x xVar) {
    }

    @Override // Y0.u
    public final void e(x xVar) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
