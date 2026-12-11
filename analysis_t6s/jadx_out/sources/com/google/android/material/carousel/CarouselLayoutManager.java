package com.google.android.material.carousel;

import B4.RunnableC0163c;
import O3.a;
import O4.b;
import O4.c;
import O4.d;
import O4.f;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.A0;
import androidx.recyclerview.widget.AbstractC1004s0;
import androidx.recyclerview.widget.C1006t0;
import androidx.recyclerview.widget.G0;
import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class CarouselLayoutManager extends AbstractC1004s0 implements G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f21133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f21134b;
    public final View.OnLayoutChangeListener c;

    public CarouselLayoutManager() {
        f fVar = new f(0);
        new c();
        this.c = new View.OnLayoutChangeListener() { // from class: O4.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                if (i3 == i13 && i10 == i14 && i11 == i15 && i12 == i16) {
                    return;
                }
                view.post(new RunnableC0163c(this.f3884a, 16));
            }
        };
        this.f21133a = fVar;
        requestLayout();
        setOrientation(0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final boolean canScrollHorizontally() {
        return d();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final boolean canScrollVertically() {
        return !d();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int computeHorizontalScrollExtent(I0 i3) {
        getChildCount();
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int computeHorizontalScrollOffset(I0 i3) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int computeHorizontalScrollRange(I0 i3) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.G0
    public final PointF computeScrollVectorForPosition(int i3) {
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int computeVerticalScrollExtent(I0 i3) {
        getChildCount();
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int computeVerticalScrollOffset(I0 i3) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int computeVerticalScrollRange(I0 i3) {
        return 0;
    }

    public final boolean d() {
        return this.f21134b.f3874b == 0;
    }

    public final boolean e() {
        return d() && getLayoutDirection() == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final C1006t0 generateDefaultLayoutParams() {
        return new C1006t0(-2, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void getDecoratedBoundsWithMargins(View view, Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        rect.centerY();
        if (d()) {
            rect.centerX();
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void measureChildWithMargins(View view, int i3, int i10) {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        Context context = recyclerView.getContext();
        f fVar = this.f21133a;
        float dimension = fVar.f3889a;
        if (dimension <= CropImageView.DEFAULT_ASPECT_RATIO) {
            dimension = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        fVar.f3889a = dimension;
        float dimension2 = fVar.f3890b;
        if (dimension2 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            dimension2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        fVar.f3890b = dimension2;
        requestLayout();
        recyclerView.addOnLayoutChangeListener(this.c);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onDetachedFromWindow(RecyclerView recyclerView, A0 a2) {
        onDetachedFromWindow(recyclerView);
        recyclerView.removeOnLayoutChangeListener(this.c);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final View onFocusSearchFailed(View view, int i3, A0 a2, I0 i10) {
        byte b10;
        if (getChildCount() == 0) {
            return null;
        }
        int i11 = this.f21134b.f3874b;
        if (i3 == 1) {
            b10 = -1;
        } else if (i3 == 2) {
            b10 = 1;
        } else if (i3 != 17) {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        B.i(i3, "Unknown focus request:", "CarouselLayoutManager");
                    } else if (i11 == 1) {
                        b10 = 1;
                    }
                    b10 = -2147483648;
                } else if (i11 != 0) {
                    b10 = -2147483648;
                } else if (e()) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
            } else if (i11 == 1) {
                b10 = -1;
            } else {
                b10 = -2147483648;
            }
        } else if (i11 != 0) {
            b10 = -2147483648;
        } else if (e()) {
            b10 = 1;
        } else {
            b10 = -1;
        }
        if (b10 == -2147483648) {
            return null;
        }
        if (b10 == -1) {
            if (getPosition(view) == 0) {
                return null;
            }
            int position = getPosition(getChildAt(0)) - 1;
            if (position < 0 || position >= getItemCount()) {
                return getChildAt(e() ? getChildCount() - 1 : 0);
            }
            this.f21134b.g();
            throw null;
        }
        if (getPosition(view) == getItemCount() - 1) {
            return null;
        }
        int position2 = getPosition(getChildAt(getChildCount() - 1)) + 1;
        if (position2 < 0 || position2 >= getItemCount()) {
            return getChildAt(e() ? 0 : getChildCount() - 1);
        }
        this.f21134b.g();
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onItemsAdded(RecyclerView recyclerView, int i3, int i10) {
        super.onItemsAdded(recyclerView, i3, i10);
        getItemCount();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onItemsRemoved(RecyclerView recyclerView, int i3, int i10) {
        super.onItemsRemoved(recyclerView, i3, i10);
        getItemCount();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onLayoutChildren(A0 a2, I0 i3) {
        if (i3.b() > 0) {
            if ((d() ? getWidth() : getHeight()) > CropImageView.DEFAULT_ASPECT_RATIO) {
                e();
                measureChildWithMargins(a2.l(0, Long.MAX_VALUE).itemView, 0, 0);
                throw null;
            }
        }
        removeAndRecycleAllViews(a2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onLayoutCompleted(I0 i3) {
        if (getChildCount() == 0) {
            return;
        }
        getPosition(getChildAt(0));
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        return false;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int scrollHorizontallyBy(int i3, A0 a2, I0 i10) {
        if (!d() || getChildCount() == 0 || i3 == 0) {
            return 0;
        }
        measureChildWithMargins(a2.l(0, Long.MAX_VALUE).itemView, 0, 0);
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int scrollVerticallyBy(int i3, A0 a2, I0 i10) {
        if (!canScrollVertically() || getChildCount() == 0 || i3 == 0) {
            return 0;
        }
        measureChildWithMargins(a2.l(0, Long.MAX_VALUE).itemView, 0, 0);
        throw null;
    }

    public final void setOrientation(int i3) {
        d dVar;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException(B.b(i3, "invalid orientation:"));
        }
        assertNotInLayoutOrScroll(null);
        a aVar = this.f21134b;
        if (aVar == null || i3 != aVar.f3874b) {
            if (i3 == 0) {
                dVar = new d(this, 1);
            } else {
                if (i3 != 1) {
                    throw new IllegalArgumentException("invalid orientation");
                }
                dVar = new d(this, 0);
            }
            this.f21134b = dVar;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void smoothScrollToPosition(RecyclerView recyclerView, I0 i3, int i10) {
        b bVar = new b(this, recyclerView.getContext());
        bVar.setTargetPosition(i10);
        startSmoothScroll(bVar);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i3, int i10) {
        new c();
        this.c = new View.OnLayoutChangeListener() { // from class: O4.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                if (i11 == i15 && i12 == i16 && i13 == i17 && i14 == i18) {
                    return;
                }
                view.post(new RunnableC0163c(this.f3884a, 16));
            }
        };
        this.f21133a = new f(0);
        requestLayout();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F4.a.f1700g);
            typedArrayObtainStyledAttributes.getInt(0, 0);
            requestLayout();
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void scrollToPosition(int i3) {
    }
}
