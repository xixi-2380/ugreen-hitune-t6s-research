package p060e5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f30203b;

    public /* synthetic */ a(f fVar, int i3) {
        this.f30202a = i3;
        this.f30203b = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f30202a) {
            case 0:
                this.f30203b.c();
                break;
            case 1:
                this.f30203b.d();
                break;
            case 2:
                this.f30203b.c();
                break;
            default:
                this.f30203b.d();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f30202a) {
            case 1:
                f fVar = this.f30203b;
                g gVar = fVar.j;
                int i3 = fVar.c;
                int i10 = fVar.f30222a;
                int i11 = i3 - i10;
                SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) gVar;
                snackbarContentLayout.f21357a.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                long j = i10;
                ViewPropertyAnimator duration = snackbarContentLayout.f21357a.animate().alpha(1.0f).setDuration(j);
                TimeInterpolator timeInterpolator = snackbarContentLayout.c;
                long j2 = i11;
                duration.setInterpolator(timeInterpolator).setStartDelay(j2).start();
                if (snackbarContentLayout.f21358b.getVisibility() == 0) {
                    snackbarContentLayout.f21358b.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                    snackbarContentLayout.f21358b.animate().alpha(1.0f).setDuration(j).setInterpolator(timeInterpolator).setStartDelay(j2).start();
                }
                break;
            case 2:
                f fVar2 = this.f30203b;
                g gVar2 = fVar2.j;
                int i12 = fVar2.f30223b;
                SnackbarContentLayout snackbarContentLayout2 = (SnackbarContentLayout) gVar2;
                snackbarContentLayout2.f21357a.setAlpha(1.0f);
                long j3 = i12;
                ViewPropertyAnimator duration2 = snackbarContentLayout2.f21357a.animate().alpha(CropImageView.DEFAULT_ASPECT_RATIO).setDuration(j3);
                TimeInterpolator timeInterpolator2 = snackbarContentLayout2.c;
                long j9 = 0;
                duration2.setInterpolator(timeInterpolator2).setStartDelay(j9).start();
                if (snackbarContentLayout2.f21358b.getVisibility() == 0) {
                    snackbarContentLayout2.f21358b.setAlpha(1.0f);
                    snackbarContentLayout2.f21358b.animate().alpha(CropImageView.DEFAULT_ASPECT_RATIO).setDuration(j3).setInterpolator(timeInterpolator2).setStartDelay(j9).start();
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ a(f fVar, int i3, int i10) {
        this.f30202a = i10;
        this.f30203b = fVar;
    }
}
