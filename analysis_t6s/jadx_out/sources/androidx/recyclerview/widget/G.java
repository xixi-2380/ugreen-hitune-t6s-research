package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f13290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f13291b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f13292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final M0 f13293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ValueAnimator f13295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f13297i;
    public float j;
    public boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13298l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f13299m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f13300n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ M0 f13301o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ K f13302p;

    public G(K k, M0 m2, int i3, float f10, float f11, float f12, float f13, int i10, M0 m3) {
        this.f13302p = k;
        this.f13300n = i10;
        this.f13301o = m3;
        this.f13294f = i3;
        this.f13293e = m2;
        this.f13290a = f10;
        this.f13291b = f11;
        this.c = f12;
        this.f13292d = f13;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        this.f13295g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new C1015y(this, 1));
        valueAnimatorOfFloat.setTarget(m2.itemView);
        valueAnimatorOfFloat.addListener(this);
        this.f13299m = CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final void a(Animator animator) {
        if (!this.f13298l) {
            this.f13293e.setIsRecyclable(true);
        }
        this.f13298l = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f13299m = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (this.k) {
            return;
        }
        int i3 = this.f13300n;
        M0 m2 = this.f13301o;
        K k = this.f13302p;
        if (i3 <= 0) {
            k.f13337m.clearView(k.f13342r, m2);
        } else {
            k.f13328a.add(m2.itemView);
            this.f13296h = true;
            if (i3 > 0) {
                k.f13342r.post(new Ba.l(k, this, i3, 4, false));
            }
        }
        View view = k.w;
        View view2 = m2.itemView;
        if (view == view2) {
            k.j(view2);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
