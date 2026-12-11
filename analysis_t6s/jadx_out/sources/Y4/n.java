package Y4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f6225b;

    public /* synthetic */ n(o oVar, int i3) {
        this.f6224a = i3;
        this.f6225b = oVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f6224a) {
            case 1:
                super.onAnimationEnd(animator);
                o oVar = this.f6225b;
                oVar.c();
                c cVar = oVar.j;
                if (cVar != null) {
                    cVar.a((k) oVar.f4633a);
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f6224a) {
            case 0:
                super.onAnimationRepeat(animator);
                o oVar = this.f6225b;
                oVar.f6231g = (oVar.f6231g + 1) % oVar.f6230f.c.length;
                oVar.f6232h = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
