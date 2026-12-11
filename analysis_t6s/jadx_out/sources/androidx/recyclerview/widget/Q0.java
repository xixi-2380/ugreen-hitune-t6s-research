package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Q0 extends AbstractC1010v0 {
    static final float MILLISECONDS_PER_INCH = 100.0f;
    private Scroller mGravityScroller;
    RecyclerView mRecyclerView;
    private final AbstractC1014x0 mScrollListener = new P0(this);

    public void attachToRecyclerView(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(this.mScrollListener);
            this.mRecyclerView.setOnFlingListener(null);
        }
        this.mRecyclerView = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.mRecyclerView.addOnScrollListener(this.mScrollListener);
            this.mRecyclerView.setOnFlingListener(this);
            this.mGravityScroller = new Scroller(this.mRecyclerView.getContext(), new DecelerateInterpolator());
            snapToTargetExistingView();
        }
    }

    public abstract int[] calculateDistanceToFinalSnap(AbstractC1004s0 abstractC1004s0, View view);

    @SuppressLint({"UnknownNullness"})
    public int[] calculateScrollDistance(int i3, int i10) {
        this.mGravityScroller.fling(0, 0, i3, i10, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.mGravityScroller.getFinalX(), this.mGravityScroller.getFinalY()};
    }

    public H0 createScroller(AbstractC1004s0 abstractC1004s0) {
        return createSnapScroller(abstractC1004s0);
    }

    @Deprecated
    public U createSnapScroller(AbstractC1004s0 abstractC1004s0) {
        if (abstractC1004s0 instanceof G0) {
            return new C0971b0(this, this.mRecyclerView.getContext(), 1);
        }
        return null;
    }

    public abstract View findSnapView(AbstractC1004s0 abstractC1004s0);

    public abstract int findTargetSnapPosition(AbstractC1004s0 abstractC1004s0, int i3, int i10);

    @Override // androidx.recyclerview.widget.AbstractC1010v0
    public boolean onFling(int i3, int i10) {
        H0 h0CreateScroller;
        int iFindTargetSnapPosition;
        AbstractC1004s0 layoutManager = this.mRecyclerView.getLayoutManager();
        if (layoutManager == null || this.mRecyclerView.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.mRecyclerView.getMinFlingVelocity();
        if ((Math.abs(i10) <= minFlingVelocity && Math.abs(i3) <= minFlingVelocity) || !(layoutManager instanceof G0) || (h0CreateScroller = createScroller(layoutManager)) == null || (iFindTargetSnapPosition = findTargetSnapPosition(layoutManager, i3, i10)) == -1) {
            return false;
        }
        h0CreateScroller.setTargetPosition(iFindTargetSnapPosition);
        layoutManager.startSmoothScroll(h0CreateScroller);
        return true;
    }

    public void snapToTargetExistingView() {
        AbstractC1004s0 layoutManager;
        View viewFindSnapView;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewFindSnapView = findSnapView(layoutManager)) == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = calculateDistanceToFinalSnap(layoutManager, viewFindSnapView);
        int i3 = iArrCalculateDistanceToFinalSnap[0];
        if (i3 == 0 && iArrCalculateDistanceToFinalSnap[1] == 0) {
            return;
        }
        this.mRecyclerView.smoothScrollBy(i3, iArrCalculateDistanceToFinalSnap[1]);
    }
}
