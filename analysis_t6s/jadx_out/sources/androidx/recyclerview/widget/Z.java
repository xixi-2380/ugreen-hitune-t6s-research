package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends AbstractC0969a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13440d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z(AbstractC1004s0 abstractC1004s0, int i3) {
        super(abstractC1004s0);
        this.f13440d = i3;
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int b(View view) {
        int decoratedRight;
        int i3;
        switch (this.f13440d) {
            case 0:
                C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
                decoratedRight = this.f13444a.getDecoratedRight(view);
                i3 = ((ViewGroup.MarginLayoutParams) c1006t0).rightMargin;
                break;
            default:
                C1006t0 c1006t1 = (C1006t0) view.getLayoutParams();
                decoratedRight = this.f13444a.getDecoratedBottom(view);
                i3 = ((ViewGroup.MarginLayoutParams) c1006t1).bottomMargin;
                break;
        }
        return decoratedRight + i3;
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int c(View view) {
        int decoratedMeasuredWidth;
        int i3;
        switch (this.f13440d) {
            case 0:
                C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
                decoratedMeasuredWidth = this.f13444a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c1006t0).leftMargin;
                i3 = ((ViewGroup.MarginLayoutParams) c1006t0).rightMargin;
                break;
            default:
                C1006t0 c1006t1 = (C1006t0) view.getLayoutParams();
                decoratedMeasuredWidth = this.f13444a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c1006t1).topMargin;
                i3 = ((ViewGroup.MarginLayoutParams) c1006t1).bottomMargin;
                break;
        }
        return decoratedMeasuredWidth + i3;
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int d(View view) {
        int decoratedMeasuredHeight;
        int i3;
        switch (this.f13440d) {
            case 0:
                C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
                decoratedMeasuredHeight = this.f13444a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c1006t0).topMargin;
                i3 = ((ViewGroup.MarginLayoutParams) c1006t0).bottomMargin;
                break;
            default:
                C1006t0 c1006t1 = (C1006t0) view.getLayoutParams();
                decoratedMeasuredHeight = this.f13444a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c1006t1).leftMargin;
                i3 = ((ViewGroup.MarginLayoutParams) c1006t1).rightMargin;
                break;
        }
        return decoratedMeasuredHeight + i3;
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int e(View view) {
        int decoratedLeft;
        int i3;
        switch (this.f13440d) {
            case 0:
                C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
                decoratedLeft = this.f13444a.getDecoratedLeft(view);
                i3 = ((ViewGroup.MarginLayoutParams) c1006t0).leftMargin;
                break;
            default:
                C1006t0 c1006t1 = (C1006t0) view.getLayoutParams();
                decoratedLeft = this.f13444a.getDecoratedTop(view);
                i3 = ((ViewGroup.MarginLayoutParams) c1006t1).topMargin;
                break;
        }
        return decoratedLeft - i3;
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int f() {
        switch (this.f13440d) {
            case 0:
                return this.f13444a.getWidth();
            default:
                return this.f13444a.getHeight();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int g() {
        int width;
        int paddingRight;
        switch (this.f13440d) {
            case 0:
                AbstractC1004s0 abstractC1004s0 = this.f13444a;
                width = abstractC1004s0.getWidth();
                paddingRight = abstractC1004s0.getPaddingRight();
                break;
            default:
                AbstractC1004s0 abstractC1004s1 = this.f13444a;
                width = abstractC1004s1.getHeight();
                paddingRight = abstractC1004s1.getPaddingBottom();
                break;
        }
        return width - paddingRight;
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int h() {
        switch (this.f13440d) {
            case 0:
                return this.f13444a.getPaddingRight();
            default:
                return this.f13444a.getPaddingBottom();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int i() {
        switch (this.f13440d) {
            case 0:
                return this.f13444a.getWidthMode();
            default:
                return this.f13444a.getHeightMode();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int j() {
        switch (this.f13440d) {
            case 0:
                return this.f13444a.getHeightMode();
            default:
                return this.f13444a.getWidthMode();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int k() {
        switch (this.f13440d) {
            case 0:
                return this.f13444a.getPaddingLeft();
            default:
                return this.f13444a.getPaddingTop();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int l() {
        int width;
        int paddingRight;
        switch (this.f13440d) {
            case 0:
                AbstractC1004s0 abstractC1004s0 = this.f13444a;
                width = abstractC1004s0.getWidth() - abstractC1004s0.getPaddingLeft();
                paddingRight = abstractC1004s0.getPaddingRight();
                break;
            default:
                AbstractC1004s0 abstractC1004s1 = this.f13444a;
                width = abstractC1004s1.getHeight() - abstractC1004s1.getPaddingTop();
                paddingRight = abstractC1004s1.getPaddingBottom();
                break;
        }
        return width - paddingRight;
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int m(View view) {
        switch (this.f13440d) {
            case 0:
                AbstractC1004s0 abstractC1004s0 = this.f13444a;
                Rect rect = this.c;
                abstractC1004s0.getTransformedBoundingBox(view, true, rect);
                return rect.right;
            default:
                AbstractC1004s0 abstractC1004s1 = this.f13444a;
                Rect rect2 = this.c;
                abstractC1004s1.getTransformedBoundingBox(view, true, rect2);
                return rect2.bottom;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final int n(View view) {
        switch (this.f13440d) {
            case 0:
                AbstractC1004s0 abstractC1004s0 = this.f13444a;
                Rect rect = this.c;
                abstractC1004s0.getTransformedBoundingBox(view, true, rect);
                return rect.left;
            default:
                AbstractC1004s0 abstractC1004s1 = this.f13444a;
                Rect rect2 = this.c;
                abstractC1004s1.getTransformedBoundingBox(view, true, rect2);
                return rect2.top;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0969a0
    public final void o(int i3) {
        switch (this.f13440d) {
            case 0:
                this.f13444a.offsetChildrenHorizontal(i3);
                break;
            default:
                this.f13444a.offsetChildrenVertical(i3);
                break;
        }
    }
}
