package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f13689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f13690b;

    public c(e eVar, d dVar) {
        this.f13690b = eVar;
        this.f13689a = dVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        e eVar = this.f13690b;
        d dVar = this.f13689a;
        eVar.a(1.0f, dVar, true);
        dVar.k = dVar.f13694e;
        dVar.f13699l = dVar.f13695f;
        dVar.f13700m = dVar.f13696g;
        dVar.a((dVar.j + 1) % dVar.f13698i.length);
        if (!eVar.f13716f) {
            eVar.f13715e += 1.0f;
            return;
        }
        eVar.f13716f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (dVar.f13701n) {
            dVar.f13701n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f13690b.f13715e = CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }
}
