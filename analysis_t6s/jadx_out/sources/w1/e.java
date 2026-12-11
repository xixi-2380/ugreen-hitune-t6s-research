package w1;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f38053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LottieAnimationView f38054b;

    public e(LottieAnimationView lottieAnimationView, boolean z10) {
        this.f38053a = z10;
        this.f38054b = lottieAnimationView;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v3) {
        kotlin.jvm.internal.h.g(v3, "v");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) v3;
        boolean z10 = this.f38053a;
        LottieAnimationView lottieAnimationView2 = this.f38054b;
        if (z10) {
            lottieAnimationView2.g();
        } else {
            lottieAnimationView2.h();
        }
        lottieAnimationView.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v3) {
        kotlin.jvm.internal.h.g(v3, "v");
        ((LottieAnimationView) v3).removeOnAttachStateChangeListener(this);
    }
}
