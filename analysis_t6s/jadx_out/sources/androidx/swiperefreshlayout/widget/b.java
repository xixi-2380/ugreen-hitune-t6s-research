package androidx.swiperefreshlayout.widget;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f13687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f13688b;

    public b(e eVar, d dVar) {
        this.f13688b = eVar;
        this.f13687a = dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        d dVar = this.f13687a;
        e.d(fFloatValue, dVar);
        e eVar = this.f13688b;
        eVar.a(fFloatValue, dVar, false);
        eVar.invalidateSelf();
    }
}
