package androidx.swiperefreshlayout.widget;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f13722b;

    public /* synthetic */ h(SwipeRefreshLayout swipeRefreshLayout, int i3) {
        this.f13721a = i3;
        this.f13722b = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        switch (this.f13721a) {
            case 0:
                SwipeRefreshLayout swipeRefreshLayout = this.f13722b;
                int iAbs = !swipeRefreshLayout.mUsingCustomStart ? swipeRefreshLayout.mSpinnerOffsetEnd - Math.abs(swipeRefreshLayout.mOriginalOffsetTop) : swipeRefreshLayout.mSpinnerOffsetEnd;
                int i3 = swipeRefreshLayout.mFrom;
                swipeRefreshLayout.setTargetOffsetTopAndBottom((i3 + ((int) ((iAbs - i3) * f10))) - swipeRefreshLayout.mCircleView.getTop());
                e eVar = swipeRefreshLayout.mProgress;
                float f11 = 1.0f - f10;
                d dVar = eVar.f13712a;
                if (f11 != dVar.f13703p) {
                    dVar.f13703p = f11;
                }
                eVar.invalidateSelf();
                break;
            case 1:
                SwipeRefreshLayout swipeRefreshLayout2 = this.f13722b;
                float f12 = swipeRefreshLayout2.mStartingScale;
                swipeRefreshLayout2.setAnimationProgress(((-f12) * f10) + f12);
                swipeRefreshLayout2.moveToStart(f10);
                break;
            case 2:
                this.f13722b.setAnimationProgress(f10);
                break;
            case 3:
                this.f13722b.setAnimationProgress(1.0f - f10);
                break;
            default:
                this.f13722b.moveToStart(f10);
                break;
        }
    }
}
