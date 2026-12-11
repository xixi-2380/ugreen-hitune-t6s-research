package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.jieli.jl_rcsp.constant.WatchError;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends AbstractC1004s0 implements G0 {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final O mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final P mLayoutChunkResult;
    private Q mLayoutState;
    int mOrientation;
    AbstractC0969a0 mOrientationHelper;
    T mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    public LinearLayoutManager() {
        this(1, false);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public void calculateExtraLayoutSpace(I0 i3, int[] iArr) {
        int i10;
        int extraLayoutSpace = getExtraLayoutSpace(i3);
        if (this.mLayoutState.f13381f == -1) {
            i10 = 0;
        } else {
            i10 = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i10;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public void collectAdjacentPrefetchPositions(int i3, int i10, I0 i11, InterfaceC1001q0 interfaceC1001q0) {
        if (this.mOrientation != 0) {
            i3 = i10;
        }
        if (getChildCount() == 0 || i3 == 0) {
            return;
        }
        ensureLayoutState();
        o(i3 > 0 ? 1 : -1, Math.abs(i3), true, i11);
        collectPrefetchPositionsForLayoutState(i11, this.mLayoutState, interfaceC1001q0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public void collectInitialPrefetchPositions(int i3, InterfaceC1001q0 interfaceC1001q0) {
        boolean z10;
        int i10;
        T t3 = this.mPendingSavedState;
        if (t3 == null || (i10 = t3.f13413a) < 0) {
            n();
            z10 = this.mShouldReverseLayout;
            i10 = this.mPendingScrollPosition;
            if (i10 == -1) {
                i10 = z10 ? i3 - 1 : 0;
            }
        } else {
            z10 = t3.c;
        }
        int i11 = z10 ? -1 : 1;
        for (int i12 = 0; i12 < this.mInitialPrefetchItemCount && i10 >= 0 && i10 < i3; i12++) {
            ((A) interfaceC1001q0).a(i10, 0);
            i10 += i11;
        }
    }

    public void collectPrefetchPositionsForLayoutState(I0 i3, Q q3, InterfaceC1001q0 interfaceC1001q0) {
        int i10 = q3.f13379d;
        if (i10 < 0 || i10 >= i3.b()) {
            return;
        }
        ((A) interfaceC1001q0).a(i10, Math.max(0, q3.f13382g));
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollExtent(I0 i3) {
        return d(i3);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollOffset(I0 i3) {
        return e(i3);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollRange(I0 i3) {
        return f(i3);
    }

    @Override // androidx.recyclerview.widget.G0
    @SuppressLint({"UnknownNullness"})
    public PointF computeScrollVectorForPosition(int i3) {
        if (getChildCount() == 0) {
            return null;
        }
        int i10 = (i3 < getPosition(getChildAt(0))) != this.mShouldReverseLayout ? -1 : 1;
        return this.mOrientation == 0 ? new PointF(i10, CropImageView.DEFAULT_ASPECT_RATIO) : new PointF(CropImageView.DEFAULT_ASPECT_RATIO, i10);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollExtent(I0 i3) {
        return d(i3);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollOffset(I0 i3) {
        return e(i3);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollRange(I0 i3) {
        return f(i3);
    }

    public int convertFocusDirectionToLayoutDirection(int i3) {
        if (i3 == 1) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i3 == 2) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i3 == 17) {
            return this.mOrientation == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i3 == 33) {
            return this.mOrientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i3 != 66) {
            return (i3 == 130 && this.mOrientation == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.mOrientation == 0 ? 1 : Integer.MIN_VALUE;
    }

    public Q createLayoutState() {
        Q q3 = new Q();
        q3.f13377a = true;
        q3.f13383h = 0;
        q3.f13384i = 0;
        q3.k = null;
        return q3;
    }

    public final int d(I0 i3) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return AbstractC0974d.f(i3, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public final int e(I0 i3) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return AbstractC0974d.g(i3, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    public final int f(I0 i3) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return AbstractC0974d.h(i3, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public int fill(A0 a2, Q q3, I0 i3, boolean z10) {
        int i10;
        int i11 = q3.c;
        int i12 = q3.f13382g;
        if (i12 != Integer.MIN_VALUE) {
            if (i11 < 0) {
                q3.f13382g = i12 + i11;
            }
            l(a2, q3);
        }
        int i13 = q3.c + q3.f13383h;
        P p3 = this.mLayoutChunkResult;
        while (true) {
            if ((!q3.f13385l && i13 <= 0) || (i10 = q3.f13379d) < 0 || i10 >= i3.b()) {
                break;
            }
            p3.f13372a = 0;
            p3.f13373b = false;
            p3.c = false;
            p3.f13374d = false;
            layoutChunk(a2, i3, q3, p3);
            if (!p3.f13373b) {
                int i14 = q3.f13378b;
                int i15 = p3.f13372a;
                q3.f13378b = (q3.f13381f * i15) + i14;
                if (!p3.c || q3.k != null || !i3.f13318g) {
                    q3.c -= i15;
                    i13 -= i15;
                }
                int i16 = q3.f13382g;
                if (i16 != Integer.MIN_VALUE) {
                    int i17 = i16 + i15;
                    q3.f13382g = i17;
                    int i18 = q3.c;
                    if (i18 < 0) {
                        q3.f13382g = i17 + i18;
                    }
                    l(a2, q3);
                }
                if (z10 && p3.f13374d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i11 - q3.c;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public View findFirstVisibleChildClosestToEnd(boolean z10, boolean z11) {
        return this.mShouldReverseLayout ? findOneVisibleChild(0, getChildCount(), z10, z11) : findOneVisibleChild(getChildCount() - 1, -1, z10, z11);
    }

    public View findFirstVisibleChildClosestToStart(boolean z10, boolean z11) {
        return this.mShouldReverseLayout ? findOneVisibleChild(getChildCount() - 1, -1, z10, z11) : findOneVisibleChild(0, getChildCount(), z10, z11);
    }

    public int findFirstVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public View findOnePartiallyOrCompletelyInvisibleChild(int i3, int i10) {
        int i11;
        int i12;
        ensureLayoutState();
        if (i10 <= i3 && i10 >= i3) {
            return getChildAt(i3);
        }
        if (this.mOrientationHelper.e(getChildAt(i3)) < this.mOrientationHelper.k()) {
            i11 = WatchError.ERR_FAT_NO_FILE;
            i12 = 16388;
        } else {
            i11 = 4161;
            i12 = 4097;
        }
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.a(i3, i10, i11, i12) : this.mVerticalBoundCheck.a(i3, i10, i11, i12);
    }

    public View findOneVisibleChild(int i3, int i10, boolean z10, boolean z11) {
        ensureLayoutState();
        int i11 = z10 ? 24579 : 320;
        int i12 = z11 ? 320 : 0;
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.a(i3, i10, i11, i12) : this.mVerticalBoundCheck.a(i3, i10, i11, i12);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    public View findReferenceChild(A0 a2, I0 i3, boolean z10, boolean z11) {
        int i10;
        int childCount;
        int i11;
        ensureLayoutState();
        int childCount2 = getChildCount();
        if (z11) {
            childCount = getChildCount() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = childCount2;
            childCount = 0;
            i11 = 1;
        }
        int iB = i3.b();
        int iK = this.mOrientationHelper.k();
        int iG = this.mOrientationHelper.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (childCount != i10) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            int iE = this.mOrientationHelper.e(childAt);
            int iB2 = this.mOrientationHelper.b(childAt);
            if (position >= 0 && position < iB) {
                if (!((C1006t0) childAt.getLayoutParams()).f13536a.isRemoved()) {
                    boolean z12 = iB2 <= iK && iE < iK;
                    boolean z13 = iE >= iG && iB2 > iG;
                    if (!z12 && !z13) {
                        return childAt;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = childAt;
                        } else if (view == null) {
                            view = childAt;
                        }
                    } else if (z12) {
                        view2 = childAt;
                    } else if (view == null) {
                        view = childAt;
                    }
                } else if (view3 == null) {
                    view3 = childAt;
                }
            }
            childCount += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public View findViewByPosition(int i3) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i3 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i3) {
                return childAt;
            }
        }
        return super.findViewByPosition(i3);
    }

    public final int g(int i3, A0 a2, I0 i10, boolean z10) {
        int iG;
        int iG2 = this.mOrientationHelper.g() - i3;
        if (iG2 <= 0) {
            return 0;
        }
        int i11 = -scrollBy(-iG2, a2, i10);
        int i12 = i3 + i11;
        if (!z10 || (iG = this.mOrientationHelper.g() - i12) <= 0) {
            return i11;
        }
        this.mOrientationHelper.o(iG);
        return iG + i11;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public C1006t0 generateDefaultLayoutParams() {
        return new C1006t0(-2, -2);
    }

    @Deprecated
    public int getExtraLayoutSpace(I0 i3) {
        if (i3.f13313a != -1) {
            return this.mOrientationHelper.l();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    public final int h(int i3, A0 a2, I0 i10, boolean z10) {
        int iK;
        int iK2 = i3 - this.mOrientationHelper.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i11 = -scrollBy(iK2, a2, i10);
        int i12 = i3 + i11;
        if (!z10 || (iK = i12 - this.mOrientationHelper.k()) <= 0) {
            return i11;
        }
        this.mOrientationHelper.o(-iK);
        return i11 - iK;
    }

    public final View i() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public boolean isLayoutReversed() {
        return this.mReverseLayout;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    public final View j() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    public final void k() {
        Log.d(TAG, "internal representation of views on the screen");
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            Log.d(TAG, "item " + getPosition(childAt) + ", coord:" + this.mOrientationHelper.e(childAt));
        }
        Log.d(TAG, "==============");
    }

    public final void l(A0 a2, Q q3) {
        if (!q3.f13377a || q3.f13385l) {
            return;
        }
        int i3 = q3.f13382g;
        int i10 = q3.f13384i;
        if (q3.f13381f == -1) {
            int childCount = getChildCount();
            if (i3 < 0) {
                return;
            }
            int iF = (this.mOrientationHelper.f() - i3) + i10;
            if (this.mShouldReverseLayout) {
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    if (this.mOrientationHelper.e(childAt) < iF || this.mOrientationHelper.n(childAt) < iF) {
                        m(a2, 0, i11);
                        return;
                    }
                }
                return;
            }
            int i12 = childCount - 1;
            for (int i13 = i12; i13 >= 0; i13--) {
                View childAt2 = getChildAt(i13);
                if (this.mOrientationHelper.e(childAt2) < iF || this.mOrientationHelper.n(childAt2) < iF) {
                    m(a2, i12, i13);
                    return;
                }
            }
            return;
        }
        if (i3 < 0) {
            return;
        }
        int i14 = i3 - i10;
        int childCount2 = getChildCount();
        if (!this.mShouldReverseLayout) {
            for (int i15 = 0; i15 < childCount2; i15++) {
                View childAt3 = getChildAt(i15);
                if (this.mOrientationHelper.b(childAt3) > i14 || this.mOrientationHelper.m(childAt3) > i14) {
                    m(a2, 0, i15);
                    return;
                }
            }
            return;
        }
        int i16 = childCount2 - 1;
        for (int i17 = i16; i17 >= 0; i17--) {
            View childAt4 = getChildAt(i17);
            if (this.mOrientationHelper.b(childAt4) > i14 || this.mOrientationHelper.m(childAt4) > i14) {
                m(a2, i16, i17);
                return;
            }
        }
    }

    public void layoutChunk(A0 a2, I0 i3, Q q3, P p3) {
        int iD;
        int i10;
        int i11;
        int i12;
        int paddingLeft;
        int iD2;
        int i13;
        int i14;
        View viewB = q3.b(a2);
        if (viewB == null) {
            p3.f13373b = true;
            return;
        }
        C1006t0 c1006t0 = (C1006t0) viewB.getLayoutParams();
        if (q3.k == null) {
            if (this.mShouldReverseLayout == (q3.f13381f == -1)) {
                addView(viewB);
            } else {
                addView(viewB, 0);
            }
        } else {
            if (this.mShouldReverseLayout == (q3.f13381f == -1)) {
                addDisappearingView(viewB);
            } else {
                addDisappearingView(viewB, 0);
            }
        }
        measureChildWithMargins(viewB, 0, 0);
        p3.f13372a = this.mOrientationHelper.c(viewB);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                iD2 = getWidth() - getPaddingRight();
                paddingLeft = iD2 - this.mOrientationHelper.d(viewB);
            } else {
                paddingLeft = getPaddingLeft();
                iD2 = this.mOrientationHelper.d(viewB) + paddingLeft;
            }
            if (q3.f13381f == -1) {
                i14 = q3.f13378b;
                i13 = i14 - p3.f13372a;
            } else {
                i13 = q3.f13378b;
                i14 = p3.f13372a + i13;
            }
            int i15 = paddingLeft;
            i12 = i13;
            i11 = i15;
            iD = i14;
            i10 = iD2;
        } else {
            int paddingTop = getPaddingTop();
            iD = this.mOrientationHelper.d(viewB) + paddingTop;
            if (q3.f13381f == -1) {
                int i16 = q3.f13378b;
                i11 = i16 - p3.f13372a;
                i10 = i16;
            } else {
                int i17 = q3.f13378b;
                i10 = p3.f13372a + i17;
                i11 = i17;
            }
            i12 = paddingTop;
        }
        layoutDecoratedWithMargins(viewB, i11, i12, i10, iD);
        if (c1006t0.f13536a.isRemoved() || c1006t0.f13536a.isUpdated()) {
            p3.c = true;
        }
        p3.f13374d = viewB.hasFocusable();
    }

    public final void m(A0 a2, int i3, int i10) {
        if (i3 == i10) {
            return;
        }
        if (i10 <= i3) {
            while (i3 > i10) {
                removeAndRecycleViewAt(i3, a2);
                i3--;
            }
        } else {
            for (int i11 = i10 - 1; i11 >= i3; i11--) {
                removeAndRecycleViewAt(i11, a2);
            }
        }
    }

    public final void n() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    public final void o(int i3, int i10, boolean z10, I0 i11) {
        int iK;
        this.mLayoutState.f13385l = resolveIsInfinite();
        this.mLayoutState.f13381f = i3;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(i11, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]);
        int iMax2 = Math.max(0, this.mReusableIntPair[1]);
        boolean z11 = i3 == 1;
        Q q3 = this.mLayoutState;
        int i12 = z11 ? iMax2 : iMax;
        q3.f13383h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        q3.f13384i = iMax;
        if (z11) {
            q3.f13383h = this.mOrientationHelper.h() + i12;
            View viewI = i();
            Q q6 = this.mLayoutState;
            q6.f13380e = this.mShouldReverseLayout ? -1 : 1;
            int position = getPosition(viewI);
            Q q10 = this.mLayoutState;
            q6.f13379d = position + q10.f13380e;
            q10.f13378b = this.mOrientationHelper.b(viewI);
            iK = this.mOrientationHelper.b(viewI) - this.mOrientationHelper.g();
        } else {
            View viewJ = j();
            Q q11 = this.mLayoutState;
            q11.f13383h = this.mOrientationHelper.k() + q11.f13383h;
            Q q12 = this.mLayoutState;
            q12.f13380e = this.mShouldReverseLayout ? 1 : -1;
            int position2 = getPosition(viewJ);
            Q q13 = this.mLayoutState;
            q12.f13379d = position2 + q13.f13380e;
            q13.f13378b = this.mOrientationHelper.e(viewJ);
            iK = (-this.mOrientationHelper.e(viewJ)) + this.mOrientationHelper.k();
        }
        Q q14 = this.mLayoutState;
        q14.c = i10;
        if (z10) {
            q14.c = i10 - iK;
        }
        q14.f13382g = iK;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public void onDetachedFromWindow(RecyclerView recyclerView, A0 a2) {
        onDetachedFromWindow(recyclerView);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(a2);
            a2.f13264a.clear();
            a2.g();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public View onFocusSearchFailed(View view, int i3, A0 a2, I0 i10) {
        int iConvertFocusDirectionToLayoutDirection;
        View viewFindOnePartiallyOrCompletelyInvisibleChild;
        n();
        if (getChildCount() != 0 && (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i3)) != Integer.MIN_VALUE) {
            ensureLayoutState();
            o(iConvertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.l() * MAX_SCROLL_FACTOR), false, i10);
            Q q3 = this.mLayoutState;
            q3.f13382g = Integer.MIN_VALUE;
            q3.f13377a = false;
            fill(a2, q3, i10, true);
            if (iConvertFocusDirectionToLayoutDirection == -1) {
                viewFindOnePartiallyOrCompletelyInvisibleChild = this.mShouldReverseLayout ? findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1) : findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
            } else {
                viewFindOnePartiallyOrCompletelyInvisibleChild = this.mShouldReverseLayout ? findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount()) : findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
            }
            View viewJ = iConvertFocusDirectionToLayoutDirection == -1 ? j() : i();
            if (!viewJ.hasFocusable()) {
                return viewFindOnePartiallyOrCompletelyInvisibleChild;
            }
            if (viewFindOnePartiallyOrCompletelyInvisibleChild != null) {
                return viewJ;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public void onInitializeAccessibilityNodeInfo(A0 a2, I0 i3, o0.e eVar) {
        super.onInitializeAccessibilityNodeInfo(a2, i3, eVar);
        AbstractC0979f0 abstractC0979f0 = this.mRecyclerView.mAdapter;
        if (abstractC0979f0 == null || abstractC0979f0.getItemCount() <= 0) {
            return;
        }
        eVar.b(o0.d.f36218p);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:118:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:120:0x0201  */
    /* JADX WARN: Code duplicated, block: B:122:0x0208  */
    /* JADX WARN: Code duplicated, block: B:123:0x020e  */
    /* JADX WARN: Code duplicated, block: B:87:0x017e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0184  */
    /* JADX WARN: Code duplicated, block: B:96:0x01af  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b6  */
    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public void onLayoutChildren(A0 a2, I0 i3) {
        int iB;
        View focusedChild;
        boolean z10;
        boolean z11;
        View viewFindReferenceChild;
        int iE;
        int iB2;
        int iK;
        int iG;
        boolean z12;
        boolean z13;
        C1006t0 c1006t0;
        int i10;
        int iE2;
        int i11;
        int i12;
        int i13;
        int i14;
        int iG2;
        int i15;
        View viewFindViewByPosition;
        int iE3;
        int iG3;
        int i16;
        int i17 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && i3.b() == 0) {
            removeAndRecycleAllViews(a2);
            return;
        }
        T t3 = this.mPendingSavedState;
        if (t3 != null && (i16 = t3.f13413a) >= 0) {
            this.mPendingScrollPosition = i16;
        }
        ensureLayoutState();
        this.mLayoutState.f13377a = false;
        n();
        View focusedChild2 = getFocusedChild();
        O o3 = this.mAnchorInfo;
        if (!o3.f13369e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            o3.d();
            O o5 = this.mAnchorInfo;
            o5.f13368d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            if (i3.f13318g || (i10 = this.mPendingScrollPosition) == -1) {
                if (getChildCount() != 0) {
                    focusedChild = getFocusedChild();
                    if (focusedChild != null) {
                        c1006t0 = (C1006t0) focusedChild.getLayoutParams();
                        if (!c1006t0.f13536a.isRemoved() || c1006t0.f13536a.getLayoutPosition() < 0 || c1006t0.f13536a.getLayoutPosition() >= i3.b()) {
                            z10 = this.mLastStackFromEnd;
                            z11 = this.mStackFromEnd;
                            if (z10 == z11 || (viewFindReferenceChild = findReferenceChild(a2, i3, o5.f13368d, z11)) == null) {
                                o5.a();
                                if (this.mStackFromEnd) {
                                    iB = i3.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                o5.f13367b = iB;
                            } else {
                                o5.b(getPosition(viewFindReferenceChild), viewFindReferenceChild);
                                if (!i3.f13318g && supportsPredictiveItemAnimations()) {
                                    iE = this.mOrientationHelper.e(viewFindReferenceChild);
                                    iB2 = this.mOrientationHelper.b(viewFindReferenceChild);
                                    iK = this.mOrientationHelper.k();
                                    iG = this.mOrientationHelper.g();
                                    if (iB2 <= iK || iE >= iK) {
                                        z12 = false;
                                    } else {
                                        z12 = true;
                                    }
                                    if (iE >= iG || iB2 <= iG) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    if (z12 || z13) {
                                        if (o5.f13368d) {
                                            iK = iG;
                                        }
                                        o5.c = iK;
                                    }
                                }
                            }
                        } else {
                            o5.c(getPosition(focusedChild), focusedChild);
                        }
                    } else {
                        z10 = this.mLastStackFromEnd;
                        z11 = this.mStackFromEnd;
                        if (z10 == z11) {
                            o5.a();
                            if (this.mStackFromEnd) {
                                iB = i3.b() - 1;
                            } else {
                                iB = 0;
                            }
                            o5.f13367b = iB;
                        } else {
                            o5.b(getPosition(viewFindReferenceChild), viewFindReferenceChild);
                            if (!i3.f13318g) {
                                iE = this.mOrientationHelper.e(viewFindReferenceChild);
                                iB2 = this.mOrientationHelper.b(viewFindReferenceChild);
                                iK = this.mOrientationHelper.k();
                                iG = this.mOrientationHelper.g();
                                if (iB2 <= iK) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (iE >= iG) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z12) {
                                    if (o5.f13368d) {
                                        iK = iG;
                                    }
                                    o5.c = iK;
                                } else {
                                    if (o5.f13368d) {
                                        iK = iG;
                                    }
                                    o5.c = iK;
                                }
                            }
                        }
                    }
                } else {
                    o5.a();
                    if (this.mStackFromEnd) {
                        iB = i3.b() - 1;
                    } else {
                        iB = 0;
                    }
                    o5.f13367b = iB;
                }
            } else if (i10 < 0 || i10 >= i3.b()) {
                this.mPendingScrollPosition = -1;
                this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
                if (getChildCount() != 0) {
                    focusedChild = getFocusedChild();
                    if (focusedChild != null) {
                        c1006t0 = (C1006t0) focusedChild.getLayoutParams();
                        if (c1006t0.f13536a.isRemoved()) {
                            z10 = this.mLastStackFromEnd;
                            z11 = this.mStackFromEnd;
                            if (z10 == z11) {
                                o5.a();
                                if (this.mStackFromEnd) {
                                    iB = i3.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                o5.f13367b = iB;
                            } else {
                                o5.b(getPosition(viewFindReferenceChild), viewFindReferenceChild);
                                if (!i3.f13318g) {
                                    iE = this.mOrientationHelper.e(viewFindReferenceChild);
                                    iB2 = this.mOrientationHelper.b(viewFindReferenceChild);
                                    iK = this.mOrientationHelper.k();
                                    iG = this.mOrientationHelper.g();
                                    if (iB2 <= iK) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (iE >= iG) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        if (o5.f13368d) {
                                            iK = iG;
                                        }
                                        o5.c = iK;
                                    } else {
                                        if (o5.f13368d) {
                                            iK = iG;
                                        }
                                        o5.c = iK;
                                    }
                                }
                            }
                        } else {
                            z10 = this.mLastStackFromEnd;
                            z11 = this.mStackFromEnd;
                            if (z10 == z11) {
                                o5.a();
                                if (this.mStackFromEnd) {
                                    iB = i3.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                o5.f13367b = iB;
                            } else {
                                o5.b(getPosition(viewFindReferenceChild), viewFindReferenceChild);
                                if (!i3.f13318g) {
                                    iE = this.mOrientationHelper.e(viewFindReferenceChild);
                                    iB2 = this.mOrientationHelper.b(viewFindReferenceChild);
                                    iK = this.mOrientationHelper.k();
                                    iG = this.mOrientationHelper.g();
                                    if (iB2 <= iK) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (iE >= iG) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        if (o5.f13368d) {
                                            iK = iG;
                                        }
                                        o5.c = iK;
                                    } else {
                                        if (o5.f13368d) {
                                            iK = iG;
                                        }
                                        o5.c = iK;
                                    }
                                }
                            }
                        }
                    } else {
                        z10 = this.mLastStackFromEnd;
                        z11 = this.mStackFromEnd;
                        if (z10 == z11) {
                            o5.a();
                            if (this.mStackFromEnd) {
                                iB = i3.b() - 1;
                            } else {
                                iB = 0;
                            }
                            o5.f13367b = iB;
                        } else {
                            o5.b(getPosition(viewFindReferenceChild), viewFindReferenceChild);
                            if (!i3.f13318g) {
                                iE = this.mOrientationHelper.e(viewFindReferenceChild);
                                iB2 = this.mOrientationHelper.b(viewFindReferenceChild);
                                iK = this.mOrientationHelper.k();
                                iG = this.mOrientationHelper.g();
                                if (iB2 <= iK) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (iE >= iG) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z12) {
                                    if (o5.f13368d) {
                                        iK = iG;
                                    }
                                    o5.c = iK;
                                } else {
                                    if (o5.f13368d) {
                                        iK = iG;
                                    }
                                    o5.c = iK;
                                }
                            }
                        }
                    }
                } else {
                    o5.a();
                    if (this.mStackFromEnd) {
                        iB = i3.b() - 1;
                    } else {
                        iB = 0;
                    }
                    o5.f13367b = iB;
                }
            } else {
                int i18 = this.mPendingScrollPosition;
                o5.f13367b = i18;
                T t8 = this.mPendingSavedState;
                if (t8 != null && t8.f13413a >= 0) {
                    boolean z14 = t8.c;
                    o5.f13368d = z14;
                    if (z14) {
                        o5.c = this.mOrientationHelper.g() - this.mPendingSavedState.f13414b;
                    } else {
                        o5.c = this.mOrientationHelper.k() + this.mPendingSavedState.f13414b;
                    }
                } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                    View viewFindViewByPosition2 = findViewByPosition(i18);
                    if (viewFindViewByPosition2 == null) {
                        if (getChildCount() > 0) {
                            o5.f13368d = (this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout;
                        }
                        o5.a();
                    } else if (this.mOrientationHelper.c(viewFindViewByPosition2) > this.mOrientationHelper.l()) {
                        o5.a();
                    } else if (this.mOrientationHelper.e(viewFindViewByPosition2) - this.mOrientationHelper.k() < 0) {
                        o5.c = this.mOrientationHelper.k();
                        o5.f13368d = false;
                    } else if (this.mOrientationHelper.g() - this.mOrientationHelper.b(viewFindViewByPosition2) < 0) {
                        o5.c = this.mOrientationHelper.g();
                        o5.f13368d = true;
                    } else {
                        if (o5.f13368d) {
                            int iB3 = this.mOrientationHelper.b(viewFindViewByPosition2);
                            AbstractC0969a0 abstractC0969a0 = this.mOrientationHelper;
                            iE2 = (Integer.MIN_VALUE == abstractC0969a0.f13445b ? 0 : abstractC0969a0.l() - abstractC0969a0.f13445b) + iB3;
                        } else {
                            iE2 = this.mOrientationHelper.e(viewFindViewByPosition2);
                        }
                        o5.c = iE2;
                    }
                } else {
                    boolean z15 = this.mShouldReverseLayout;
                    o5.f13368d = z15;
                    if (z15) {
                        o5.c = this.mOrientationHelper.g() - this.mPendingScrollPositionOffset;
                    } else {
                        o5.c = this.mOrientationHelper.k() + this.mPendingScrollPositionOffset;
                    }
                }
            }
            this.mAnchorInfo.f13369e = true;
        } else if (focusedChild2 != null && (this.mOrientationHelper.e(focusedChild2) >= this.mOrientationHelper.g() || this.mOrientationHelper.b(focusedChild2) <= this.mOrientationHelper.k())) {
            this.mAnchorInfo.c(getPosition(focusedChild2), focusedChild2);
        }
        Q q3 = this.mLayoutState;
        q3.f13381f = q3.j >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(i3, iArr);
        int iK2 = this.mOrientationHelper.k() + Math.max(0, this.mReusableIntPair[0]);
        int iH = this.mOrientationHelper.h() + Math.max(0, this.mReusableIntPair[1]);
        if (i3.f13318g && (i15 = this.mPendingScrollPosition) != -1 && this.mPendingScrollPositionOffset != Integer.MIN_VALUE && (viewFindViewByPosition = findViewByPosition(i15)) != null) {
            if (this.mShouldReverseLayout) {
                iG3 = this.mOrientationHelper.g() - this.mOrientationHelper.b(viewFindViewByPosition);
                iE3 = this.mPendingScrollPositionOffset;
            } else {
                iE3 = this.mOrientationHelper.e(viewFindViewByPosition) - this.mOrientationHelper.k();
                iG3 = this.mPendingScrollPositionOffset;
            }
            int i19 = iG3 - iE3;
            if (i19 > 0) {
                iK2 += i19;
            } else {
                iH -= i19;
            }
        }
        O o8 = this.mAnchorInfo;
        if (!o8.f13368d ? !this.mShouldReverseLayout : this.mShouldReverseLayout) {
            i17 = 1;
        }
        onAnchorReady(a2, i3, o8, i17);
        detachAndScrapAttachedViews(a2);
        this.mLayoutState.f13385l = resolveIsInfinite();
        this.mLayoutState.getClass();
        this.mLayoutState.f13384i = 0;
        O o10 = this.mAnchorInfo;
        if (o10.f13368d) {
            q(o10.f13367b, o10.c);
            Q q6 = this.mLayoutState;
            q6.f13383h = iK2;
            fill(a2, q6, i3, false);
            Q q10 = this.mLayoutState;
            i12 = q10.f13378b;
            int i20 = q10.f13379d;
            int i21 = q10.c;
            if (i21 > 0) {
                iH += i21;
            }
            O o11 = this.mAnchorInfo;
            p(o11.f13367b, o11.c);
            Q q11 = this.mLayoutState;
            q11.f13383h = iH;
            q11.f13379d += q11.f13380e;
            fill(a2, q11, i3, false);
            Q q12 = this.mLayoutState;
            i11 = q12.f13378b;
            int i22 = q12.c;
            if (i22 > 0) {
                q(i20, i12);
                Q q13 = this.mLayoutState;
                q13.f13383h = i22;
                fill(a2, q13, i3, false);
                i12 = this.mLayoutState.f13378b;
            }
        } else {
            p(o10.f13367b, o10.c);
            Q q14 = this.mLayoutState;
            q14.f13383h = iH;
            fill(a2, q14, i3, false);
            Q q15 = this.mLayoutState;
            i11 = q15.f13378b;
            int i23 = q15.f13379d;
            int i24 = q15.c;
            if (i24 > 0) {
                iK2 += i24;
            }
            O o12 = this.mAnchorInfo;
            q(o12.f13367b, o12.c);
            Q q16 = this.mLayoutState;
            q16.f13383h = iK2;
            q16.f13379d += q16.f13380e;
            fill(a2, q16, i3, false);
            Q q17 = this.mLayoutState;
            int i25 = q17.f13378b;
            int i26 = q17.c;
            if (i26 > 0) {
                p(i23, i11);
                Q q18 = this.mLayoutState;
                q18.f13383h = i26;
                fill(a2, q18, i3, false);
                i11 = this.mLayoutState.f13378b;
            }
            i12 = i25;
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int iG4 = g(i11, a2, i3, true);
                i13 = i12 + iG4;
                i14 = i11 + iG4;
                iG2 = h(i13, a2, i3, false);
            } else {
                int iH2 = h(i12, a2, i3, true);
                i13 = i12 + iH2;
                i14 = i11 + iH2;
                iG2 = g(i14, a2, i3, false);
            }
            i12 = i13 + iG2;
            i11 = i14 + iG2;
        }
        if (i3.k && getChildCount() != 0 && !i3.f13318g && supportsPredictiveItemAnimations()) {
            List list = a2.f13266d;
            int size = list.size();
            int position = getPosition(getChildAt(0));
            int iC = 0;
            int iC2 = 0;
            for (int i27 = 0; i27 < size; i27++) {
                M0 m2 = (M0) list.get(i27);
                if (!m2.isRemoved()) {
                    if ((m2.getLayoutPosition() < position) != this.mShouldReverseLayout) {
                        iC += this.mOrientationHelper.c(m2.itemView);
                    } else {
                        iC2 += this.mOrientationHelper.c(m2.itemView);
                    }
                }
            }
            this.mLayoutState.k = list;
            if (iC > 0) {
                q(getPosition(j()), i12);
                Q q19 = this.mLayoutState;
                q19.f13383h = iC;
                q19.c = 0;
                q19.a(null);
                fill(a2, this.mLayoutState, i3, false);
            }
            if (iC2 > 0) {
                p(getPosition(i()), i11);
                Q q20 = this.mLayoutState;
                q20.f13383h = iC2;
                q20.c = 0;
                q20.a(null);
                fill(a2, this.mLayoutState, i3, false);
            }
            this.mLayoutState.k = null;
        }
        if (i3.f13318g) {
            this.mAnchorInfo.d();
        } else {
            AbstractC0969a0 abstractC0969a1 = this.mOrientationHelper;
            abstractC0969a1.f13445b = abstractC0969a1.l();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public void onLayoutCompleted(I0 i3) {
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.d();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof T) {
            T t3 = (T) parcelable;
            this.mPendingSavedState = t3;
            if (this.mPendingScrollPosition != -1) {
                t3.f13413a = -1;
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public Parcelable onSaveInstanceState() {
        T t3 = this.mPendingSavedState;
        if (t3 != null) {
            T t8 = new T();
            t8.f13413a = t3.f13413a;
            t8.f13414b = t3.f13414b;
            t8.c = t3.c;
            return t8;
        }
        T t10 = new T();
        if (getChildCount() <= 0) {
            t10.f13413a = -1;
            return t10;
        }
        ensureLayoutState();
        boolean z10 = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
        t10.c = z10;
        if (z10) {
            View viewI = i();
            t10.f13414b = this.mOrientationHelper.g() - this.mOrientationHelper.b(viewI);
            t10.f13413a = getPosition(viewI);
            return t10;
        }
        View viewJ = j();
        t10.f13413a = getPosition(viewJ);
        t10.f13414b = this.mOrientationHelper.e(viewJ) - this.mOrientationHelper.k();
        return t10;
    }

    public final void p(int i3, int i10) {
        this.mLayoutState.c = this.mOrientationHelper.g() - i10;
        Q q3 = this.mLayoutState;
        q3.f13380e = this.mShouldReverseLayout ? -1 : 1;
        q3.f13379d = i3;
        q3.f13381f = 1;
        q3.f13378b = i10;
        q3.f13382g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public boolean performAccessibilityAction(int i3, Bundle bundle) {
        int iMin;
        if (super.performAccessibilityAction(i3, bundle)) {
            return true;
        }
        if (i3 == 16908343 && bundle != null) {
            if (this.mOrientation == 1) {
                int i10 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                if (i10 < 0) {
                    return false;
                }
                RecyclerView recyclerView = this.mRecyclerView;
                iMin = Math.min(i10, getRowCountForAccessibility(recyclerView.mRecycler, recyclerView.mState) - 1);
            } else {
                int i11 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i11 < 0) {
                    return false;
                }
                RecyclerView recyclerView2 = this.mRecyclerView;
                iMin = Math.min(i11, getColumnCountForAccessibility(recyclerView2.mRecycler, recyclerView2.mState) - 1);
            }
            if (iMin >= 0) {
                scrollToPositionWithOffset(iMin, 0);
                return true;
            }
        }
        return false;
    }

    public void prepareForDrop(View view, View view2, int i3, int i10) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        n();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        byte b10 = position < position2 ? (byte) 1 : (byte) -1;
        if (this.mShouldReverseLayout) {
            if (b10 == 1) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.g() - (this.mOrientationHelper.c(view) + this.mOrientationHelper.e(view2)));
                return;
            } else {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.g() - this.mOrientationHelper.b(view2));
                return;
            }
        }
        if (b10 == -1) {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.e(view2));
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.b(view2) - this.mOrientationHelper.c(view));
        }
    }

    public final void q(int i3, int i10) {
        this.mLayoutState.c = i10 - this.mOrientationHelper.k();
        Q q3 = this.mLayoutState;
        q3.f13379d = i3;
        q3.f13380e = this.mShouldReverseLayout ? 1 : -1;
        q3.f13381f = -1;
        q3.f13378b = i10;
        q3.f13382g = Integer.MIN_VALUE;
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.i() == 0 && this.mOrientationHelper.f() == 0;
    }

    public int scrollBy(int i3, A0 a2, I0 i10) {
        if (getChildCount() == 0 || i3 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.f13377a = true;
        int i11 = i3 > 0 ? 1 : -1;
        int iAbs = Math.abs(i3);
        o(i11, iAbs, true, i10);
        Q q3 = this.mLayoutState;
        int iFill = fill(a2, q3, i10, false) + q3.f13382g;
        if (iFill < 0) {
            return 0;
        }
        if (iAbs > iFill) {
            i3 = i11 * iFill;
        }
        this.mOrientationHelper.o(-i3);
        this.mLayoutState.j = i3;
        return i3;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public int scrollHorizontallyBy(int i3, A0 a2, I0 i10) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i3, a2, i10);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public void scrollToPosition(int i3) {
        this.mPendingScrollPosition = i3;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        T t3 = this.mPendingSavedState;
        if (t3 != null) {
            t3.f13413a = -1;
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i3, int i10) {
        this.mPendingScrollPosition = i3;
        this.mPendingScrollPositionOffset = i10;
        T t3 = this.mPendingSavedState;
        if (t3 != null) {
            t3.f13413a = -1;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public int scrollVerticallyBy(int i3, A0 a2, I0 i10) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i3, a2, i10);
    }

    public void setInitialPrefetchItemCount(int i3) {
        this.mInitialPrefetchItemCount = i3;
    }

    public void setOrientation(int i3) {
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException(p167n.B.b(i3, "invalid orientation:"));
        }
        assertNotInLayoutOrScroll(null);
        if (i3 != this.mOrientation || this.mOrientationHelper == null) {
            AbstractC0969a0 abstractC0969a0A = AbstractC0969a0.a(this, i3);
            this.mOrientationHelper = abstractC0969a0A;
            this.mAnchorInfo.f13366a = abstractC0969a0A;
            this.mOrientation = i3;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z10) {
        this.mRecycleChildrenOnDetach = z10;
    }

    public void setReverseLayout(boolean z10) {
        assertNotInLayoutOrScroll(null);
        if (z10 == this.mReverseLayout) {
            return;
        }
        this.mReverseLayout = z10;
        requestLayout();
    }

    public void setSmoothScrollbarEnabled(boolean z10) {
        this.mSmoothScrollbarEnabled = z10;
    }

    public void setStackFromEnd(boolean z10) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd == z10) {
            return;
        }
        this.mStackFromEnd = z10;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    @SuppressLint({"UnknownNullness"})
    public void smoothScrollToPosition(RecyclerView recyclerView, I0 i3, int i10) {
        U u3 = new U(recyclerView.getContext());
        u3.setTargetPosition(i10);
        startSmoothScroll(u3);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void validateChildOrder() {
        Log.d(TAG, "validating child count " + getChildCount());
        if (getChildCount() < 1) {
            return;
        }
        int position = getPosition(getChildAt(0));
        int iE = this.mOrientationHelper.e(getChildAt(0));
        if (this.mShouldReverseLayout) {
            for (int i3 = 1; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                int position2 = getPosition(childAt);
                int iE2 = this.mOrientationHelper.e(childAt);
                if (position2 < position) {
                    k();
                    StringBuilder sb2 = new StringBuilder("detected invalid position. loc invalid? ");
                    sb2.append(iE2 < iE);
                    throw new RuntimeException(sb2.toString());
                }
                if (iE2 > iE) {
                    k();
                    throw new RuntimeException("detected invalid location");
                }
            }
            return;
        }
        for (int i10 = 1; i10 < getChildCount(); i10++) {
            View childAt2 = getChildAt(i10);
            int position3 = getPosition(childAt2);
            int iE3 = this.mOrientationHelper.e(childAt2);
            if (position3 < position) {
                k();
                StringBuilder sb3 = new StringBuilder("detected invalid position. loc invalid? ");
                sb3.append(iE3 < iE);
                throw new RuntimeException(sb3.toString());
            }
            if (iE3 < iE) {
                k();
                throw new RuntimeException("detected invalid location");
            }
        }
    }

    public LinearLayoutManager(int i3, boolean z10) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new O();
        this.mLayoutChunkResult = new P();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i3);
        setReverseLayout(z10);
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i3, int i10) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new O();
        this.mLayoutChunkResult = new P();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        C1002r0 properties = AbstractC1004s0.getProperties(context, attributeSet, i3, i10);
        setOrientation(properties.f13525a);
        setReverseLayout(properties.c);
        setStackFromEnd(properties.f13527d);
    }

    public void onAnchorReady(A0 a2, I0 i3, O o3, int i10) {
    }
}
