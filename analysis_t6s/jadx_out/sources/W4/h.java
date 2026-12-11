package W4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f5564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5565b;
    public final /* synthetic */ i c;

    public h(i iVar, boolean z10, int i3) {
        this.c = iVar;
        this.f5564a = z10;
        this.f5565b = i3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        i iVar = this.c;
        iVar.f5553b.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
        iVar.a(CropImageView.DEFAULT_ASPECT_RATIO, this.f5565b, this.f5564a);
    }
}
