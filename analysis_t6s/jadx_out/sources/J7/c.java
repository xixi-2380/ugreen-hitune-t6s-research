package J7;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import com.airbnb.lottie.AbstractC1027c;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.C1031g;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.ugreen.commonui.view.SkeletonView;
import io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment;
import kotlin.reflect.y;
import p085g5.j;
import p085g5.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2939b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f2938a = i3;
        this.f2939b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        int i3 = this.f2938a;
        Object obj = this.f2939b;
        switch (i3) {
            case 0:
                kotlin.jvm.internal.h.g(it, "it");
                View view = ((d) obj).f2941b;
                Object animatedValue = it.getAnimatedValue();
                kotlin.jvm.internal.h.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                view.setAlpha(((Float) animatedValue).floatValue());
                return;
            case 1:
                w wVar = (w) obj;
                AsyncUpdates asyncUpdates = wVar.f14686O;
                if (asyncUpdates == null) {
                    asyncUpdates = AbstractC1027c.f14587a;
                }
                if (asyncUpdates == AsyncUpdates.ENABLED) {
                    wVar.invalidateSelf();
                    return;
                }
                F1.d dVar = wVar.f14706r;
                if (dVar != null) {
                    dVar.q(wVar.f14693b.e());
                    return;
                }
                return;
            case 2:
                StatusBarModule.AnonymousClass1.runGuarded$lambda$0((Activity) obj, it);
                return;
            case 3:
                k kVar = (k) obj;
                kVar.getClass();
                kVar.f30542d.setAlpha(((Float) it.getAnimatedValue()).floatValue());
                return;
            case 4:
                TestFlowInitializationFragment testFlowInitializationFragment = (TestFlowInitializationFragment) obj;
                y[] yVarArr = TestFlowInitializationFragment.f32078h;
                kotlin.jvm.internal.h.g(it, "animator");
                if (it.getAnimatedFraction() > 0.5f) {
                    io.mimi.sdk.ux.util.d dVar2 = testFlowInitializationFragment.f32081e;
                    if (dVar2 == null) {
                        kotlin.jvm.internal.h.n("indicatorView");
                        throw null;
                    }
                    LottieAnimationView lottieAnimationView = dVar2.f32611a;
                    lottieAnimationView.f14580e.a(testFlowInitializationFragment.f32082f, z.f14726I, new C1031g(new j(testFlowInitializationFragment, 3), 0));
                    if (testFlowInitializationFragment.k().f1395d.getVisibility() == 8) {
                        Eb.j jVarK = testFlowInitializationFragment.k();
                        if (jVarK.f1395d.getVisibility() == 8) {
                            jVarK.f1395d.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                SkeletonView skeletonView = (SkeletonView) obj;
                int i10 = SkeletonView.f27777o;
                kotlin.jvm.internal.h.g(it, "animation");
                Object animatedValue2 = it.getAnimatedValue();
                kotlin.jvm.internal.h.e(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                skeletonView.f27788n = ((Float) animatedValue2).floatValue();
                skeletonView.invalidate();
                return;
        }
    }
}
