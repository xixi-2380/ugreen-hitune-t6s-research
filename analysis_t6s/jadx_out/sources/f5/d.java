package f5;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f30319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f30320b;
    public final /* synthetic */ e c;

    public d(e eVar, View view, View view2) {
        this.c = eVar;
        this.f30319a = view;
        this.f30320b = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.c.c(this.f30319a, this.f30320b, valueAnimator.getAnimatedFraction());
    }
}
