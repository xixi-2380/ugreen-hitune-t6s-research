package Y0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.core.view.InterfaceC0884l0;
import androidx.core.view.r0;
import androidx.core.view.w0;

/* JADX INFO: renamed from: Y0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0290p extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6007b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C0290p(Object obj, int i3, View view) {
        this.f6006a = i3;
        this.f6007b = obj;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f6006a) {
            case 1:
                ((InterfaceC0884l0) this.f6007b).onAnimationCancel();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f6006a) {
            case 0:
                ((androidx.collection.f) this.f6007b).remove(animator);
                ((x) this.c).f6040n.remove(animator);
                break;
            case 1:
                ((InterfaceC0884l0) this.f6007b).onAnimationEnd();
                break;
            default:
                w0 w0Var = (w0) this.f6007b;
                w0Var.f12802a.d(1.0f);
                r0.e((View) this.c, w0Var);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f6006a) {
            case 0:
                ((x) this.c).f6040n.add(animator);
                break;
            case 1:
                ((InterfaceC0884l0) this.f6007b).onAnimationStart();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public C0290p(x xVar, androidx.collection.f fVar) {
        this.f6006a = 0;
        this.c = xVar;
        this.f6007b = fVar;
    }
}
