package androidx.swiperefreshlayout.widget;

import android.view.animation.Animation;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.views.swiperefresh.ReactSwipeRefreshLayout;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f13718b;

    public /* synthetic */ f(SwipeRefreshLayout swipeRefreshLayout, int i3) {
        this.f13717a = i3;
        this.f13718b = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        j jVar;
        switch (this.f13717a) {
            case 0:
                SwipeRefreshLayout swipeRefreshLayout = this.f13718b;
                if (!swipeRefreshLayout.mRefreshing) {
                    swipeRefreshLayout.reset();
                } else {
                    swipeRefreshLayout.mProgress.setAlpha(255);
                    swipeRefreshLayout.mProgress.start();
                    if (swipeRefreshLayout.mNotify && (jVar = swipeRefreshLayout.mListener) != null) {
                        F8.d dVar = (F8.d) jVar;
                        SwipeRefreshLayoutManager.addEventEmitters$lambda$0((ThemedReactContext) dVar.f1727b, (ReactSwipeRefreshLayout) dVar.c);
                    }
                    swipeRefreshLayout.mCurrentTargetOffsetTop = swipeRefreshLayout.mCircleView.getTop();
                }
                break;
            default:
                SwipeRefreshLayout swipeRefreshLayout2 = this.f13718b;
                if (!swipeRefreshLayout2.mScale) {
                    swipeRefreshLayout2.startScaleDownAnimation(null);
                }
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i3 = this.f13717a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i3 = this.f13717a;
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }
}
