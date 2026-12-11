package p234s7;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.ugreen.unisdk.h6magic.utlis.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SmartRefreshLayout f37614b;

    public /* synthetic */ d(SmartRefreshLayout smartRefreshLayout, int i3) {
        this.f37613a = i3;
        this.f37614b = smartRefreshLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        RefreshState refreshState;
        RefreshState refreshState2;
        switch (this.f37613a) {
            case 0:
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = this.f37614b;
                    smartRefreshLayout.f25903M1 = null;
                    if (smartRefreshLayout.f25915b != 0 || (refreshState = smartRefreshLayout.f25931i1) == (refreshState2 = RefreshState.None) || refreshState.isOpening || refreshState.isDragging) {
                        RefreshState refreshState3 = smartRefreshLayout.f25931i1;
                        if (refreshState3 != smartRefreshLayout.f25933k1) {
                            smartRefreshLayout.setViceState(refreshState3);
                        }
                    } else {
                        smartRefreshLayout.q(refreshState2);
                    }
                }
                break;
            default:
                g gVar = this.f37614b.f25917b1;
                SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) gVar.f29948b;
                if (animator == null || animator.getDuration() != 0) {
                    smartRefreshLayout2.f25903M1 = null;
                    RefreshState refreshState4 = smartRefreshLayout2.f25931i1;
                    RefreshState refreshState5 = RefreshState.ReleaseToRefresh;
                    if (refreshState4 != refreshState5) {
                        gVar.g(refreshState5);
                    }
                    smartRefreshLayout2.setStateRefreshing(true);
                }
                break;
        }
    }
}
