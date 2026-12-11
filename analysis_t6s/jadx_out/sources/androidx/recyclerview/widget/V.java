package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class V extends Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z f13426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z f13427b;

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

    public final int a(AbstractC1004s0 abstractC1004s0, AbstractC0969a0 abstractC0969a0, int i3, int i10) {
        int[] iArrCalculateScrollDistance = calculateScrollDistance(i3, i10);
        int childCount = abstractC1004s0.getChildCount();
        float f10 = 1.0f;
        if (childCount != 0) {
            View view = null;
            int i11 = Integer.MIN_VALUE;
            int i12 = Integer.MAX_VALUE;
            View view2 = null;
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = abstractC1004s0.getChildAt(i13);
                int position = abstractC1004s0.getPosition(childAt);
                if (position != -1) {
                    if (position < i12) {
                        view = childAt;
                        i12 = position;
                    }
                    if (position > i11) {
                        view2 = childAt;
                        i11 = position;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(abstractC0969a0.b(view), abstractC0969a0.b(view2)) - Math.min(abstractC0969a0.e(view), abstractC0969a0.e(view2));
                if (iMax != 0) {
                    f10 = (iMax * 1.0f) / ((i11 - i12) + 1);
                }
            }
        }
        if (f10 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return 0;
        }
        return Math.round((Math.abs(iArrCalculateScrollDistance[0]) > Math.abs(iArrCalculateScrollDistance[1]) ? iArrCalculateScrollDistance[0] : iArrCalculateScrollDistance[1]) / f10);
    }

    public final AbstractC0969a0 c(AbstractC1004s0 abstractC1004s0) {
        Z z10 = this.f13427b;
        if (z10 == null || z10.f13444a != abstractC1004s0) {
            this.f13427b = new Z(abstractC1004s0, 0);
        }
        return this.f13427b;
    }

    @Override // androidx.recyclerview.widget.Q0
    public final int[] calculateDistanceToFinalSnap(AbstractC1004s0 abstractC1004s0, View view) {
        int[] iArr = new int[2];
        if (abstractC1004s0.canScrollHorizontally()) {
            AbstractC0969a0 abstractC0969a0C = c(abstractC1004s0);
            iArr[0] = ((abstractC0969a0C.c(view) / 2) + abstractC0969a0C.e(view)) - ((abstractC0969a0C.l() / 2) + abstractC0969a0C.k());
        } else {
            iArr[0] = 0;
        }
        if (!abstractC1004s0.canScrollVertically()) {
            iArr[1] = 0;
            return iArr;
        }
        AbstractC0969a0 abstractC0969a0D = d(abstractC1004s0);
        iArr[1] = ((abstractC0969a0D.c(view) / 2) + abstractC0969a0D.e(view)) - ((abstractC0969a0D.l() / 2) + abstractC0969a0D.k());
        return iArr;
    }

    public final AbstractC0969a0 d(AbstractC1004s0 abstractC1004s0) {
        Z z10 = this.f13426a;
        if (z10 == null || z10.f13444a != abstractC1004s0) {
            this.f13426a = new Z(abstractC1004s0, 1);
        }
        return this.f13426a;
    }

    @Override // androidx.recyclerview.widget.Q0
    public final View findSnapView(AbstractC1004s0 abstractC1004s0) {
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
    public final int findTargetSnapPosition(AbstractC1004s0 abstractC1004s0, int i3, int i10) {
        int itemCount;
        View viewFindSnapView;
        int position;
        int i11;
        PointF pointFComputeScrollVectorForPosition;
        int iA;
        int iA2;
        if ((abstractC1004s0 instanceof G0) && (itemCount = abstractC1004s0.getItemCount()) != 0 && (viewFindSnapView = findSnapView(abstractC1004s0)) != null && (position = abstractC1004s0.getPosition(viewFindSnapView)) != -1 && (pointFComputeScrollVectorForPosition = ((G0) abstractC1004s0).computeScrollVectorForPosition((i11 = itemCount - 1))) != null) {
            if (abstractC1004s0.canScrollHorizontally()) {
                iA = a(abstractC1004s0, c(abstractC1004s0), i3, 0);
                if (pointFComputeScrollVectorForPosition.x < CropImageView.DEFAULT_ASPECT_RATIO) {
                    iA = -iA;
                }
            } else {
                iA = 0;
            }
            if (abstractC1004s0.canScrollVertically()) {
                iA2 = a(abstractC1004s0, d(abstractC1004s0), 0, i10);
                if (pointFComputeScrollVectorForPosition.y < CropImageView.DEFAULT_ASPECT_RATIO) {
                    iA2 = -iA2;
                }
            } else {
                iA2 = 0;
            }
            if (abstractC1004s0.canScrollVertically()) {
                iA = iA2;
            }
            if (iA != 0) {
                int i12 = position + iA;
                int i13 = i12 >= 0 ? i12 : 0;
                return i13 >= itemCount ? i11 : i13;
            }
        }
        return -1;
    }
}
