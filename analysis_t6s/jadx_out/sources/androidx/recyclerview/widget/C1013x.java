package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.recyclerview.widget.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1013x extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13549b;
    public final /* synthetic */ Object c;

    public C1013x(C1017z c1017z) {
        this.f13548a = 0;
        this.c = c1017z;
        this.f13549b = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f13548a) {
            case 0:
                this.f13549b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f13548a) {
            case 0:
                C1017z c1017z = (C1017z) this.c;
                if (this.f13549b) {
                    this.f13549b = false;
                } else if (((Float) c1017z.f13579z.getAnimatedValue()).floatValue() != CropImageView.DEFAULT_ASPECT_RATIO) {
                    c1017z.f13557A = 2;
                    c1017z.f13574s.invalidate();
                } else {
                    c1017z.f13557A = 0;
                    c1017z.d(0);
                }
                break;
            default:
                SmartRefreshLayout smartRefreshLayout = ((p234s7.g) this.c).f37624e;
                if (animator == null || animator.getDuration() != 0) {
                    smartRefreshLayout.f25886C1 = false;
                    if (this.f13549b) {
                        smartRefreshLayout.t(true);
                    }
                    if (smartRefreshLayout.f25931i1 == RefreshState.LoadFinish) {
                        smartRefreshLayout.q(RefreshState.None);
                    }
                }
                break;
        }
    }

    public C1013x(p234s7.g gVar, boolean z10) {
        this.f13548a = 1;
        this.c = gVar;
        this.f13549b = z10;
    }
}
