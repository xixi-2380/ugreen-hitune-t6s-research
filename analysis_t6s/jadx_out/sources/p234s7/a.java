package p234s7;

import android.animation.ValueAnimator;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SmartRefreshLayout f37608b;

    public /* synthetic */ a(SmartRefreshLayout smartRefreshLayout, int i3) {
        this.f37607a = i3;
        this.f37608b = smartRefreshLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f37607a) {
            case 0:
                this.f37608b.f25917b1.d(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
                break;
            default:
                SmartRefreshLayout smartRefreshLayout = this.f37608b;
                if (smartRefreshLayout.f25903M1 != null) {
                    smartRefreshLayout.f25917b1.d(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                }
                break;
        }
    }
}
