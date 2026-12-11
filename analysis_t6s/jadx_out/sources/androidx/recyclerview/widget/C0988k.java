package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0988k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13480a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M0 f13481b;
    public final /* synthetic */ View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f13482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0998p f13483e;

    public C0988k(C0998p c0998p, M0 m2, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f13483e = c0998p;
        this.f13481b = m2;
        this.f13482d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f13480a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f13480a) {
            case 0:
                this.f13482d.setListener(null);
                this.c.setAlpha(1.0f);
                C0998p c0998p = this.f13483e;
                M0 m2 = this.f13481b;
                c0998p.c(m2);
                c0998p.f13518q.remove(m2);
                c0998p.i();
                break;
            default:
                this.f13482d.setListener(null);
                C0998p c0998p2 = this.f13483e;
                M0 m3 = this.f13481b;
                c0998p2.c(m3);
                c0998p2.f13516o.remove(m3);
                c0998p2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f13480a) {
            case 0:
                this.f13483e.getClass();
                break;
            default:
                this.f13483e.getClass();
                break;
        }
    }

    public C0988k(C0998p c0998p, M0 m2, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f13483e = c0998p;
        this.f13481b = m2;
        this.c = view;
        this.f13482d = viewPropertyAnimator;
    }
}
