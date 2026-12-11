package Y0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: Y0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0281g extends AnimatorListenerAdapter implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f5993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5994b = false;

    public C0281g(View view) {
        this.f5993a = view;
    }

    @Override // Y0.u
    public final void b() {
        View view = this.f5993a;
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? I.f5958a.D(view) : CropImageView.DEFAULT_ASPECT_RATIO));
    }

    @Override // Y0.u
    public final void d() {
        this.f5993a.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        I.f5958a.T(this.f5993a, 1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f5993a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f5994b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z10) {
        boolean z11 = this.f5994b;
        View view = this.f5993a;
        if (z11) {
            view.setLayerType(0, null);
        }
        if (z10) {
            return;
        }
        N n6 = I.f5958a;
        n6.T(view, 1.0f);
        n6.getClass();
    }

    @Override // Y0.u
    public final void a(x xVar) {
    }

    @Override // Y0.u
    public final void c(x xVar) {
    }

    @Override // Y0.u
    public final void e(x xVar) {
    }

    @Override // Y0.u
    public final void f(x xVar) {
    }
}
