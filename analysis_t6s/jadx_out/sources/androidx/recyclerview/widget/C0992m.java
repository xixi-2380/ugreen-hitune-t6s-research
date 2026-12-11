package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.recyclerview.widget.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0992m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0994n f13490b;
    public final /* synthetic */ ViewPropertyAnimator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f13491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0998p f13492e;

    public /* synthetic */ C0992m(C0998p c0998p, C0994n c0994n, ViewPropertyAnimator viewPropertyAnimator, View view, int i3) {
        this.f13489a = i3;
        this.f13492e = c0998p;
        this.f13490b = c0994n;
        this.c = viewPropertyAnimator;
        this.f13491d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f13489a) {
            case 0:
                this.c.setListener(null);
                View view = this.f13491d;
                view.setAlpha(1.0f);
                view.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
                view.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
                C0994n c0994n = this.f13490b;
                M0 m2 = c0994n.f13495a;
                C0998p c0998p = this.f13492e;
                c0998p.c(m2);
                c0998p.f13519r.remove(c0994n.f13495a);
                c0998p.i();
                break;
            default:
                this.c.setListener(null);
                View view2 = this.f13491d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
                view2.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
                C0994n c0994n2 = this.f13490b;
                M0 m3 = c0994n2.f13496b;
                C0998p c0998p2 = this.f13492e;
                c0998p2.c(m3);
                c0998p2.f13519r.remove(c0994n2.f13496b);
                c0998p2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f13489a) {
            case 0:
                M0 m2 = this.f13490b.f13495a;
                this.f13492e.getClass();
                break;
            default:
                M0 m3 = this.f13490b.f13496b;
                this.f13492e.getClass();
                break;
        }
    }
}
