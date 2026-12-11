package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AbstractC0872f0;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.recyclerview.widget.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1004s0 {
    boolean mAutoMeasure;
    C0984i mChildHelper;
    private int mHeight;
    private int mHeightMode;
    X0 mHorizontalBoundCheck;
    private final W0 mHorizontalBoundCheckCallback;
    boolean mIsAttachedToWindow;
    private boolean mItemPrefetchEnabled;
    private boolean mMeasurementCacheEnabled;
    int mPrefetchMaxCountObserved;
    boolean mPrefetchMaxObservedInInitialPrefetch;
    RecyclerView mRecyclerView;
    boolean mRequestedSimpleAnimations;
    H0 mSmoothScroller;
    X0 mVerticalBoundCheck;
    private final W0 mVerticalBoundCheckCallback;
    private int mWidth;
    private int mWidthMode;

    public AbstractC1004s0() {
        C0999p0 c0999p0 = new C0999p0(this, 0);
        this.mHorizontalBoundCheckCallback = c0999p0;
        C0999p0 c0999p1 = new C0999p0(this, 1);
        this.mVerticalBoundCheckCallback = c0999p1;
        this.mHorizontalBoundCheck = new X0(c0999p0);
        this.mVerticalBoundCheck = new X0(c0999p1);
        this.mRequestedSimpleAnimations = false;
        this.mIsAttachedToWindow = false;
        this.mAutoMeasure = false;
        this.mMeasurementCacheEnabled = true;
        this.mItemPrefetchEnabled = true;
    }

    public static boolean b(int i3, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (i11 > 0 && i3 != i11) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i3;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i3;
        }
        return true;
    }

    public static int chooseSize(int i3, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i10, i11) : size;
        }
        return Math.min(size, Math.max(i10, i11));
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000c A[PHI: r3
  0x000c: PHI (r3v5 int) = (r3v0 int), (r3v2 int), (r3v0 int) binds: [B:7:0x0010, B:11:0x0016, B:4:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    @Deprecated
    public static int getChildMeasureSpec(int i3, int i10, int i11, boolean z10) {
        int i12 = i3 - i10;
        int i13 = 0;
        int iMax = Math.max(0, i12);
        if (z10) {
            if (i11 >= 0) {
                i13 = 1073741824;
            } else {
                i11 = 0;
            }
        } else if (i11 >= 0) {
            i13 = 1073741824;
        } else if (i11 == -1) {
            i11 = iMax;
            i13 = 1073741824;
        } else if (i11 == -2) {
            i13 = Integer.MIN_VALUE;
            i11 = iMax;
        } else {
            i11 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i11, i13);
    }

    public static C1002r0 getProperties(Context context, AttributeSet attributeSet, int i3, int i10) {
        C1002r0 c1002r0 = new C1002r0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Q0.a.f4150a, i3, i10);
        c1002r0.f13525a = typedArrayObtainStyledAttributes.getInt(0, 1);
        c1002r0.f13526b = typedArrayObtainStyledAttributes.getInt(10, 1);
        c1002r0.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        c1002r0.f13527d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return c1002r0;
    }

    public final void a(View view, int i3, boolean z10) {
        M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (z10 || childViewHolderInt.isRemoved()) {
            androidx.collection.D d10 = this.mRecyclerView.mViewInfoStore.f13446a;
            Y0 y0A = (Y0) d10.get(childViewHolderInt);
            if (y0A == null) {
                y0A = Y0.a();
                d10.put(childViewHolderInt, y0A);
            }
            y0A.f13438a |= 1;
        } else {
            this.mRecyclerView.mViewInfoStore.c(childViewHolderInt);
        }
        C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
        if (childViewHolderInt.wasReturnedFromScrap() || childViewHolderInt.isScrap()) {
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.unScrap();
            } else {
                childViewHolderInt.clearReturnedFromScrapFlag();
            }
            this.mChildHelper.b(view, i3, view.getLayoutParams(), false);
        } else if (view.getParent() == this.mRecyclerView) {
            int iJ = this.mChildHelper.j(view);
            if (i3 == -1) {
                i3 = this.mChildHelper.e();
            }
            if (iJ == -1) {
                StringBuilder sb2 = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                sb2.append(this.mRecyclerView.indexOfChild(view));
                throw new IllegalStateException(androidx.media3.common.d.e(this.mRecyclerView, sb2));
            }
            if (iJ != i3) {
                this.mRecyclerView.mLayout.moveView(iJ, i3);
            }
        } else {
            this.mChildHelper.a(view, i3, false);
            c1006t0.c = true;
            H0 h10 = this.mSmoothScroller;
            if (h10 != null && h10.isRunning()) {
                this.mSmoothScroller.onChildAttachedToWindow(view);
            }
        }
        if (c1006t0.f13538d) {
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "consuming pending invalidate on child " + c1006t0.f13536a);
            }
            childViewHolderInt.itemView.invalidate();
            c1006t0.f13538d = false;
        }
    }

    @SuppressLint({"UnknownNullness"})
    public void addDisappearingView(View view) {
        addDisappearingView(view, -1);
    }

    @SuppressLint({"UnknownNullness"})
    public void addView(View view) {
        addView(view, -1);
    }

    public void assertInLayoutOrScroll(String str) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.assertInLayoutOrScroll(str);
        }
    }

    public void assertNotInLayoutOrScroll(String str) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.assertNotInLayoutOrScroll(str);
        }
    }

    public void attachView(View view, int i3, C1006t0 c1006t0) {
        M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt.isRemoved()) {
            androidx.collection.D d10 = this.mRecyclerView.mViewInfoStore.f13446a;
            Y0 y0A = (Y0) d10.get(childViewHolderInt);
            if (y0A == null) {
                y0A = Y0.a();
                d10.put(childViewHolderInt, y0A);
            }
            y0A.f13438a |= 1;
        } else {
            this.mRecyclerView.mViewInfoStore.c(childViewHolderInt);
        }
        this.mChildHelper.b(view, i3, c1006t0, childViewHolderInt.isRemoved());
    }

    public final void c(A0 a2, int i3, View view) {
        M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt.shouldIgnore()) {
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "ignoring view " + childViewHolderInt);
                return;
            }
            return;
        }
        if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !this.mRecyclerView.mAdapter.hasStableIds()) {
            removeViewAt(i3);
            a2.j(childViewHolderInt);
        } else {
            detachViewAt(i3);
            a2.k(view);
            this.mRecyclerView.mViewInfoStore.c(childViewHolderInt);
        }
    }

    public void calculateItemDecorationsForChild(View view, Rect rect) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.getItemDecorInsetsForChild(view));
        }
    }

    public abstract boolean canScrollHorizontally();

    public abstract boolean canScrollVertically();

    public boolean checkLayoutParams(C1006t0 c1006t0) {
        return c1006t0 != null;
    }

    public abstract int computeHorizontalScrollExtent(I0 i3);

    public abstract int computeHorizontalScrollOffset(I0 i3);

    public abstract int computeHorizontalScrollRange(I0 i3);

    public abstract int computeVerticalScrollExtent(I0 i3);

    public abstract int computeVerticalScrollOffset(I0 i3);

    public abstract int computeVerticalScrollRange(I0 i3);

    public void detachAndScrapAttachedViews(A0 a2) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            c(a2, childCount, getChildAt(childCount));
        }
    }

    public void detachAndScrapView(View view, A0 a2) {
        c(a2, this.mChildHelper.j(view), view);
    }

    public void detachAndScrapViewAt(int i3, A0 a2) {
        c(a2, i3, getChildAt(i3));
    }

    public void detachView(View view) {
        int iJ = this.mChildHelper.j(view);
        if (iJ >= 0) {
            this.mChildHelper.c(iJ);
        }
    }

    public void detachViewAt(int i3) {
        getChildAt(i3);
        this.mChildHelper.c(i3);
    }

    public void dispatchAttachedToWindow(RecyclerView recyclerView) {
        this.mIsAttachedToWindow = true;
        onAttachedToWindow(recyclerView);
    }

    public void dispatchDetachedFromWindow(RecyclerView recyclerView, A0 a2) {
        this.mIsAttachedToWindow = false;
        onDetachedFromWindow(recyclerView, a2);
    }

    @SuppressLint({"UnknownNullness"})
    public void endAnimation(View view) {
        AbstractC0995n0 abstractC0995n0 = this.mRecyclerView.mItemAnimator;
        if (abstractC0995n0 != null) {
            abstractC0995n0.d(RecyclerView.getChildViewHolderInt(view));
        }
    }

    public View findContainingItemView(View view) {
        View viewFindContainingItemView;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || (viewFindContainingItemView = recyclerView.findContainingItemView(view)) == null || this.mChildHelper.c.contains(viewFindContainingItemView)) {
            return null;
        }
        return viewFindContainingItemView;
    }

    public View findViewByPosition(int i3) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
            if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i3 && !childViewHolderInt.shouldIgnore() && (this.mRecyclerView.mState.f13318g || !childViewHolderInt.isRemoved())) {
                return childAt;
            }
        }
        return null;
    }

    public abstract C1006t0 generateDefaultLayoutParams();

    @SuppressLint({"UnknownNullness"})
    public C1006t0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C1006t0) {
            return new C1006t0((C1006t0) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1006t0((ViewGroup.MarginLayoutParams) layoutParams) : new C1006t0(layoutParams);
    }

    public int getBaseline() {
        return -1;
    }

    public int getBottomDecorationHeight(View view) {
        return ((C1006t0) view.getLayoutParams()).f13537b.bottom;
    }

    public View getChildAt(int i3) {
        C0984i c0984i = this.mChildHelper;
        if (c0984i != null) {
            return c0984i.d(i3);
        }
        return null;
    }

    public int getChildCount() {
        C0984i c0984i = this.mChildHelper;
        if (c0984i != null) {
            return c0984i.e();
        }
        return 0;
    }

    public boolean getClipToPadding() {
        RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView != null && recyclerView.mClipToPadding;
    }

    public int getColumnCountForAccessibility(A0 a2, I0 i3) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || recyclerView.mAdapter == null || !canScrollHorizontally()) {
            return 1;
        }
        return this.mRecyclerView.mAdapter.getItemCount();
    }

    public int getDecoratedBottom(View view) {
        return getBottomDecorationHeight(view) + view.getBottom();
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public int getDecoratedLeft(View view) {
        return view.getLeft() - getLeftDecorationWidth(view);
    }

    public int getDecoratedMeasuredHeight(View view) {
        Rect rect = ((C1006t0) view.getLayoutParams()).f13537b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public int getDecoratedMeasuredWidth(View view) {
        Rect rect = ((C1006t0) view.getLayoutParams()).f13537b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public int getDecoratedRight(View view) {
        return getRightDecorationWidth(view) + view.getRight();
    }

    public int getDecoratedTop(View view) {
        return view.getTop() - getTopDecorationHeight(view);
    }

    public View getFocusedChild() {
        View focusedChild;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.mChildHelper.c.contains(focusedChild)) {
            return null;
        }
        return focusedChild;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getHeightMode() {
        return this.mHeightMode;
    }

    public int getItemCount() {
        RecyclerView recyclerView = this.mRecyclerView;
        AbstractC0979f0 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    public int getItemViewType(View view) {
        return RecyclerView.getChildViewHolderInt(view).getItemViewType();
    }

    public int getLayoutDirection() {
        return this.mRecyclerView.getLayoutDirection();
    }

    public int getLeftDecorationWidth(View view) {
        return ((C1006t0) view.getLayoutParams()).f13537b.left;
    }

    public int getMinimumHeight() {
        RecyclerView recyclerView = this.mRecyclerView;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        return recyclerView.getMinimumHeight();
    }

    public int getMinimumWidth() {
        RecyclerView recyclerView = this.mRecyclerView;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        return recyclerView.getMinimumWidth();
    }

    public int getPaddingBottom() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public int getPaddingEnd() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        return recyclerView.getPaddingEnd();
    }

    public int getPaddingLeft() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public int getPaddingRight() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public int getPaddingStart() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        return recyclerView.getPaddingStart();
    }

    public int getPaddingTop() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int getPosition(View view) {
        return ((C1006t0) view.getLayoutParams()).f13536a.getLayoutPosition();
    }

    public int getRightDecorationWidth(View view) {
        return ((C1006t0) view.getLayoutParams()).f13537b.right;
    }

    public int getRowCountForAccessibility(A0 a2, I0 i3) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || recyclerView.mAdapter == null || !canScrollVertically()) {
            return 1;
        }
        return this.mRecyclerView.mAdapter.getItemCount();
    }

    public int getSelectionModeForAccessibility(A0 a2, I0 i3) {
        return 0;
    }

    public int getTopDecorationHeight(View view) {
        return ((C1006t0) view.getLayoutParams()).f13537b.top;
    }

    public void getTransformedBoundingBox(View view, boolean z10, Rect rect) {
        Matrix matrix;
        if (z10) {
            Rect rect2 = ((C1006t0) view.getLayoutParams()).f13537b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        } else {
            rect.set(0, 0, view.getWidth(), view.getHeight());
        }
        if (this.mRecyclerView != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.mRecyclerView.mTempRectF;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int getWidthMode() {
        return this.mWidthMode;
    }

    public boolean hasFlexibleChildInBothOrientations() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ViewGroup.LayoutParams layoutParams = getChildAt(i3).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    public boolean hasFocus() {
        RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView != null && recyclerView.hasFocus();
    }

    public void ignoreView(View view) {
        ViewParent parent = view.getParent();
        RecyclerView recyclerView = this.mRecyclerView;
        if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
            throw new IllegalArgumentException(androidx.media3.common.d.e(this.mRecyclerView, new StringBuilder("View should be fully attached to be ignored")));
        }
        M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        childViewHolderInt.addFlags(128);
        this.mRecyclerView.mViewInfoStore.d(childViewHolderInt);
    }

    public boolean isAttachedToWindow() {
        return this.mIsAttachedToWindow;
    }

    public abstract boolean isAutoMeasureEnabled();

    public boolean isFocused() {
        RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView != null && recyclerView.isFocused();
    }

    public final boolean isItemPrefetchEnabled() {
        return this.mItemPrefetchEnabled;
    }

    public boolean isLayoutHierarchical(A0 a2, I0 i3) {
        return false;
    }

    public boolean isLayoutReversed() {
        return false;
    }

    public boolean isMeasurementCacheEnabled() {
        return this.mMeasurementCacheEnabled;
    }

    public boolean isSmoothScrolling() {
        H0 h10 = this.mSmoothScroller;
        return h10 != null && h10.isRunning();
    }

    public boolean isViewPartiallyVisible(View view, boolean z10, boolean z11) {
        boolean z12 = this.mHorizontalBoundCheck.b(view) && this.mVerticalBoundCheck.b(view);
        return z10 ? z12 : !z12;
    }

    public void layoutDecorated(View view, int i3, int i10, int i11, int i12) {
        Rect rect = ((C1006t0) view.getLayoutParams()).f13537b;
        view.layout(i3 + rect.left, i10 + rect.top, i11 - rect.right, i12 - rect.bottom);
    }

    public void layoutDecoratedWithMargins(View view, int i3, int i10, int i11, int i12) {
        C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
        Rect rect = c1006t0.f13537b;
        view.layout(i3 + rect.left + ((ViewGroup.MarginLayoutParams) c1006t0).leftMargin, i10 + rect.top + ((ViewGroup.MarginLayoutParams) c1006t0).topMargin, (i11 - rect.right) - ((ViewGroup.MarginLayoutParams) c1006t0).rightMargin, (i12 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c1006t0).bottomMargin);
    }

    public void measureChild(View view, int i3, int i10) {
        C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
        Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
        int i11 = itemDecorInsetsForChild.left + itemDecorInsetsForChild.right + i3;
        int i12 = itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom + i10;
        int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft() + i11, ((ViewGroup.MarginLayoutParams) c1006t0).width, canScrollHorizontally());
        int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop() + i12, ((ViewGroup.MarginLayoutParams) c1006t0).height, canScrollVertically());
        if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, c1006t0)) {
            view.measure(childMeasureSpec, childMeasureSpec2);
        }
    }

    public void measureChildWithMargins(View view, int i3, int i10) {
        C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
        Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
        int i11 = itemDecorInsetsForChild.left + itemDecorInsetsForChild.right + i3;
        int i12 = itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom + i10;
        int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1006t0).leftMargin + ((ViewGroup.MarginLayoutParams) c1006t0).rightMargin + i11, ((ViewGroup.MarginLayoutParams) c1006t0).width, canScrollHorizontally());
        int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) c1006t0).topMargin + ((ViewGroup.MarginLayoutParams) c1006t0).bottomMargin + i12, ((ViewGroup.MarginLayoutParams) c1006t0).height, canScrollVertically());
        if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, c1006t0)) {
            view.measure(childMeasureSpec, childMeasureSpec2);
        }
    }

    public void moveView(int i3, int i10) {
        View childAt = getChildAt(i3);
        if (childAt != null) {
            detachViewAt(i3);
            attachView(childAt, i10);
        } else {
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i3 + this.mRecyclerView.toString());
        }
    }

    public void offsetChildrenHorizontal(int i3) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.offsetChildrenHorizontal(i3);
        }
    }

    public void offsetChildrenVertical(int i3) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.offsetChildrenVertical(i3);
        }
    }

    public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i3, int i10) {
        return false;
    }

    @Deprecated
    public void onDetachedFromWindow(RecyclerView recyclerView) {
    }

    public abstract void onDetachedFromWindow(RecyclerView recyclerView, A0 a2);

    public abstract View onFocusSearchFailed(View view, int i3, A0 a2, I0 i10);

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.mRecyclerView;
        onInitializeAccessibilityEvent(recyclerView.mRecycler, recyclerView.mState, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(o0.e eVar) {
        RecyclerView recyclerView = this.mRecyclerView;
        onInitializeAccessibilityNodeInfo(recyclerView.mRecycler, recyclerView.mState, eVar);
    }

    public void onInitializeAccessibilityNodeInfoForItem(View view, o0.e eVar) {
        M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt == null || childViewHolderInt.isRemoved()) {
            return;
        }
        C0984i c0984i = this.mChildHelper;
        if (c0984i.c.contains(childViewHolderInt.itemView)) {
            return;
        }
        RecyclerView recyclerView = this.mRecyclerView;
        onInitializeAccessibilityNodeInfoForItem(recyclerView.mRecycler, recyclerView.mState, view, eVar);
    }

    public View onInterceptFocusSearch(View view, int i3) {
        return null;
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i3, int i10) {
    }

    public abstract void onLayoutChildren(A0 a2, I0 i3);

    public abstract void onLayoutCompleted(I0 i3);

    public void onMeasure(A0 a2, I0 i3, int i10, int i11) {
        this.mRecyclerView.defaultOnMeasure(i10, i11);
    }

    @Deprecated
    public boolean onRequestChildFocus(RecyclerView recyclerView, View view, View view2) {
        return isSmoothScrolling() || recyclerView.isComputingLayout();
    }

    public Parcelable onSaveInstanceState() {
        return null;
    }

    public void onSmoothScrollerStopped(H0 h10) {
        if (this.mSmoothScroller == h10) {
            this.mSmoothScroller = null;
        }
    }

    public boolean performAccessibilityAction(int i3, Bundle bundle) {
        RecyclerView recyclerView = this.mRecyclerView;
        return performAccessibilityAction(recyclerView.mRecycler, recyclerView.mState, i3, bundle);
    }

    public boolean performAccessibilityActionForItem(A0 a2, I0 i3, View view, int i10, Bundle bundle) {
        return false;
    }

    public void postOnAnimation(Runnable runnable) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            recyclerView.postOnAnimation(runnable);
        }
    }

    public void removeAllViews() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            this.mChildHelper.k(childCount);
        }
    }

    public void removeAndRecycleAllViews(A0 a2) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (!RecyclerView.getChildViewHolderInt(getChildAt(childCount)).shouldIgnore()) {
                removeAndRecycleViewAt(childCount, a2);
            }
        }
    }

    public void removeAndRecycleScrapInt(A0 a2) {
        ArrayList arrayList = a2.f13264a;
        int size = arrayList.size();
        for (int i3 = size - 1; i3 >= 0; i3--) {
            View view = ((M0) arrayList.get(i3)).itemView;
            M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.setIsRecyclable(false);
                if (childViewHolderInt.isTmpDetached()) {
                    this.mRecyclerView.removeDetachedView(view, false);
                }
                AbstractC0995n0 abstractC0995n0 = this.mRecyclerView.mItemAnimator;
                if (abstractC0995n0 != null) {
                    abstractC0995n0.d(childViewHolderInt);
                }
                childViewHolderInt.setIsRecyclable(true);
                M0 childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view);
                childViewHolderInt2.mScrapContainer = null;
                childViewHolderInt2.mInChangeScrap = false;
                childViewHolderInt2.clearReturnedFromScrapFlag();
                a2.j(childViewHolderInt2);
            }
        }
        arrayList.clear();
        ArrayList arrayList2 = a2.f13265b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.mRecyclerView.invalidate();
        }
    }

    public void removeAndRecycleView(View view, A0 a2) {
        removeView(view);
        a2.i(view);
    }

    public void removeAndRecycleViewAt(int i3, A0 a2) {
        View childAt = getChildAt(i3);
        removeViewAt(i3);
        a2.i(childAt);
    }

    public boolean removeCallbacks(Runnable runnable) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.removeCallbacks(runnable);
        }
        return false;
    }

    public void removeDetachedView(View view) {
        this.mRecyclerView.removeDetachedView(view, false);
    }

    @SuppressLint({"UnknownNullness"})
    public void removeView(View view) {
        C0984i c0984i = this.mChildHelper;
        C0977e0 c0977e0 = c0984i.f13474a;
        int i3 = c0984i.f13476d;
        if (i3 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i3 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            c0984i.f13476d = 1;
            c0984i.f13477e = view;
            int iIndexOfChild = c0977e0.f13461a.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (c0984i.f13475b.u(iIndexOfChild)) {
                    c0984i.l(view);
                }
                c0977e0.e(iIndexOfChild);
            }
        } finally {
            c0984i.f13476d = 0;
            c0984i.f13477e = null;
        }
    }

    public void removeViewAt(int i3) {
        if (getChildAt(i3) != null) {
            this.mChildHelper.k(i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i3 = left - paddingLeft;
        int iMin = Math.min(0, i3);
        int i10 = top - paddingTop;
        int iMin2 = Math.min(0, i10);
        int i11 = iWidth - width;
        int iMax = Math.max(0, i11);
        int iMax2 = Math.max(0, iHeight - height);
        if (getLayoutDirection() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i3, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i11);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i10, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i12 = iArr[0];
        int i13 = iArr[1];
        if (z11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int paddingLeft2 = getPaddingLeft();
                int paddingTop2 = getPaddingTop();
                int width2 = getWidth() - getPaddingRight();
                int height2 = getHeight() - getPaddingBottom();
                Rect rect2 = this.mRecyclerView.mTempRect;
                getDecoratedBoundsWithMargins(focusedChild, rect2);
                if (rect2.left - i12 < width2 && rect2.right - i12 > paddingLeft2 && rect2.top - i13 < height2 && rect2.bottom - i13 > paddingTop2) {
                    if (i12 == 0) {
                    }
                    if (z10) {
                        recyclerView.scrollBy(i12, i13);
                    } else {
                        recyclerView.smoothScrollBy(i12, i13);
                    }
                    return true;
                }
            }
        } else if (i12 == 0 || i13 != 0) {
            if (z10) {
                recyclerView.scrollBy(i12, i13);
            } else {
                recyclerView.smoothScrollBy(i12, i13);
            }
            return true;
        }
        return false;
    }

    public void requestLayout() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public void requestSimpleAnimationsInNextLayout() {
        this.mRequestedSimpleAnimations = true;
    }

    public abstract int scrollHorizontallyBy(int i3, A0 a2, I0 i10);

    public abstract void scrollToPosition(int i3);

    public abstract int scrollVerticallyBy(int i3, A0 a2, I0 i10);

    @Deprecated
    public void setAutoMeasureEnabled(boolean z10) {
        this.mAutoMeasure = z10;
    }

    public void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
        setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), Pow2.MAX_POW2));
    }

    public final void setItemPrefetchEnabled(boolean z10) {
        if (z10 != this.mItemPrefetchEnabled) {
            this.mItemPrefetchEnabled = z10;
            this.mPrefetchMaxCountObserved = 0;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.mRecycler.n();
            }
        }
    }

    public void setMeasureSpecs(int i3, int i10) {
        this.mWidth = View.MeasureSpec.getSize(i3);
        int mode = View.MeasureSpec.getMode(i3);
        this.mWidthMode = mode;
        if (mode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
            this.mWidth = 0;
        }
        this.mHeight = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i10);
        this.mHeightMode = mode2;
        if (mode2 != 0 || RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
            return;
        }
        this.mHeight = 0;
    }

    public void setMeasuredDimension(Rect rect, int i3, int i10) {
        setMeasuredDimension(chooseSize(i3, getPaddingRight() + getPaddingLeft() + rect.width(), getMinimumWidth()), chooseSize(i10, getPaddingBottom() + getPaddingTop() + rect.height(), getMinimumHeight()));
    }

    public void setMeasuredDimensionFromChildren(int i3, int i10) {
        int childCount = getChildCount();
        if (childCount == 0) {
            this.mRecyclerView.defaultOnMeasure(i3, i10);
            return;
        }
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        int i14 = Integer.MAX_VALUE;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            Rect rect = this.mRecyclerView.mTempRect;
            getDecoratedBoundsWithMargins(childAt, rect);
            int i16 = rect.left;
            if (i16 < i14) {
                i14 = i16;
            }
            int i17 = rect.right;
            if (i17 > i11) {
                i11 = i17;
            }
            int i18 = rect.top;
            if (i18 < i12) {
                i12 = i18;
            }
            int i19 = rect.bottom;
            if (i19 > i13) {
                i13 = i19;
            }
        }
        this.mRecyclerView.mTempRect.set(i14, i12, i11, i13);
        setMeasuredDimension(this.mRecyclerView.mTempRect, i3, i10);
    }

    public void setMeasurementCacheEnabled(boolean z10) {
        this.mMeasurementCacheEnabled = z10;
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.mRecyclerView = null;
            this.mChildHelper = null;
            this.mWidth = 0;
            this.mHeight = 0;
        } else {
            this.mRecyclerView = recyclerView;
            this.mChildHelper = recyclerView.mChildHelper;
            this.mWidth = recyclerView.getWidth();
            this.mHeight = recyclerView.getHeight();
        }
        this.mWidthMode = Pow2.MAX_POW2;
        this.mHeightMode = Pow2.MAX_POW2;
    }

    public boolean shouldMeasureChild(View view, int i3, int i10, C1006t0 c1006t0) {
        return (!view.isLayoutRequested() && this.mMeasurementCacheEnabled && b(view.getWidth(), i3, ((ViewGroup.MarginLayoutParams) c1006t0).width) && b(view.getHeight(), i10, ((ViewGroup.MarginLayoutParams) c1006t0).height)) ? false : true;
    }

    public boolean shouldMeasureTwice() {
        return false;
    }

    public boolean shouldReMeasureChild(View view, int i3, int i10, C1006t0 c1006t0) {
        return (this.mMeasurementCacheEnabled && b(view.getMeasuredWidth(), i3, ((ViewGroup.MarginLayoutParams) c1006t0).width) && b(view.getMeasuredHeight(), i10, ((ViewGroup.MarginLayoutParams) c1006t0).height)) ? false : true;
    }

    public abstract void smoothScrollToPosition(RecyclerView recyclerView, I0 i3, int i10);

    @SuppressLint({"UnknownNullness"})
    public void startSmoothScroll(H0 h10) {
        H0 h11 = this.mSmoothScroller;
        if (h11 != null && h10 != h11 && h11.isRunning()) {
            this.mSmoothScroller.stop();
        }
        this.mSmoothScroller = h10;
        h10.start(this.mRecyclerView, this);
    }

    public void stopIgnoringView(View view) {
        M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        childViewHolderInt.stopIgnoring();
        childViewHolderInt.resetInternal();
        childViewHolderInt.addFlags(4);
    }

    public void stopSmoothScroller() {
        H0 h10 = this.mSmoothScroller;
        if (h10 != null) {
            h10.stop();
        }
    }

    public boolean supportsPredictiveItemAnimations() {
        return false;
    }

    @SuppressLint({"UnknownNullness"})
    public void addDisappearingView(View view, int i3) {
        a(view, i3, true);
    }

    @SuppressLint({"UnknownNullness"})
    public void addView(View view, int i3) {
        a(view, i3, false);
    }

    public void onInitializeAccessibilityEvent(A0 a2, I0 i3, AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z10 = true;
        if (!recyclerView.canScrollVertically(1) && !this.mRecyclerView.canScrollVertically(-1) && !this.mRecyclerView.canScrollHorizontally(-1) && !this.mRecyclerView.canScrollHorizontally(1)) {
            z10 = false;
        }
        accessibilityEvent.setScrollable(z10);
        AbstractC0979f0 abstractC0979f0 = this.mRecyclerView.mAdapter;
        if (abstractC0979f0 != null) {
            accessibilityEvent.setItemCount(abstractC0979f0.getItemCount());
        }
    }

    public void onInitializeAccessibilityNodeInfo(A0 a2, I0 i3, o0.e eVar) {
        if (this.mRecyclerView.canScrollVertically(-1) || this.mRecyclerView.canScrollHorizontally(-1)) {
            eVar.a(8192);
            eVar.z(true);
            eVar.m(67108864, true);
        }
        if (this.mRecyclerView.canScrollVertically(1) || this.mRecyclerView.canScrollHorizontally(1)) {
            eVar.a(4096);
            eVar.z(true);
            eVar.m(67108864, true);
        }
        eVar.r(com.ugreen.unisdk.h6magic.custom.ota.e.n(getRowCountForAccessibility(a2, i3), getColumnCountForAccessibility(a2, i3), getSelectionModeForAccessibility(a2, i3), isLayoutHierarchical(a2, i3)));
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i3, int i10, Object obj) {
        onItemsUpdated(recyclerView, i3, i10);
    }

    public boolean onRequestChildFocus(RecyclerView recyclerView, I0 i3, View view, View view2) {
        return onRequestChildFocus(recyclerView, view, view2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066 A[PHI: r11
  0x0066: PHI (r11v8 int) = (r11v5 int), (r11v18 int) binds: [B:27:0x0082, B:19:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean performAccessibilityAction(A0 a2, I0 i3, int i10, Bundle bundle) {
        int paddingTop;
        int paddingLeft;
        float f10;
        if (this.mRecyclerView != null) {
            int height = getHeight();
            int width = getWidth();
            Rect rect = new Rect();
            if (this.mRecyclerView.getMatrix().isIdentity() && this.mRecyclerView.getGlobalVisibleRect(rect)) {
                height = rect.height();
                width = rect.width();
            }
            if (i10 == 4096) {
                paddingTop = this.mRecyclerView.canScrollVertically(1) ? (height - getPaddingTop()) - getPaddingBottom() : 0;
                if (this.mRecyclerView.canScrollHorizontally(1)) {
                    paddingLeft = (width - getPaddingLeft()) - getPaddingRight();
                } else {
                    paddingLeft = 0;
                }
            } else if (i10 != 8192) {
                paddingTop = 0;
                paddingLeft = 0;
            } else {
                paddingTop = this.mRecyclerView.canScrollVertically(-1) ? -((height - getPaddingTop()) - getPaddingBottom()) : 0;
                if (this.mRecyclerView.canScrollHorizontally(-1)) {
                    paddingLeft = -((width - getPaddingLeft()) - getPaddingRight());
                } else {
                    paddingLeft = 0;
                }
            }
            if (paddingTop != 0 || paddingLeft != 0) {
                if (bundle != null) {
                    f10 = bundle.getFloat("androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT", 1.0f);
                    if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
                        if (RecyclerView.sDebugAssertionsEnabled) {
                            throw new IllegalArgumentException("attempting to use ACTION_ARGUMENT_SCROLL_AMOUNT_FLOAT with a negative value (" + f10 + ")");
                        }
                    }
                } else {
                    f10 = 1.0f;
                }
                if (Float.compare(f10, Float.POSITIVE_INFINITY) != 0) {
                    if (Float.compare(1.0f, f10) != 0 && Float.compare(CropImageView.DEFAULT_ASPECT_RATIO, f10) != 0) {
                        paddingLeft = (int) (paddingLeft * f10);
                        paddingTop = (int) (paddingTop * f10);
                    }
                    this.mRecyclerView.smoothScrollBy(paddingLeft, paddingTop, null, Integer.MIN_VALUE, true);
                    return true;
                }
                RecyclerView recyclerView = this.mRecyclerView;
                AbstractC0979f0 abstractC0979f0 = recyclerView.mAdapter;
                if (abstractC0979f0 != null) {
                    if (i10 == 4096) {
                        recyclerView.smoothScrollToPosition(abstractC0979f0.getItemCount() - 1);
                        return true;
                    }
                    if (i10 != 8192) {
                        return true;
                    }
                    recyclerView.smoothScrollToPosition(0);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean performAccessibilityActionForItem(View view, int i3, Bundle bundle) {
        RecyclerView recyclerView = this.mRecyclerView;
        return performAccessibilityActionForItem(recyclerView.mRecycler, recyclerView.mState, view, i3, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int getChildMeasureSpec(int i3, int i10, int i11, int i12, boolean z10) {
        int iMax = Math.max(0, i3 - i11);
        if (z10) {
            if (i12 >= 0) {
                i10 = 1073741824;
            } else if (i12 != -1 || (i10 != Integer.MIN_VALUE && (i10 == 0 || i10 != 1073741824))) {
                i10 = 0;
                i12 = 0;
            } else {
                i12 = iMax;
            }
        } else if (i12 >= 0) {
            i10 = 1073741824;
        } else if (i12 == -1) {
            i12 = iMax;
        } else if (i12 != -2) {
            i10 = 0;
            i12 = 0;
        } else if (i10 == Integer.MIN_VALUE || i10 == 1073741824) {
            i12 = iMax;
            i10 = Integer.MIN_VALUE;
        } else {
            i12 = iMax;
            i10 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i12, i10);
    }

    @SuppressLint({"UnknownNullness"})
    public C1006t0 generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C1006t0(context, attributeSet);
    }

    public void onInitializeAccessibilityNodeInfoForItem(A0 a2, I0 i3, View view, o0.e eVar) {
        eVar.s(we.h.a(canScrollVertically() ? getPosition(view) : 0, 1, canScrollHorizontally() ? getPosition(view) : 0, 1, false));
    }

    public void setMeasuredDimension(int i3, int i10) {
        this.mRecyclerView.setMeasuredDimension(i3, i10);
    }

    public void attachView(View view, int i3) {
        attachView(view, i3, (C1006t0) view.getLayoutParams());
    }

    public void attachView(View view) {
        attachView(view, -1);
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
    }

    public void onItemsChanged(RecyclerView recyclerView) {
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    public void onScrollStateChanged(int i3) {
    }

    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z10) {
        return requestChildRectangleOnScreen(recyclerView, view, rect, z10, false);
    }

    public void collectInitialPrefetchPositions(int i3, InterfaceC1001q0 interfaceC1001q0) {
    }

    public void onAdapterChanged(AbstractC0979f0 abstractC0979f0, AbstractC0979f0 abstractC0979f1) {
    }

    public void onItemsAdded(RecyclerView recyclerView, int i3, int i10) {
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i3, int i10) {
    }

    public void collectAdjacentPrefetchPositions(int i3, int i10, I0 i11, InterfaceC1001q0 interfaceC1001q0) {
    }

    public void onItemsMoved(RecyclerView recyclerView, int i3, int i10, int i11) {
    }
}
