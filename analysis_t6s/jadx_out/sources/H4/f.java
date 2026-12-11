package H4;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2427b;

    public /* synthetic */ f(Object obj, int i3) {
        this.f2426a = i3;
        this.f2427b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f2426a) {
            case 0:
                ((CollapsingToolbarLayout) this.f2427b).setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p031c5.g gVar = ((BottomSheetBehavior) this.f2427b).f21097i;
                if (gVar != null) {
                    p031c5.f fVar = gVar.f14079a;
                    if (fVar.f14073i != fFloatValue) {
                        fVar.f14073i = fFloatValue;
                        gVar.f14082e = true;
                        gVar.invalidateSelf();
                    }
                }
                break;
            case 2:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) this.f2427b;
                textView.setScaleX(fFloatValue2);
                textView.setScaleY(fFloatValue2);
                break;
            case 3:
                ((TabLayout) this.f2427b).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            case 4:
                ((TextInputLayout) this.f2427b).f21463v0.p(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ((p277x3.d) this.f2427b).invalidateSelf();
                break;
        }
    }
}
