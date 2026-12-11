package p234s7;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.ugreen.unisdk.h6magic.utlis.g;
import y7.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37615a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37616b;
    public final /* synthetic */ Boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f37617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SmartRefreshLayout f37618e;

    public e(SmartRefreshLayout smartRefreshLayout, int i3, Boolean bool, boolean z10) {
        this.f37618e = smartRefreshLayout;
        this.f37616b = i3;
        this.c = bool;
        this.f37617d = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iD;
        SmartRefreshLayout smartRefreshLayout = this.f37618e;
        int i3 = smartRefreshLayout.f25923f;
        a aVar = smartRefreshLayout.f25959z;
        g gVar = smartRefreshLayout.f25917b1;
        int i10 = this.f37615a;
        if (i10 == 0) {
            RefreshState refreshState = smartRefreshLayout.f25931i1;
            RefreshState refreshState2 = RefreshState.None;
            Boolean bool = this.c;
            if (refreshState == refreshState2 && smartRefreshLayout.f25933k1 == RefreshState.Refreshing) {
                smartRefreshLayout.f25933k1 = refreshState2;
            } else {
                ValueAnimator valueAnimator = smartRefreshLayout.f25903M1;
                if (valueAnimator != null && refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                    valueAnimator.setDuration(0L);
                    smartRefreshLayout.f25903M1.cancel();
                    smartRefreshLayout.f25903M1 = null;
                    if (gVar.a(0) == null) {
                        smartRefreshLayout.q(refreshState2);
                    } else {
                        smartRefreshLayout.q(RefreshState.PullDownCanceled);
                    }
                } else if (refreshState == RefreshState.Refreshing) {
                    this.f37615a = i10 + 1;
                    smartRefreshLayout.f25956v0.postDelayed(this, this.f37616b);
                    smartRefreshLayout.q(RefreshState.RefreshFinish);
                    if (bool == Boolean.FALSE) {
                        smartRefreshLayout.t(false);
                    }
                }
            }
            if (bool == Boolean.TRUE) {
                smartRefreshLayout.t(true);
                return;
            }
            return;
        }
        p245t7.a aVar2 = smartRefreshLayout.f25948r0;
        if (aVar2 != null) {
            iD = ((x7.a) aVar2).d(smartRefreshLayout, this.f37617d);
        } else {
            iD = 0;
        }
        if (iD < Integer.MAX_VALUE) {
            if (smartRefreshLayout.f25938n || smartRefreshLayout.f25918c0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (smartRefreshLayout.f25938n) {
                    float f10 = smartRefreshLayout.k;
                    smartRefreshLayout.f25929i = f10;
                    smartRefreshLayout.f25919d = 0;
                    smartRefreshLayout.f25938n = false;
                    super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout.j, (f10 + smartRefreshLayout.f25915b) - (smartRefreshLayout.f25913a * 2), 0));
                    super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout.j, smartRefreshLayout.k + smartRefreshLayout.f25915b, 0));
                }
                if (smartRefreshLayout.f25918c0) {
                    smartRefreshLayout.f25916b0 = 0;
                    super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout.j, smartRefreshLayout.k, 0));
                    smartRefreshLayout.f25918c0 = false;
                    smartRefreshLayout.f25919d = 0;
                }
            }
            int i11 = smartRefreshLayout.f25915b;
            if (i11 <= 0) {
                if (i11 < 0) {
                    smartRefreshLayout.g(0, iD, aVar, i3);
                    return;
                } else {
                    gVar.d(0, false);
                    gVar.g(RefreshState.None);
                    return;
                }
            }
            ValueAnimator valueAnimatorG = smartRefreshLayout.g(0, iD, aVar, i3);
            z7.a aVarE = smartRefreshLayout.f25905O ? smartRefreshLayout.f25952t0.e(smartRefreshLayout.f25915b) : null;
            if (valueAnimatorG == null || aVarE == null) {
                return;
            }
            valueAnimatorG.addUpdateListener(aVarE);
        }
    }
}
