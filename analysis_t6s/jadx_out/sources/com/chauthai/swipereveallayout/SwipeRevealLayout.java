package com.chauthai.swipereveallayout;

import K1.d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC0872f0;
import androidx.customview.widget.g;
import androidx.recyclerview.widget.J;
import com.yalantis.ucrop.view.CropImageView;
import h2.b;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.WeakHashMap;
import org.bouncycastle.jcajce.util.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RtlHardcoded"})
public class SwipeRevealLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f19858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f19859b;
    public final Rect c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f19860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f19861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f19862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f19865i;
    public volatile boolean j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f19866l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19867m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f19868n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f19869o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f19870p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f19871q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f19872r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g f19873s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final a f19874t;

    public SwipeRevealLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.f19860d = new Rect();
        this.f19861e = new Rect();
        this.f19862f = new Rect();
        this.f19863g = 0;
        this.f19864h = false;
        this.f19865i = false;
        this.j = false;
        this.k = 300;
        this.f19866l = 0;
        this.f19867m = 0;
        this.f19868n = 0;
        this.f19869o = 1;
        this.f19870p = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f19871q = -1.0f;
        this.f19872r = -1.0f;
        J j = new J(this);
        d dVar = new d(this, 3);
        if (attributeSet != null && context != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, Kb.a.f3124a, 0, 0);
            this.f19869o = typedArrayObtainStyledAttributes.getInteger(0, 1);
            this.k = typedArrayObtainStyledAttributes.getInteger(1, 300);
            this.f19866l = typedArrayObtainStyledAttributes.getInteger(3, 0);
            this.f19863g = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) ((getContext().getResources().getDisplayMetrics().densityDpi / 160.0f) * 1));
        }
        g gVar = new g(getContext(), this, dVar);
        gVar.f12840b = (int) (1.0f * gVar.f12840b);
        this.f19873s = gVar;
        gVar.f12852q = 15;
        this.f19874t = new a(context, j);
    }

    public static int b(SwipeRevealLayout swipeRevealLayout, int i3) {
        return (int) (i3 / (swipeRevealLayout.getContext().getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDistToClosestEdge() {
        int i3 = this.f19869o;
        Rect rect = this.c;
        if (i3 == 1) {
            return Math.min(this.f19858a.getLeft() - rect.left, (this.f19859b.getWidth() + rect.left) - this.f19858a.getLeft());
        }
        if (i3 == 2) {
            return Math.min(this.f19858a.getRight() - (rect.right - this.f19859b.getWidth()), rect.right - this.f19858a.getRight());
        }
        if (i3 == 4) {
            int height = this.f19859b.getHeight() + rect.top;
            return Math.min(this.f19858a.getBottom() - height, height - this.f19858a.getTop());
        }
        if (i3 != 8) {
            return 0;
        }
        return Math.min(rect.bottom - this.f19858a.getBottom(), this.f19858a.getBottom() - (rect.bottom - this.f19859b.getHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getHalfwayPivotHorizontal() {
        int i3 = this.f19869o;
        Rect rect = this.c;
        if (i3 != 1) {
            return rect.right - (this.f19859b.getWidth() / 2);
        }
        return (this.f19859b.getWidth() / 2) + rect.left;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getHalfwayPivotVertical() {
        int i3 = this.f19869o;
        Rect rect = this.c;
        if (i3 != 4) {
            return rect.bottom - (this.f19859b.getHeight() / 2);
        }
        return (this.f19859b.getHeight() / 2) + rect.top;
    }

    private int getMainOpenLeft() {
        int i3 = this.f19869o;
        Rect rect = this.c;
        if (i3 == 1) {
            return this.f19859b.getWidth() + rect.left;
        }
        if (i3 == 2) {
            return rect.left - this.f19859b.getWidth();
        }
        if (i3 == 4) {
            return rect.left;
        }
        if (i3 != 8) {
            return 0;
        }
        return rect.left;
    }

    private int getMainOpenTop() {
        int i3 = this.f19869o;
        Rect rect = this.c;
        if (i3 == 1) {
            return rect.top;
        }
        if (i3 == 2) {
            return rect.top;
        }
        if (i3 == 4) {
            return this.f19859b.getHeight() + rect.top;
        }
        if (i3 != 8) {
            return 0;
        }
        return rect.top - this.f19859b.getHeight();
    }

    private int getSecOpenLeft() {
        int i3;
        int i10 = this.f19866l;
        Rect rect = this.f19861e;
        if (i10 == 0 || (i3 = this.f19869o) == 8 || i3 == 4) {
            return rect.left;
        }
        return i3 == 1 ? this.f19859b.getWidth() + rect.left : rect.left - this.f19859b.getWidth();
    }

    private int getSecOpenTop() {
        int i3;
        int i10 = this.f19866l;
        Rect rect = this.f19861e;
        if (i10 == 0 || (i3 = this.f19869o) == 1 || i3 == 2) {
            return rect.top;
        }
        return i3 == 4 ? this.f19859b.getHeight() + rect.top : rect.top - this.f19859b.getHeight();
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.f19873s.h()) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            postInvalidateOnAnimation();
        }
    }

    public final void e(boolean z10) {
        this.f19864h = false;
        g gVar = this.f19873s;
        Rect rect = this.c;
        if (z10) {
            gVar.t(this.f19858a, rect.left, rect.top);
        } else {
            gVar.a();
            this.f19858a.layout(rect.left, rect.top, rect.right, rect.bottom);
            View view = this.f19859b;
            Rect rect2 = this.f19861e;
            view.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        postInvalidateOnAnimation();
    }

    public final void f(boolean z10) {
        this.f19864h = true;
        g gVar = this.f19873s;
        Rect rect = this.f19860d;
        if (z10) {
            gVar.t(this.f19858a, rect.left, rect.top);
        } else {
            gVar.a();
            this.f19858a.layout(rect.left, rect.top, rect.right, rect.bottom);
            View view = this.f19859b;
            Rect rect2 = this.f19862f;
            view.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        postInvalidateOnAnimation();
    }

    public int getDragEdge() {
        return this.f19869o;
    }

    public int getMinFlingVelocity() {
        return this.k;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() >= 2) {
            this.f19859b = getChildAt(0);
            this.f19858a = getChildAt(1);
        } else if (getChildCount() == 1) {
            this.f19858a = getChildAt(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.j) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.f19873s.l(motionEvent);
        ((GestureDetector) this.f19874t.f36565b).onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 0) {
            this.f19870p = CropImageView.DEFAULT_ASPECT_RATIO;
        } else {
            this.f19870p += (getDragEdge() == 1 || getDragEdge() == 2) ? Math.abs(motionEvent.getX() - this.f19871q) : Math.abs(motionEvent.getY() - this.f19872r);
        }
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        boolean z11 = ((float) this.f19858a.getTop()) <= y6 && y6 <= ((float) this.f19858a.getBottom());
        boolean z12 = ((float) this.f19858a.getLeft()) <= x && x <= ((float) this.f19858a.getRight());
        if (z11 && z12) {
            if (this.f19870p >= this.f19873s.f12840b) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        int i3 = this.f19873s.f12839a;
        boolean z13 = i3 == 2;
        boolean z14 = i3 == 0 && this.f19865i;
        this.f19871q = motionEvent.getX();
        this.f19872r = motionEvent.getY();
        return !z10 && (z13 || z14);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        int iMin;
        int iMin2;
        int iMin3;
        int iMin4;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            int paddingLeft = getPaddingLeft();
            int iMax = Math.max((i11 - getPaddingRight()) - i3, 0);
            int paddingTop = getPaddingTop();
            int iMax2 = Math.max((i12 - getPaddingBottom()) - i10, 0);
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredWidth = childAt.getMeasuredWidth();
            int i14 = this.f19869o;
            if (i14 == 1) {
                iMin = Math.min(getPaddingLeft(), iMax);
                iMin2 = Math.min(getPaddingTop(), iMax2);
                iMin3 = Math.min(getPaddingLeft() + measuredWidth, iMax);
                iMin4 = Math.min(getPaddingTop() + measuredHeight, iMax2);
            } else if (i14 == 2) {
                iMin = Math.max(((i11 - measuredWidth) - getPaddingRight()) - i3, paddingLeft);
                iMin2 = Math.min(getPaddingTop(), iMax2);
                iMin3 = Math.max((i11 - getPaddingRight()) - i3, paddingLeft);
                iMin4 = Math.min(getPaddingTop() + measuredHeight, iMax2);
            } else if (i14 == 4) {
                iMin = Math.min(getPaddingLeft(), iMax);
                iMin2 = Math.min(getPaddingTop(), iMax2);
                iMin3 = Math.min(getPaddingLeft() + measuredWidth, iMax);
                iMin4 = Math.min(getPaddingTop() + measuredHeight, iMax2);
            } else if (i14 != 8) {
                iMin = 0;
                iMin2 = 0;
                iMin3 = 0;
                iMin4 = 0;
            } else {
                iMin = Math.min(getPaddingLeft(), iMax);
                iMin2 = Math.max(((i12 - measuredHeight) - getPaddingBottom()) - i10, paddingTop);
                iMin3 = Math.min(getPaddingLeft() + measuredWidth, iMax);
                iMin4 = Math.max((i12 - getPaddingBottom()) - i10, paddingTop);
            }
            childAt.layout(iMin, iMin2, iMin3, iMin4);
        }
        if (this.f19866l == 1) {
            int i15 = this.f19869o;
            if (i15 == 1) {
                View view = this.f19859b;
                view.offsetLeftAndRight(-view.getWidth());
            } else if (i15 == 2) {
                View view2 = this.f19859b;
                view2.offsetLeftAndRight(view2.getWidth());
            } else if (i15 == 4) {
                View view3 = this.f19859b;
                view3.offsetTopAndBottom(-view3.getHeight());
            } else if (i15 == 8) {
                View view4 = this.f19859b;
                view4.offsetTopAndBottom(view4.getHeight());
            }
        }
        this.c.set(this.f19858a.getLeft(), this.f19858a.getTop(), this.f19858a.getRight(), this.f19858a.getBottom());
        this.f19861e.set(this.f19859b.getLeft(), this.f19859b.getTop(), this.f19859b.getRight(), this.f19859b.getBottom());
        this.f19860d.set(getMainOpenLeft(), getMainOpenTop(), this.f19858a.getWidth() + getMainOpenLeft(), this.f19858a.getHeight() + getMainOpenTop());
        this.f19862f.set(getSecOpenLeft(), getSecOpenTop(), this.f19859b.getWidth() + getSecOpenLeft(), this.f19859b.getHeight() + getSecOpenTop());
        if (this.f19864h) {
            f(false);
        } else {
            e(false);
        }
        this.f19867m = this.f19858a.getLeft();
        this.f19868n = this.f19858a.getTop();
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        if (getChildCount() < 2) {
            throw new RuntimeException("Layout must have two children");
        }
        int iMax = 0;
        int iMax2 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            measureChild(childAt, i3, i10);
            iMax = Math.max(childAt.getMeasuredWidth(), iMax);
            iMax2 = Math.max(childAt.getMeasuredHeight(), iMax2);
            View.combineMeasuredStates(0, childAt.getMeasuredState());
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt2 = getChildAt(i12);
            ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
            int i13 = layoutParams.width;
            if (i13 == -1 || layoutParams.height == -1) {
                childAt2.measure(i13 == -1 ? View.MeasureSpec.makeMeasureSpec(iMax, Pow2.MAX_POW2) : ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft(), layoutParams.width), layoutParams.height == -1 ? View.MeasureSpec.makeMeasureSpec(iMax2, Pow2.MAX_POW2) : ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop(), layoutParams.height));
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(getPaddingRight() + getPaddingLeft() + iMax, i3, 0), View.resolveSizeAndState(getPaddingBottom() + getPaddingTop() + iMax2, i10, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ((GestureDetector) this.f19874t.f36565b).onTouchEvent(motionEvent);
        this.f19873s.l(motionEvent);
        return true;
    }

    public void setDragEdge(int i3) {
        this.f19869o = i3;
    }

    public void setLockDrag(boolean z10) {
        this.j = z10;
    }

    public void setMinFlingVelocity(int i3) {
        this.k = i3;
    }

    public void setDragStateChangeListener(h2.a aVar) {
    }

    public void setSwipeListener(b bVar) {
    }
}
