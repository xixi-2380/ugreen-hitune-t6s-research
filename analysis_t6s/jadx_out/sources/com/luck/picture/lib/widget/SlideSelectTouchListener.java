package com.luck.picture.lib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import androidx.core.view.AbstractC0872f0;
import androidx.recyclerview.widget.InterfaceC1012w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.bugly.BuglyStrategy;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class SlideSelectTouchListener implements InterfaceC1012w0 {
    private boolean isActive;
    private int mBottomBoundFrom;
    private int mBottomBoundTo;
    private int mEnd;
    private int mHeaderViewCount;
    private boolean mInBottomSpot;
    private boolean mInTopSpot;
    private int mLastEnd;
    private int mLastStart;
    private float mLastX;
    private float mLastY;
    private RecyclerView mRecyclerView;
    private int mScrollDistance;
    private OverScroller mScroller;
    private OnSlideSelectListener mSelectListener;
    private int mStart;
    private int mTopBoundFrom;
    private int mTopBoundTo;
    private final Runnable mScrollRunnable = new Runnable() { // from class: com.luck.picture.lib.widget.SlideSelectTouchListener.1
        @Override // java.lang.Runnable
        public void run() {
            if (SlideSelectTouchListener.this.mScroller == null || !SlideSelectTouchListener.this.mScroller.computeScrollOffset()) {
                return;
            }
            SlideSelectTouchListener slideSelectTouchListener = SlideSelectTouchListener.this;
            slideSelectTouchListener.scrollBy(slideSelectTouchListener.mScrollDistance);
            RecyclerView recyclerView = SlideSelectTouchListener.this.mRecyclerView;
            Runnable runnable = SlideSelectTouchListener.this.mScrollRunnable;
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            recyclerView.postOnAnimation(runnable);
        }
    };
    private int mMaxScrollDistance = 16;
    private int mAutoScrollDistance = (int) (Resources.getSystem().getDisplayMetrics().density * 56.0f);
    private int mTouchRegionTopOffset = 0;
    private int mTouchRegionBottomOffset = 0;
    private boolean mScrollAboveTopRegion = true;
    private boolean mScrollBelowTopRegion = true;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnAdvancedSlideSelectListener extends OnSlideSelectListener {
        void onSelectionFinished(int i3);

        void onSelectionStarted(int i3);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnSlideSelectListener {
        void onSelectChange(int i3, int i10, boolean z10);
    }

    public SlideSelectTouchListener() {
        reset();
    }

    private void changeSelectedRange(RecyclerView recyclerView, MotionEvent motionEvent) {
        changeSelectedRange(recyclerView, motionEvent.getX(), motionEvent.getY());
    }

    private void initScroller(Context context) {
        if (this.mScroller == null) {
            this.mScroller = new OverScroller(context, new LinearInterpolator());
        }
    }

    private void notifySelectRangeChange() {
        int i3;
        int i10;
        if (this.mSelectListener == null || (i3 = this.mStart) == -1 || (i10 = this.mEnd) == -1) {
            return;
        }
        int iMin = Math.min(i3, i10);
        int iMax = Math.max(this.mStart, this.mEnd);
        if (iMin < 0) {
            return;
        }
        int i11 = this.mLastStart;
        if (i11 != -1 && this.mLastEnd != -1) {
            if (iMin > i11) {
                this.mSelectListener.onSelectChange(i11, iMin - 1, false);
            } else if (iMin < i11) {
                this.mSelectListener.onSelectChange(iMin, i11 - 1, true);
            }
            int i12 = this.mLastEnd;
            if (iMax > i12) {
                this.mSelectListener.onSelectChange(i12 + 1, iMax, true);
            } else if (iMax < i12) {
                this.mSelectListener.onSelectChange(iMax + 1, i12, false);
            }
        } else if (iMax - iMin == 1) {
            this.mSelectListener.onSelectChange(iMin, iMin, true);
        } else {
            this.mSelectListener.onSelectChange(iMin, iMax, true);
        }
        this.mLastStart = iMin;
        this.mLastEnd = iMax;
    }

    private void processAutoScroll(MotionEvent motionEvent) {
        int y6 = (int) motionEvent.getY();
        int i3 = this.mTopBoundFrom;
        if (y6 >= i3 && y6 <= this.mTopBoundTo) {
            this.mLastX = motionEvent.getX();
            this.mLastY = motionEvent.getY();
            int i10 = this.mTopBoundTo;
            int i11 = this.mTopBoundFrom;
            this.mScrollDistance = (int) (this.mMaxScrollDistance * (((i10 - i11) - (y6 - i11)) / (i10 - i11)) * (-1.0f));
            if (this.mInTopSpot) {
                return;
            }
            this.mInTopSpot = true;
            startAutoScroll();
            return;
        }
        if (this.mScrollAboveTopRegion && y6 < i3) {
            this.mLastX = motionEvent.getX();
            this.mLastY = motionEvent.getY();
            this.mScrollDistance = this.mMaxScrollDistance * (-1);
            if (this.mInTopSpot) {
                return;
            }
            this.mInTopSpot = true;
            startAutoScroll();
            return;
        }
        if (y6 >= this.mBottomBoundFrom && y6 <= this.mBottomBoundTo) {
            this.mLastX = motionEvent.getX();
            this.mLastY = motionEvent.getY();
            float f10 = y6;
            int i12 = this.mBottomBoundFrom;
            this.mScrollDistance = (int) (this.mMaxScrollDistance * ((f10 - i12) / (this.mBottomBoundTo - i12)));
            if (this.mInBottomSpot) {
                return;
            }
            this.mInBottomSpot = true;
            startAutoScroll();
            return;
        }
        if (!this.mScrollBelowTopRegion || y6 <= this.mBottomBoundTo) {
            this.mInBottomSpot = false;
            this.mInTopSpot = false;
            this.mLastX = Float.MIN_VALUE;
            this.mLastY = Float.MIN_VALUE;
            stopAutoScroll();
            return;
        }
        this.mLastX = motionEvent.getX();
        this.mLastY = motionEvent.getY();
        this.mScrollDistance = this.mMaxScrollDistance;
        if (this.mInTopSpot) {
            return;
        }
        this.mInTopSpot = true;
        startAutoScroll();
    }

    private void reset() {
        setActive(false);
        OnSlideSelectListener onSlideSelectListener = this.mSelectListener;
        if (onSlideSelectListener != null && (onSlideSelectListener instanceof OnAdvancedSlideSelectListener)) {
            ((OnAdvancedSlideSelectListener) onSlideSelectListener).onSelectionFinished(this.mEnd);
        }
        this.mStart = -1;
        this.mEnd = -1;
        this.mLastStart = -1;
        this.mLastEnd = -1;
        this.mInTopSpot = false;
        this.mInBottomSpot = false;
        this.mLastX = Float.MIN_VALUE;
        this.mLastY = Float.MIN_VALUE;
        stopAutoScroll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollBy(int i3) {
        this.mRecyclerView.scrollBy(0, i3 > 0 ? Math.min(i3, this.mMaxScrollDistance) : Math.max(i3, -this.mMaxScrollDistance));
        float f10 = this.mLastX;
        if (f10 != Float.MIN_VALUE) {
            float f11 = this.mLastY;
            if (f11 != Float.MIN_VALUE) {
                changeSelectedRange(this.mRecyclerView, f10, f11);
            }
        }
    }

    @Override // androidx.recyclerview.widget.InterfaceC1012w0
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (!this.isActive || recyclerView.getAdapter() == null || recyclerView.getAdapter().getItemCount() == 0) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0 || action == 5) {
            reset();
        }
        this.mRecyclerView = recyclerView;
        int height = recyclerView.getHeight();
        int i3 = this.mTouchRegionTopOffset;
        this.mTopBoundFrom = i3;
        int i10 = this.mAutoScrollDistance;
        this.mTopBoundTo = i3 + i10;
        int i11 = height + this.mTouchRegionBottomOffset;
        this.mBottomBoundFrom = i11 - i10;
        this.mBottomBoundTo = i11;
        return true;
    }

    @Override // androidx.recyclerview.widget.InterfaceC1012w0
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (!this.isActive) {
            reset();
            return;
        }
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                if (!this.mInTopSpot && !this.mInBottomSpot) {
                    changeSelectedRange(recyclerView, motionEvent);
                }
                processAutoScroll(motionEvent);
                return;
            }
            if (action != 3 && action != 6) {
                return;
            }
        }
        reset();
    }

    public void setActive(boolean z10) {
        this.isActive = z10;
    }

    public SlideSelectTouchListener setRecyclerViewHeaderCount(int i3) {
        this.mHeaderViewCount = i3;
        return this;
    }

    public void startAutoScroll() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return;
        }
        initScroller(recyclerView.getContext());
        if (this.mScroller.isFinished()) {
            this.mRecyclerView.removeCallbacks(this.mScrollRunnable);
            OverScroller overScroller = this.mScroller;
            overScroller.startScroll(0, overScroller.getCurrY(), 0, 5000, BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH);
            RecyclerView recyclerView2 = this.mRecyclerView;
            Runnable runnable = this.mScrollRunnable;
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            recyclerView2.postOnAnimation(runnable);
        }
    }

    public void startSlideSelection(int i3) {
        setActive(true);
        this.mStart = i3;
        this.mEnd = i3;
        this.mLastStart = i3;
        this.mLastEnd = i3;
        OnSlideSelectListener onSlideSelectListener = this.mSelectListener;
        if (onSlideSelectListener == null || !(onSlideSelectListener instanceof OnAdvancedSlideSelectListener)) {
            return;
        }
        ((OnAdvancedSlideSelectListener) onSlideSelectListener).onSelectionStarted(i3);
    }

    public void stopAutoScroll() {
        try {
            OverScroller overScroller = this.mScroller;
            if (overScroller == null || overScroller.isFinished()) {
                return;
            }
            this.mRecyclerView.removeCallbacks(this.mScrollRunnable);
            this.mScroller.abortAnimation();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public SlideSelectTouchListener withBottomOffset(int i3) {
        this.mTouchRegionBottomOffset = i3;
        return this;
    }

    public SlideSelectTouchListener withMaxScrollDistance(int i3) {
        this.mMaxScrollDistance = i3;
        return this;
    }

    public SlideSelectTouchListener withScrollAboveTopRegion(boolean z10) {
        this.mScrollAboveTopRegion = z10;
        return this;
    }

    public SlideSelectTouchListener withScrollBelowTopRegion(boolean z10) {
        this.mScrollBelowTopRegion = z10;
        return this;
    }

    public SlideSelectTouchListener withSelectListener(OnSlideSelectListener onSlideSelectListener) {
        this.mSelectListener = onSlideSelectListener;
        return this;
    }

    public SlideSelectTouchListener withTopOffset(int i3) {
        this.mTouchRegionTopOffset = i3;
        return this;
    }

    public SlideSelectTouchListener withTouchRegion(int i3) {
        this.mAutoScrollDistance = i3;
        return this;
    }

    private void changeSelectedRange(RecyclerView recyclerView, float f10, float f11) {
        int childAdapterPosition;
        View viewFindChildViewUnder = recyclerView.findChildViewUnder(f10, f11);
        if (viewFindChildViewUnder == null || (childAdapterPosition = recyclerView.getChildAdapterPosition(viewFindChildViewUnder) - this.mHeaderViewCount) == -1 || this.mEnd == childAdapterPosition) {
            return;
        }
        this.mEnd = childAdapterPosition;
        notifySelectRangeChange();
    }

    @Override // androidx.recyclerview.widget.InterfaceC1012w0
    public void onRequestDisallowInterceptTouchEvent(boolean z10) {
    }
}
