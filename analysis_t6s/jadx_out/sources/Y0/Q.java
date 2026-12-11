package Y0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends AnimatorListenerAdapter implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f5969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f5970b;
    public final View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5971d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0282h f5972e;

    public Q(C0282h c0282h, ViewGroup viewGroup, View view, View view2) {
        this.f5972e = c0282h;
        this.f5969a = viewGroup;
        this.f5970b = view;
        this.c = view2;
    }

    @Override // Y0.u
    public final void a(x xVar) {
        xVar.B(this);
    }

    @Override // Y0.u
    public final void e(x xVar) {
        if (this.f5971d) {
            g();
        }
    }

    public final void g() {
        this.c.setTag(R.id.save_overlay_view, null);
        this.f5969a.getOverlay().remove(this.f5970b);
        this.f5971d = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.f5969a.getOverlay().remove(this.f5970b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.f5970b;
        if (view.getParent() == null) {
            this.f5969a.getOverlay().add(view);
        } else {
            this.f5972e.cancel();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z10) {
        if (z10) {
            View view = this.c;
            View view2 = this.f5970b;
            view.setTag(R.id.save_overlay_view, view2);
            this.f5969a.getOverlay().add(view2);
            this.f5971d = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z10) {
        if (z10) {
            return;
        }
        g();
    }

    @Override // Y0.u
    public final void b() {
    }

    @Override // Y0.u
    public final void d() {
    }

    @Override // Y0.u
    public final void c(x xVar) {
    }
}
