package p234s7;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import p245t7.a;
import w7.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f37612b;
    public final /* synthetic */ SmartRefreshLayout c;

    public /* synthetic */ c(SmartRefreshLayout smartRefreshLayout, boolean z10, int i3) {
        this.f37611a = i3;
        this.c = smartRefreshLayout;
        this.f37612b = z10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f37611a) {
            case 0:
                if (animator == null || animator.getDuration() != 0) {
                    this.c.setStateDirectLoading(this.f37612b);
                }
                break;
            default:
                if (animator == null || animator.getDuration() != 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout = this.c;
                    smartRefreshLayout.f25944p1 = jCurrentTimeMillis;
                    smartRefreshLayout.q(RefreshState.Refreshing);
                    d dVar = smartRefreshLayout.f25912W;
                    if (dVar == null) {
                        smartRefreshLayout.l(3000, true, Boolean.FALSE);
                    } else if (this.f37612b) {
                        dVar.a(smartRefreshLayout);
                    }
                    a aVar = smartRefreshLayout.f25948r0;
                    if (aVar != null) {
                        float f10 = smartRefreshLayout.f25937m0;
                        if (f10 < 10.0f) {
                            f10 *= smartRefreshLayout.f25926g0;
                        }
                        ((x7.a) aVar).a(smartRefreshLayout, smartRefreshLayout.f25926g0, (int) f10);
                    }
                }
                break;
        }
    }
}
