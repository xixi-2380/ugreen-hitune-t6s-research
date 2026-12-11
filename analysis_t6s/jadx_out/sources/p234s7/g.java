package p234s7;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.MotionEvent;
import androidx.recyclerview.widget.C1013x;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.ugreen.unisdk.h6magic.utlis.g;
import z7.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37621a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37622b;
    public final /* synthetic */ boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f37623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SmartRefreshLayout f37624e;

    public g(SmartRefreshLayout smartRefreshLayout, int i3, boolean z10, boolean z11) {
        this.f37624e = smartRefreshLayout;
        this.f37622b = i3;
        this.c = z10;
        this.f37623d = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SmartRefreshLayout smartRefreshLayout = this.f37624e;
        Handler handler = smartRefreshLayout.f25956v0;
        int i3 = this.f37621a;
        final boolean z10 = this.c;
        if (i3 != 0) {
            int iD = smartRefreshLayout.f25950s0.d(smartRefreshLayout, this.f37623d);
            if (iD < Integer.MAX_VALUE) {
                boolean z11 = z10 && smartRefreshLayout.f25892H && smartRefreshLayout.f25915b < 0 && smartRefreshLayout.f25952t0.a();
                int i10 = smartRefreshLayout.f25915b;
                final int iMax = i10 - (z11 ? Math.max(i10, -smartRefreshLayout.f25930i0) : 0);
                if (smartRefreshLayout.f25938n || smartRefreshLayout.f25918c0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (smartRefreshLayout.f25938n) {
                        float f10 = smartRefreshLayout.k;
                        smartRefreshLayout.f25929i = f10;
                        smartRefreshLayout.f25919d = smartRefreshLayout.f25915b - iMax;
                        smartRefreshLayout.f25938n = false;
                        float f11 = smartRefreshLayout.f25890G ? iMax : 0;
                        super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout.j, f10 + f11 + (smartRefreshLayout.f25913a * 2), 0));
                        super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout.j, smartRefreshLayout.k + f11, 0));
                    }
                    if (smartRefreshLayout.f25918c0) {
                        smartRefreshLayout.f25916b0 = 0;
                        super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout.j, smartRefreshLayout.k, 0));
                        smartRefreshLayout.f25918c0 = false;
                        smartRefreshLayout.f25919d = 0;
                    }
                }
                handler.postDelayed(new Runnable() { // from class: s7.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        a aVarE;
                        ValueAnimator valueAnimatorA;
                        g gVar = this.f37619a;
                        SmartRefreshLayout smartRefreshLayout2 = gVar.f37624e;
                        boolean z12 = smartRefreshLayout2.f25904N;
                        g gVar2 = smartRefreshLayout2.f25917b1;
                        if (!z12 || iMax >= 0) {
                            aVarE = null;
                        } else {
                            aVarE = smartRefreshLayout2.f25952t0.e(smartRefreshLayout2.f25915b);
                            if (aVarE != null) {
                                aVarE.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                            }
                        }
                        boolean z13 = z10;
                        C1013x c1013x = new C1013x(gVar, z13);
                        int i11 = smartRefreshLayout2.f25915b;
                        if (i11 > 0) {
                            valueAnimatorA = gVar2.a(0);
                        } else {
                            if (aVarE != null || i11 == 0) {
                                ValueAnimator valueAnimator = smartRefreshLayout2.f25903M1;
                                if (valueAnimator != null) {
                                    valueAnimator.setDuration(0L);
                                    smartRefreshLayout2.f25903M1.cancel();
                                    smartRefreshLayout2.f25903M1 = null;
                                }
                                gVar2.d(0, false);
                                gVar2.g(RefreshState.None);
                            } else if (z13 && smartRefreshLayout2.f25892H) {
                                int i12 = -smartRefreshLayout2.f25930i0;
                                if (i11 >= i12) {
                                    smartRefreshLayout2.q(RefreshState.None);
                                } else {
                                    valueAnimatorA = gVar2.a(i12);
                                }
                            } else {
                                valueAnimatorA = gVar2.a(0);
                            }
                            valueAnimatorA = null;
                        }
                        if (valueAnimatorA != null) {
                            valueAnimatorA.addListener(c1013x);
                        } else {
                            c1013x.onAnimationEnd(null);
                        }
                    }
                }, smartRefreshLayout.f25915b < 0 ? iD : 0L);
                return;
            }
            return;
        }
        RefreshState refreshState = smartRefreshLayout.f25931i1;
        RefreshState refreshState2 = RefreshState.None;
        if (refreshState == refreshState2 && smartRefreshLayout.f25933k1 == RefreshState.Loading) {
            smartRefreshLayout.f25933k1 = refreshState2;
        } else {
            ValueAnimator valueAnimator = smartRefreshLayout.f25903M1;
            if (valueAnimator != null && ((refreshState.isDragging || refreshState == RefreshState.LoadReleased) && refreshState.isFooter)) {
                valueAnimator.setDuration(0L);
                smartRefreshLayout.f25903M1.cancel();
                smartRefreshLayout.f25903M1 = null;
                if (smartRefreshLayout.f25917b1.a(0) == null) {
                    smartRefreshLayout.q(refreshState2);
                } else {
                    smartRefreshLayout.q(RefreshState.PullUpCanceled);
                }
            } else if (refreshState == RefreshState.Loading && smartRefreshLayout.f25950s0 != null && smartRefreshLayout.f25952t0 != null) {
                this.f37621a = i3 + 1;
                handler.postDelayed(this, this.f37622b);
                smartRefreshLayout.q(RefreshState.LoadFinish);
                return;
            }
        }
        if (z10) {
            smartRefreshLayout.t(true);
        }
    }
}
