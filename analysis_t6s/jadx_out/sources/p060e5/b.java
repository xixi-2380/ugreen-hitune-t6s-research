package p060e5;

import B0.a;
import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f30205b;

    public /* synthetic */ b(f fVar, int i3, byte b10) {
        this.f30204a = i3;
        this.f30205b = fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i3 = this.f30204a;
        f fVar = this.f30205b;
        switch (i3) {
            case 0:
                fVar.f30229i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fVar.f30229i.setScaleX(fFloatValue);
                fVar.f30229i.setScaleY(fFloatValue);
                break;
            case 2:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                a aVar = f.f30218u;
                fVar.f30229i.setTranslationY(iIntValue);
                break;
            default:
                int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                a aVar2 = f.f30218u;
                fVar.f30229i.setTranslationY(iIntValue2);
                break;
        }
    }

    public b(f fVar, int i3) {
        this.f30204a = 2;
        this.f30205b = fVar;
    }
}
