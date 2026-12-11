package p085g5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f30490b;

    public /* synthetic */ b(c cVar, int i3) {
        this.f30489a = i3;
        this.f30490b = cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f30489a) {
            case 1:
                this.f30490b.f30541b.h(false);
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f30489a) {
            case 0:
                this.f30490b.f30541b.h(true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
