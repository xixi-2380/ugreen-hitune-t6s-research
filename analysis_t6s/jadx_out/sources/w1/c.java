package w1;

import androidx.core.view.AbstractC0872f0;
import com.airbnb.lottie.LottieAnimationView;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LottieAnimationView f38049b;

    public /* synthetic */ c(LottieAnimationView lottieAnimationView, int i3) {
        this.f38048a = i3;
        this.f38049b = lottieAnimationView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f38048a;
        LottieAnimationView lottieAnimationView = this.f38049b;
        switch (i3) {
            case 0:
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                if (lottieAnimationView.isAttachedToWindow()) {
                    lottieAnimationView.c();
                    lottieAnimationView.setProgress(CropImageView.DEFAULT_ASPECT_RATIO);
                }
                break;
            case 1:
                WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                if (lottieAnimationView.isAttachedToWindow()) {
                    lottieAnimationView.h();
                }
                break;
            default:
                WeakHashMap weakHashMap3 = AbstractC0872f0.f12745a;
                if (lottieAnimationView.isAttachedToWindow()) {
                    lottieAnimationView.f14584i = false;
                    lottieAnimationView.f14580e.l();
                }
                break;
        }
    }
}
