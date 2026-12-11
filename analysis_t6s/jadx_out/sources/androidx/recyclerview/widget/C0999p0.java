package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.recyclerview.widget.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0999p0 implements W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1004s0 f13521b;

    public /* synthetic */ C0999p0(AbstractC1004s0 abstractC1004s0, int i3) {
        this.f13520a = i3;
        this.f13521b = abstractC1004s0;
    }

    @Override // androidx.recyclerview.widget.W0
    public final int a(View view) {
        int decoratedLeft;
        int i3;
        switch (this.f13520a) {
            case 0:
                C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
                decoratedLeft = this.f13521b.getDecoratedLeft(view);
                i3 = ((ViewGroup.MarginLayoutParams) c1006t0).leftMargin;
                break;
            default:
                C1006t0 c1006t1 = (C1006t0) view.getLayoutParams();
                decoratedLeft = this.f13521b.getDecoratedTop(view);
                i3 = ((ViewGroup.MarginLayoutParams) c1006t1).topMargin;
                break;
        }
        return decoratedLeft - i3;
    }

    @Override // androidx.recyclerview.widget.W0
    public final int b() {
        switch (this.f13520a) {
            case 0:
                return this.f13521b.getPaddingLeft();
            default:
                return this.f13521b.getPaddingTop();
        }
    }

    @Override // androidx.recyclerview.widget.W0
    public final int c() {
        int width;
        int paddingRight;
        switch (this.f13520a) {
            case 0:
                AbstractC1004s0 abstractC1004s0 = this.f13521b;
                width = abstractC1004s0.getWidth();
                paddingRight = abstractC1004s0.getPaddingRight();
                break;
            default:
                AbstractC1004s0 abstractC1004s1 = this.f13521b;
                width = abstractC1004s1.getHeight();
                paddingRight = abstractC1004s1.getPaddingBottom();
                break;
        }
        return width - paddingRight;
    }

    @Override // androidx.recyclerview.widget.W0
    public final int d(View view) {
        int decoratedRight;
        int i3;
        switch (this.f13520a) {
            case 0:
                C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
                decoratedRight = this.f13521b.getDecoratedRight(view);
                i3 = ((ViewGroup.MarginLayoutParams) c1006t0).rightMargin;
                break;
            default:
                C1006t0 c1006t1 = (C1006t0) view.getLayoutParams();
                decoratedRight = this.f13521b.getDecoratedBottom(view);
                i3 = ((ViewGroup.MarginLayoutParams) c1006t1).bottomMargin;
                break;
        }
        return decoratedRight + i3;
    }

    @Override // androidx.recyclerview.widget.W0
    public final View getChildAt(int i3) {
        switch (this.f13520a) {
            case 0:
                break;
        }
        return this.f13521b.getChildAt(i3);
    }
}
