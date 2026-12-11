package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1015y implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13551b;

    public /* synthetic */ C1015y(Object obj, int i3) {
        this.f13550a = i3;
        this.f13551b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f13550a) {
            case 0:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                C1017z c1017z = (C1017z) this.f13551b;
                c1017z.c.setAlpha(iFloatValue);
                c1017z.f13561d.setAlpha(iFloatValue);
                c1017z.f13574s.invalidate();
                break;
            default:
                ((G) this.f13551b).f13299m = valueAnimator.getAnimatedFraction();
                break;
        }
    }
}
