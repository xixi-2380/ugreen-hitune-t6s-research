package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import android.view.View;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.recyclerview.widget.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class C0973c0 extends Q0 {
    private static final int MAX_SCROLL_ON_FLING_DURATION = 100;
    private AbstractC0969a0 mHorizontalHelper;
    private AbstractC0969a0 mVerticalHelper;

    public static int a(View view, AbstractC0969a0 abstractC0969a0) {
        return ((abstractC0969a0.c(view) / 2) + abstractC0969a0.e(view)) - ((abstractC0969a0.l() / 2) + abstractC0969a0.k());
    }

    public static View b(AbstractC1004s0 abstractC1004s0, AbstractC0969a0 abstractC0969a0) {
        int childCount = abstractC1004s0.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iL = (abstractC0969a0.l() / 2) + abstractC0969a0.k();
        int i3 = Integer.MAX_VALUE;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = abstractC1004s0.getChildAt(i10);
            int iAbs = Math.abs(((abstractC0969a0.c(childAt) / 2) + abstractC0969a0.e(childAt)) - iL);
            if (iAbs < i3) {
                view = childAt;
                i3 = iAbs;
            }
        }
        return view;
    }

    public final AbstractC0969a0 c(AbstractC1004s0 abstractC1004s0) {
        AbstractC0969a0 abstractC0969a0 = this.mHorizontalHelper;
        if (abstractC0969a0 == null || abstractC0969a0.f13444a != abstractC1004s0) {
            this.mHorizontalHelper = new Z(abstractC1004s0, 0);
        }
        return this.mHorizontalHelper;
    }

    @Override // androidx.recyclerview.widget.Q0
    public int[] calculateDistanceToFinalSnap(AbstractC1004s0 abstractC1004s0, View view) {
        int[] iArr = new int[2];
        if (abstractC1004s0.canScrollHorizontally()) {
            iArr[0] = a(view, c(abstractC1004s0));
        } else {
            iArr[0] = 0;
        }
        if (abstractC1004s0.canScrollVertically()) {
            iArr[1] = a(view, d(abstractC1004s0));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.Q0
    public H0 createScroller(AbstractC1004s0 abstractC1004s0) {
        if (abstractC1004s0 instanceof G0) {
            return new C0971b0(this, this.mRecyclerView.getContext(), 0);
        }
        return null;
    }

    public final AbstractC0969a0 d(AbstractC1004s0 abstractC1004s0) {
        AbstractC0969a0 abstractC0969a0 = this.mVerticalHelper;
        if (abstractC0969a0 == null || abstractC0969a0.f13444a != abstractC1004s0) {
            this.mVerticalHelper = new Z(abstractC1004s0, 1);
        }
        return this.mVerticalHelper;
    }

    @Override // androidx.recyclerview.widget.Q0
    public View findSnapView(AbstractC1004s0 abstractC1004s0) {
        if (abstractC1004s0.canScrollVertically()) {
            return b(abstractC1004s0, d(abstractC1004s0));
        }
        if (abstractC1004s0.canScrollHorizontally()) {
            return b(abstractC1004s0, c(abstractC1004s0));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.Q0
    @SuppressLint({"UnknownNullness"})
    public int findTargetSnapPosition(AbstractC1004s0 abstractC1004s0, int i3, int i10) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = abstractC1004s0.getItemCount();
        if (itemCount != 0) {
            View view = null;
            AbstractC0969a0 abstractC0969a0D = abstractC1004s0.canScrollVertically() ? d(abstractC1004s0) : abstractC1004s0.canScrollHorizontally() ? c(abstractC1004s0) : null;
            if (abstractC0969a0D != null) {
                int childCount = abstractC1004s0.getChildCount();
                boolean z10 = false;
                int i11 = Integer.MAX_VALUE;
                int i12 = Integer.MIN_VALUE;
                View view2 = null;
                for (int i13 = 0; i13 < childCount; i13++) {
                    View childAt = abstractC1004s0.getChildAt(i13);
                    if (childAt != null) {
                        int iA = a(childAt, abstractC0969a0D);
                        if (iA <= 0 && iA > i12) {
                            view2 = childAt;
                            i12 = iA;
                        }
                        if (iA >= 0 && iA < i11) {
                            view = childAt;
                            i11 = iA;
                        }
                    }
                }
                boolean z11 = !abstractC1004s0.canScrollHorizontally() ? i10 <= 0 : i3 <= 0;
                if (z11 && view != null) {
                    return abstractC1004s0.getPosition(view);
                }
                if (!z11 && view2 != null) {
                    return abstractC1004s0.getPosition(view2);
                }
                if (z11) {
                    view = view2;
                }
                if (view != null) {
                    int position = abstractC1004s0.getPosition(view);
                    int itemCount2 = abstractC1004s0.getItemCount();
                    if ((abstractC1004s0 instanceof G0) && (pointFComputeScrollVectorForPosition = ((G0) abstractC1004s0).computeScrollVectorForPosition(itemCount2 - 1)) != null && (pointFComputeScrollVectorForPosition.x < CropImageView.DEFAULT_ASPECT_RATIO || pointFComputeScrollVectorForPosition.y < CropImageView.DEFAULT_ASPECT_RATIO)) {
                        z10 = true;
                    }
                    int i14 = position + (z10 == z11 ? -1 : 1);
                    if (i14 >= 0 && i14 < itemCount) {
                        return i14;
                    }
                }
            }
        }
        return -1;
    }
}
