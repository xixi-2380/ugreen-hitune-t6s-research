package androidx.recyclerview.widget;

import android.os.Build;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.AbstractC0872f0;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13350b;
    public OverScroller c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Interpolator f13351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f13354g;

    public L0(RecyclerView recyclerView) {
        this.f13354g = recyclerView;
        Interpolator interpolator = RecyclerView.sQuinticInterpolator;
        this.f13351d = interpolator;
        this.f13352e = false;
        this.f13353f = false;
        this.c = new OverScroller(recyclerView.getContext(), interpolator);
    }

    public final void a(int i3, int i10) {
        RecyclerView recyclerView = this.f13354g;
        recyclerView.setScrollState(2);
        this.f13350b = 0;
        this.f13349a = 0;
        Interpolator interpolator = this.f13351d;
        Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
        if (interpolator != interpolator2) {
            this.f13351d = interpolator2;
            this.c = new OverScroller(recyclerView.getContext(), interpolator2);
        }
        this.c.fling(0, 0, i3, i10, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        b();
    }

    public final void b() {
        if (this.f13352e) {
            this.f13353f = true;
            return;
        }
        RecyclerView recyclerView = this.f13354g;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        recyclerView.postOnAnimation(this);
    }

    public final void c(int i3, int i10, Interpolator interpolator, int i11) {
        RecyclerView recyclerView = this.f13354g;
        if (i11 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i3);
            int iAbs2 = Math.abs(i10);
            boolean z10 = iAbs > iAbs2;
            int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z10) {
                iAbs = iAbs2;
            }
            i11 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i12 = i11;
        if (interpolator == null) {
            interpolator = RecyclerView.sQuinticInterpolator;
        }
        if (this.f13351d != interpolator) {
            this.f13351d = interpolator;
            this.c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f13350b = 0;
        this.f13349a = 0;
        recyclerView.setScrollState(2);
        this.c.startScroll(0, 0, i3, i10, i12);
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3;
        int i10;
        int i11;
        int i12;
        int i13;
        RecyclerView recyclerView = this.f13354g;
        if (recyclerView.mLayout == null) {
            recyclerView.removeCallbacks(this);
            this.c.abortAnimation();
            return;
        }
        this.f13353f = false;
        this.f13352e = true;
        recyclerView.consumePendingUpdateOperations();
        OverScroller overScroller = this.c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i14 = currX - this.f13349a;
            int i15 = currY - this.f13350b;
            this.f13349a = currX;
            this.f13350b = currY;
            int iConsumeFlingInHorizontalStretch = recyclerView.consumeFlingInHorizontalStretch(i14);
            int iConsumeFlingInVerticalStretch = recyclerView.consumeFlingInVerticalStretch(i15);
            int[] iArr = recyclerView.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            if (recyclerView.dispatchNestedPreScroll(iConsumeFlingInHorizontalStretch, iConsumeFlingInVerticalStretch, iArr, null, 1)) {
                int[] iArr2 = recyclerView.mReusableIntPair;
                iConsumeFlingInHorizontalStretch -= iArr2[0];
                iConsumeFlingInVerticalStretch -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.considerReleasingGlowsOnScroll(iConsumeFlingInHorizontalStretch, iConsumeFlingInVerticalStretch);
            }
            if (recyclerView.mAdapter != null) {
                int[] iArr3 = recyclerView.mReusableIntPair;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView.scrollStep(iConsumeFlingInHorizontalStretch, iConsumeFlingInVerticalStretch, iArr3);
                int[] iArr4 = recyclerView.mReusableIntPair;
                int i16 = iArr4[0];
                int i17 = iArr4[1];
                int i18 = iConsumeFlingInHorizontalStretch - i16;
                int i19 = iConsumeFlingInVerticalStretch - i17;
                H0 h10 = recyclerView.mLayout.mSmoothScroller;
                if (h10 != null && !h10.isPendingInitialRun() && h10.isRunning()) {
                    int iB = recyclerView.mState.b();
                    if (iB == 0) {
                        h10.stop();
                    } else if (h10.getTargetPosition() >= iB) {
                        h10.setTargetPosition(iB - 1);
                        h10.onAnimation(i16, i17);
                    } else {
                        h10.onAnimation(i16, i17);
                    }
                }
                i3 = i18;
                i11 = i16;
                i10 = i19;
                i12 = i17;
            } else {
                i3 = iConsumeFlingInHorizontalStretch;
                i10 = iConsumeFlingInVerticalStretch;
                i11 = 0;
                i12 = 0;
            }
            if (!recyclerView.mItemDecorations.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr5 = recyclerView.mReusableIntPair;
            iArr5[0] = 0;
            iArr5[1] = 0;
            recyclerView.dispatchNestedScroll(i11, i12, i3, i10, null, 1, iArr5);
            int[] iArr6 = recyclerView.mReusableIntPair;
            int i20 = i3 - iArr6[0];
            int i21 = i10 - iArr6[1];
            if (i11 != 0 || i12 != 0) {
                recyclerView.dispatchOnScrolled(i11, i12);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i20 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i21 != 0));
            H0 h11 = recyclerView.mLayout.mSmoothScroller;
            if ((h11 == null || !h11.isPendingInitialRun()) && z10) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i20 < 0) {
                        i13 = -currVelocity;
                    } else {
                        i13 = i20 > 0 ? currVelocity : 0;
                    }
                    if (i21 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i21 <= 0) {
                        currVelocity = 0;
                    }
                    recyclerView.absorbGlows(i13, currVelocity);
                }
                if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                    A a2 = recyclerView.mPrefetchRegistry;
                    int[] iArr7 = a2.c;
                    if (iArr7 != null) {
                        Arrays.fill(iArr7, -1);
                    }
                    a2.f13263d = 0;
                }
            } else {
                b();
                C c = recyclerView.mGapWorker;
                if (c != null) {
                    c.a(recyclerView, i11, i12);
                }
            }
            if (Build.VERSION.SDK_INT >= 35) {
                AbstractC0985i0.a(recyclerView, Math.abs(overScroller.getCurrVelocity()));
            }
        }
        H0 h12 = recyclerView.mLayout.mSmoothScroller;
        if (h12 != null && h12.isPendingInitialRun()) {
            h12.onAnimation(0, 0);
        }
        this.f13352e = false;
        if (!this.f13353f) {
            recyclerView.setScrollState(0);
            recyclerView.stopNestedScroll(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            recyclerView.postOnAnimation(this);
        }
    }
}
