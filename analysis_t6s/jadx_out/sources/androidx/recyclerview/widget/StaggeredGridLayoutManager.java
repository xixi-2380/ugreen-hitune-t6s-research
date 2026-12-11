package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.exoplayer2.AbstractC1141j;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends AbstractC1004s0 implements G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.collection.m[] f13395b;
    public final AbstractC0969a0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0969a0 f13396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N f13399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13400h;
    public final BitSet j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final X1.b f13403m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f13404n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f13405o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f13406p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public U0 f13407q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f13408r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final R0 f13409s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f13410t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f13411u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RunnableC1011w f13412v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13401i = false;
    public int k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13402l = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i10) {
        this.f13394a = -1;
        this.f13400h = false;
        X1.b bVar = new X1.b(20, false);
        this.f13403m = bVar;
        this.f13404n = 2;
        this.f13408r = new Rect();
        this.f13409s = new R0(this);
        this.f13410t = true;
        this.f13412v = new RunnableC1011w(this, 2);
        C1002r0 properties = AbstractC1004s0.getProperties(context, attributeSet, i3, i10);
        int i11 = properties.f13525a;
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i11 != this.f13397e) {
            this.f13397e = i11;
            AbstractC0969a0 abstractC0969a0 = this.c;
            this.c = this.f13396d;
            this.f13396d = abstractC0969a0;
            requestLayout();
        }
        int i12 = properties.f13526b;
        assertNotInLayoutOrScroll(null);
        if (i12 != this.f13394a) {
            bVar.s();
            requestLayout();
            this.f13394a = i12;
            this.j = new BitSet(this.f13394a);
            this.f13395b = new androidx.collection.m[this.f13394a];
            for (int i13 = 0; i13 < this.f13394a; i13++) {
                this.f13395b[i13] = new androidx.collection.m(this, i13);
            }
            requestLayout();
        }
        boolean z10 = properties.c;
        assertNotInLayoutOrScroll(null);
        U0 u3 = this.f13407q;
        if (u3 != null && u3.f13424h != z10) {
            u3.f13424h = z10;
        }
        this.f13400h = z10;
        requestLayout();
        N n6 = new N();
        n6.f13356a = true;
        n6.f13360f = 0;
        n6.f13361g = 0;
        this.f13399g = n6;
        this.c = AbstractC0969a0.a(this, this.f13397e);
        this.f13396d = AbstractC0969a0.a(this, 1 - this.f13397e);
    }

    public static int B(int i3, int i10, int i11) {
        int mode;
        return (!(i10 == 0 && i11 == 0) && ((mode = View.MeasureSpec.getMode(i3)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i3) - i10) - i11), mode) : i3;
    }

    public final void A(androidx.collection.m mVar, int i3, int i10) {
        int i11 = mVar.f8061d;
        int i12 = mVar.f8062e;
        if (i3 != -1) {
            int i13 = mVar.c;
            if (i13 == Integer.MIN_VALUE) {
                mVar.a();
                i13 = mVar.c;
            }
            if (i13 - i11 >= i10) {
                this.j.set(i12, false);
                return;
            }
            return;
        }
        int i14 = mVar.f8060b;
        if (i14 == Integer.MIN_VALUE) {
            View view = (View) ((ArrayList) mVar.f8063f).get(0);
            S0 s10 = (S0) view.getLayoutParams();
            mVar.f8060b = ((StaggeredGridLayoutManager) mVar.f8064g).c.e(view);
            s10.getClass();
            i14 = mVar.f8060b;
        }
        if (i14 + i11 <= i10) {
            this.j.set(i12, false);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void assertNotInLayoutOrScroll(String str) {
        if (this.f13407q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final boolean canScrollHorizontally() {
        return this.f13397e == 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final boolean canScrollVertically() {
        return this.f13397e == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final boolean checkLayoutParams(C1006t0 c1006t0) {
        return c1006t0 instanceof S0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void collectAdjacentPrefetchPositions(int i3, int i10, I0 i11, InterfaceC1001q0 interfaceC1001q0) {
        N n6;
        int iH;
        int iJ;
        if (this.f13397e != 0) {
            i3 = i10;
        }
        if (getChildCount() == 0 || i3 == 0) {
            return;
        }
        t(i3, i11);
        int[] iArr = this.f13411u;
        if (iArr == null || iArr.length < this.f13394a) {
            this.f13411u = new int[this.f13394a];
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = this.f13394a;
            n6 = this.f13399g;
            if (i12 >= i14) {
                break;
            }
            if (n6.f13358d == -1) {
                iH = n6.f13360f;
                iJ = this.f13395b[i12].j(iH);
            } else {
                iH = this.f13395b[i12].h(n6.f13361g);
                iJ = n6.f13361g;
            }
            int i15 = iH - iJ;
            if (i15 >= 0) {
                this.f13411u[i13] = i15;
                i13++;
            }
            i12++;
        }
        Arrays.sort(this.f13411u, 0, i13);
        for (int i16 = 0; i16 < i13; i16++) {
            int i17 = n6.c;
            if (i17 < 0 || i17 >= i11.b()) {
                return;
            }
            ((A) interfaceC1001q0).a(n6.c, this.f13411u[i16]);
            n6.c += n6.f13358d;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int computeHorizontalScrollExtent(I0 i3) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z10 = !this.f13410t;
        return AbstractC0974d.f(i3, this.c, h(z10), g(z10), this, this.f13410t);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int computeHorizontalScrollOffset(I0 i3) {
        return e(i3);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int computeHorizontalScrollRange(I0 i3) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z10 = !this.f13410t;
        return AbstractC0974d.h(i3, this.c, h(z10), g(z10), this, this.f13410t);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // androidx.recyclerview.widget.G0
    public final PointF computeScrollVectorForPosition(int i3) {
        int i10 = -1;
        if (getChildCount() != 0) {
            if ((i3 < k()) == this.f13401i) {
                i10 = 1;
            }
        } else if (this.f13401i) {
            i10 = 1;
        }
        PointF pointF = new PointF();
        if (i10 == 0) {
            return null;
        }
        if (this.f13397e == 0) {
            pointF.x = i10;
            pointF.y = CropImageView.DEFAULT_ASPECT_RATIO;
            return pointF;
        }
        pointF.x = CropImageView.DEFAULT_ASPECT_RATIO;
        pointF.y = i10;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int computeVerticalScrollExtent(I0 i3) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z10 = !this.f13410t;
        return AbstractC0974d.f(i3, this.c, h(z10), g(z10), this, this.f13410t);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int computeVerticalScrollOffset(I0 i3) {
        return e(i3);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int computeVerticalScrollRange(I0 i3) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z10 = !this.f13410t;
        return AbstractC0974d.h(i3, this.c, h(z10), g(z10), this, this.f13410t);
    }

    public final boolean d() {
        int iK;
        if (getChildCount() != 0 && this.f13404n != 0 && isAttachedToWindow()) {
            if (this.f13401i) {
                iK = l();
                k();
            } else {
                iK = k();
                l();
            }
            if (iK == 0 && p() != null) {
                this.f13403m.s();
                requestSimpleAnimationsInNextLayout();
                requestLayout();
                return true;
            }
        }
        return false;
    }

    public final int e(I0 i3) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z10 = !this.f13410t;
        return AbstractC0974d.g(i3, this.c, h(z10), g(z10), this, this.f13410t, this.f13401i);
    }

    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean, int] */
    public final int f(A0 a2, N n6, I0 i3) {
        androidx.collection.m mVar;
        ?? r3;
        int iJ;
        int iC;
        int iK;
        int iC2;
        int i10;
        int i11;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        int i12 = 0;
        int i13 = 1;
        staggeredGridLayoutManager.j.set(0, staggeredGridLayoutManager.f13394a, true);
        N n8 = staggeredGridLayoutManager.f13399g;
        int i14 = n8.f13363i ? n6.f13359e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : n6.f13359e == 1 ? n6.f13361g + n6.f13357b : n6.f13360f - n6.f13357b;
        int i15 = n6.f13359e;
        for (int i16 = 0; i16 < staggeredGridLayoutManager.f13394a; i16++) {
            if (!((ArrayList) staggeredGridLayoutManager.f13395b[i16].f8063f).isEmpty()) {
                staggeredGridLayoutManager.A(staggeredGridLayoutManager.f13395b[i16], i15, i14);
            }
        }
        int iG = staggeredGridLayoutManager.f13401i ? staggeredGridLayoutManager.c.g() : staggeredGridLayoutManager.c.k();
        boolean z10 = false;
        while (true) {
            int i17 = n6.c;
            int i18 = -1;
            if (i17 < 0 || i17 >= i3.b() || (!n8.f13363i && staggeredGridLayoutManager.j.isEmpty())) {
                break;
            }
            View view = a2.l(n6.c, Long.MAX_VALUE).itemView;
            n6.c += n6.f13358d;
            S0 s10 = (S0) view.getLayoutParams();
            int layoutPosition = s10.f13536a.getLayoutPosition();
            X1.b bVar = staggeredGridLayoutManager.f13403m;
            int[] iArr = (int[]) bVar.f5600b;
            int i19 = (iArr == null || layoutPosition >= iArr.length) ? -1 : iArr[layoutPosition];
            if (i19 == -1) {
                if (staggeredGridLayoutManager.s(n6.f13359e)) {
                    i10 = staggeredGridLayoutManager.f13394a - i13;
                    i11 = -1;
                } else {
                    i18 = staggeredGridLayoutManager.f13394a;
                    i10 = i12;
                    i11 = i13;
                }
                androidx.collection.m mVar2 = null;
                if (n6.f13359e == i13) {
                    int iK2 = staggeredGridLayoutManager.c.k();
                    int i20 = Integer.MAX_VALUE;
                    while (i10 != i18) {
                        androidx.collection.m mVar3 = staggeredGridLayoutManager.f13395b[i10];
                        int i21 = i11;
                        int iH = mVar3.h(iK2);
                        if (iH < i20) {
                            mVar2 = mVar3;
                            i20 = iH;
                        }
                        i10 += i21;
                        i11 = i21;
                    }
                } else {
                    int i22 = i11;
                    int iG2 = staggeredGridLayoutManager.c.g();
                    int i23 = Integer.MIN_VALUE;
                    while (i10 != i18) {
                        androidx.collection.m mVar4 = staggeredGridLayoutManager.f13395b[i10];
                        int iJ2 = mVar4.j(iG2);
                        if (iJ2 > i23) {
                            mVar2 = mVar4;
                            i23 = iJ2;
                        }
                        i10 += i22;
                    }
                }
                mVar = mVar2;
                bVar.v(layoutPosition);
                ((int[]) bVar.f5600b)[layoutPosition] = mVar.f8062e;
            } else {
                mVar = staggeredGridLayoutManager.f13395b[i19];
            }
            androidx.collection.m mVar5 = mVar;
            s10.f13393e = mVar5;
            if (n6.f13359e == 1) {
                staggeredGridLayoutManager.addView(view);
                r3 = 0;
            } else {
                r3 = 0;
                staggeredGridLayoutManager.addView(view, 0);
            }
            if (staggeredGridLayoutManager.f13397e == 1) {
                staggeredGridLayoutManager.q(view, AbstractC1004s0.getChildMeasureSpec(staggeredGridLayoutManager.f13398f, staggeredGridLayoutManager.getWidthMode(), r3, ((ViewGroup.MarginLayoutParams) s10).width, r3), AbstractC1004s0.getChildMeasureSpec(staggeredGridLayoutManager.getHeight(), staggeredGridLayoutManager.getHeightMode(), staggeredGridLayoutManager.getPaddingBottom() + staggeredGridLayoutManager.getPaddingTop(), ((ViewGroup.MarginLayoutParams) s10).height, true));
            } else {
                staggeredGridLayoutManager.q(view, AbstractC1004s0.getChildMeasureSpec(staggeredGridLayoutManager.getWidth(), staggeredGridLayoutManager.getWidthMode(), staggeredGridLayoutManager.getPaddingRight() + staggeredGridLayoutManager.getPaddingLeft(), ((ViewGroup.MarginLayoutParams) s10).width, true), AbstractC1004s0.getChildMeasureSpec(staggeredGridLayoutManager.f13398f, staggeredGridLayoutManager.getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) s10).height, false));
            }
            if (n6.f13359e == 1) {
                iC = mVar5.h(iG);
                iJ = staggeredGridLayoutManager.c.c(view) + iC;
            } else {
                iJ = mVar5.j(iG);
                iC = iJ - staggeredGridLayoutManager.c.c(view);
            }
            if (n6.f13359e == 1) {
                androidx.collection.m mVar6 = s10.f13393e;
                mVar6.getClass();
                S0 s11 = (S0) view.getLayoutParams();
                s11.f13393e = mVar6;
                ArrayList arrayList = (ArrayList) mVar6.f8063f;
                arrayList.add(view);
                mVar6.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    mVar6.f8060b = Integer.MIN_VALUE;
                }
                if (s11.f13536a.isRemoved() || s11.f13536a.isUpdated()) {
                    mVar6.f8061d = ((StaggeredGridLayoutManager) mVar6.f8064g).c.c(view) + mVar6.f8061d;
                }
            } else {
                androidx.collection.m mVar7 = s10.f13393e;
                mVar7.getClass();
                S0 s12 = (S0) view.getLayoutParams();
                s12.f13393e = mVar7;
                ArrayList arrayList2 = (ArrayList) mVar7.f8063f;
                arrayList2.add(0, view);
                mVar7.f8060b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    mVar7.c = Integer.MIN_VALUE;
                }
                if (s12.f13536a.isRemoved() || s12.f13536a.isUpdated()) {
                    mVar7.f8061d = ((StaggeredGridLayoutManager) mVar7.f8064g).c.c(view) + mVar7.f8061d;
                }
            }
            if (staggeredGridLayoutManager.isLayoutRTL() && staggeredGridLayoutManager.f13397e == 1) {
                iC2 = staggeredGridLayoutManager.f13396d.g() - (((staggeredGridLayoutManager.f13394a - 1) - mVar5.f8062e) * staggeredGridLayoutManager.f13398f);
                iK = iC2 - staggeredGridLayoutManager.f13396d.c(view);
            } else {
                iK = staggeredGridLayoutManager.f13396d.k() + (mVar5.f8062e * staggeredGridLayoutManager.f13398f);
                iC2 = staggeredGridLayoutManager.f13396d.c(view) + iK;
            }
            int i24 = iK;
            int i25 = iC2;
            if (staggeredGridLayoutManager.f13397e == 1) {
                staggeredGridLayoutManager.layoutDecoratedWithMargins(view, i24, iC, i25, iJ);
                staggeredGridLayoutManager = this;
            } else {
                staggeredGridLayoutManager.layoutDecoratedWithMargins(view, iC, i24, iJ, i25);
            }
            staggeredGridLayoutManager.A(mVar5, n8.f13359e, i14);
            staggeredGridLayoutManager.u(a2, n8);
            if (n8.f13362h && view.hasFocusable()) {
                staggeredGridLayoutManager.j.set(mVar5.f8062e, false);
            }
            z10 = true;
            i13 = 1;
            i12 = 0;
        }
        if (!z10) {
            staggeredGridLayoutManager.u(a2, n8);
        }
        int iK3 = n8.f13359e == -1 ? staggeredGridLayoutManager.c.k() - staggeredGridLayoutManager.n(staggeredGridLayoutManager.c.k()) : staggeredGridLayoutManager.m(staggeredGridLayoutManager.c.g()) - staggeredGridLayoutManager.c.g();
        if (iK3 > 0) {
            return Math.min(n6.f13357b, iK3);
        }
        return 0;
    }

    public final View g(boolean z10) {
        int iK = this.c.k();
        int iG = this.c.g();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iE = this.c.e(childAt);
            int iB = this.c.b(childAt);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final C1006t0 generateDefaultLayoutParams() {
        return this.f13397e == 0 ? new S0(-2, -1) : new S0(-1, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final C1006t0 generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new S0(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int getColumnCountForAccessibility(A0 a2, I0 i3) {
        if (this.f13397e == 1) {
            return Math.min(this.f13394a, i3.b());
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int getRowCountForAccessibility(A0 a2, I0 i3) {
        if (this.f13397e == 0) {
            return Math.min(this.f13394a, i3.b());
        }
        return -1;
    }

    public final View h(boolean z10) {
        int iK = this.c.k();
        int iG = this.c.g();
        int childCount = getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int iE = this.c.e(childAt);
            if (this.c.b(childAt) > iK && iE < iG) {
                if (iE >= iK || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final void i(A0 a2, I0 i3, boolean z10) {
        int iG;
        int iM = m(Integer.MIN_VALUE);
        if (iM != Integer.MIN_VALUE && (iG = this.c.g() - iM) > 0) {
            int i10 = iG - (-scrollBy(-iG, a2, i3));
            if (!z10 || i10 <= 0) {
                return;
            }
            this.c.o(i10);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final boolean isAutoMeasureEnabled() {
        return this.f13404n != 0;
    }

    public final boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final boolean isLayoutReversed() {
        return this.f13400h;
    }

    public final void j(A0 a2, I0 i3, boolean z10) {
        int iK;
        int iN = n(Integer.MAX_VALUE);
        if (iN != Integer.MAX_VALUE && (iK = iN - this.c.k()) > 0) {
            int iScrollBy = iK - scrollBy(iK, a2, i3);
            if (!z10 || iScrollBy <= 0) {
                return;
            }
            this.c.o(-iScrollBy);
        }
    }

    public final int k() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    public final int l() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public final int m(int i3) {
        int iH = this.f13395b[0].h(i3);
        for (int i10 = 1; i10 < this.f13394a; i10++) {
            int iH2 = this.f13395b[i10].h(i3);
            if (iH2 > iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    public final int n(int i3) {
        int iJ = this.f13395b[0].j(i3);
        for (int i10 = 1; i10 < this.f13394a; i10++) {
            int iJ2 = this.f13395b[i10].j(i3);
            if (iJ2 < iJ) {
                iJ = iJ2;
            }
        }
        return iJ;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0039  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050 A[LOOP:0: B:25:0x003f->B:29:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0053 A[EDGE_INSN: B:30:0x0053->B:31:0x0054 BREAK  A[LOOP:0: B:25:0x003f->B:29:0x0050]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077 A[LOOP:1: B:34:0x0066->B:38:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0054 A[EDGE_INSN: B:64:0x0054->B:31:0x0054 BREAK  A[LOOP:0: B:25:0x003f->B:29:0x0050], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x007b A[EDGE_INSN: B:66:0x007b->B:40:0x007b BREAK  A[LOOP:1: B:34:0x0066->B:38:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public final void o(int i3, int i10, int i11) {
        int i12;
        int i13;
        X1.b bVar;
        int[] iArr;
        int iL;
        ArrayList arrayList;
        T0 t3;
        int size;
        int i14;
        int i15;
        int size2;
        int iL2 = this.f13401i ? l() : k();
        if (i11 == 8) {
            if (i3 < i10) {
                i12 = i10 + 1;
            } else {
                i12 = i3 + 1;
                i13 = i10;
            }
            bVar = this.f13403m;
            iArr = (int[]) bVar.f5600b;
            if (iArr != null && i13 < iArr.length) {
                arrayList = (ArrayList) bVar.c;
                if (arrayList != null) {
                    if (arrayList == null) {
                        size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 >= 0) {
                                t3 = null;
                                break;
                            }
                            t3 = (T0) ((ArrayList) bVar.c).get(size2);
                            if (t3.f13415a == i13) {
                                break;
                            } else {
                                size2--;
                            }
                        }
                    } else {
                        t3 = null;
                        break;
                    }
                    if (t3 != null) {
                        ((ArrayList) bVar.c).remove(t3);
                    }
                    size = ((ArrayList) bVar.c).size();
                    i14 = 0;
                    while (true) {
                        if (i14 < size) {
                            i14 = -1;
                            break;
                        } else if (((T0) ((ArrayList) bVar.c).get(i14)).f13415a >= i13) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                    if (i14 != -1) {
                        T0 t8 = (T0) ((ArrayList) bVar.c).get(i14);
                        ((ArrayList) bVar.c).remove(i14);
                        i15 = t8.f13415a;
                    } else {
                        i15 = -1;
                    }
                } else {
                    i15 = -1;
                }
                if (i15 == -1) {
                    int[] iArr2 = (int[]) bVar.f5600b;
                    Arrays.fill(iArr2, i13, iArr2.length, -1);
                    int length = ((int[]) bVar.f5600b).length;
                } else {
                    Arrays.fill((int[]) bVar.f5600b, i13, Math.min(i15 + 1, ((int[]) bVar.f5600b).length), -1);
                }
            }
            if (i11 != 1) {
                bVar.D(i3, i10);
            } else if (i11 != 2) {
                bVar.E(i3, i10);
            } else if (i11 == 8) {
                bVar.E(i3, 1);
                bVar.D(i10, 1);
            }
            if (i12 <= iL2) {
                return;
            }
            if (this.f13401i) {
                iL = k();
            } else {
                iL = l();
            }
            if (i13 <= iL) {
                requestLayout();
            }
        }
        i12 = i3 + i10;
        i13 = i3;
        bVar = this.f13403m;
        iArr = (int[]) bVar.f5600b;
        if (iArr != null) {
            arrayList = (ArrayList) bVar.c;
            if (arrayList != null) {
                if (arrayList == null) {
                    size2 = arrayList.size() - 1;
                    while (true) {
                        if (size2 >= 0) {
                            t3 = null;
                            break;
                        }
                        t3 = (T0) ((ArrayList) bVar.c).get(size2);
                        if (t3.f13415a == i13) {
                            break;
                            break;
                        }
                        size2--;
                    }
                } else {
                    t3 = null;
                    break;
                }
                if (t3 != null) {
                    ((ArrayList) bVar.c).remove(t3);
                }
                size = ((ArrayList) bVar.c).size();
                i14 = 0;
                while (true) {
                    if (i14 < size) {
                        i14 = -1;
                        break;
                    } else {
                        if (((T0) ((ArrayList) bVar.c).get(i14)).f13415a >= i13) {
                            break;
                            break;
                        }
                        i14++;
                    }
                }
                if (i14 != -1) {
                    T0 t10 = (T0) ((ArrayList) bVar.c).get(i14);
                    ((ArrayList) bVar.c).remove(i14);
                    i15 = t10.f13415a;
                } else {
                    i15 = -1;
                }
            } else {
                i15 = -1;
            }
            if (i15 == -1) {
                int[] iArr3 = (int[]) bVar.f5600b;
                Arrays.fill(iArr3, i13, iArr3.length, -1);
                int length2 = ((int[]) bVar.f5600b).length;
            } else {
                Arrays.fill((int[]) bVar.f5600b, i13, Math.min(i15 + 1, ((int[]) bVar.f5600b).length), -1);
            }
        }
        if (i11 != 1) {
            bVar.D(i3, i10);
        } else if (i11 != 2) {
            bVar.E(i3, i10);
        } else if (i11 == 8) {
            bVar.E(i3, 1);
            bVar.D(i10, 1);
        }
        if (i12 <= iL2) {
            return;
        }
        if (this.f13401i) {
            iL = k();
        } else {
            iL = l();
        }
        if (i13 <= iL) {
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void offsetChildrenHorizontal(int i3) {
        super.offsetChildrenHorizontal(i3);
        for (int i10 = 0; i10 < this.f13394a; i10++) {
            androidx.collection.m mVar = this.f13395b[i10];
            int i11 = mVar.f8060b;
            if (i11 != Integer.MIN_VALUE) {
                mVar.f8060b = i11 + i3;
            }
            int i12 = mVar.c;
            if (i12 != Integer.MIN_VALUE) {
                mVar.c = i12 + i3;
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void offsetChildrenVertical(int i3) {
        super.offsetChildrenVertical(i3);
        for (int i10 = 0; i10 < this.f13394a; i10++) {
            androidx.collection.m mVar = this.f13395b[i10];
            int i11 = mVar.f8060b;
            if (i11 != Integer.MIN_VALUE) {
                mVar.f8060b = i11 + i3;
            }
            int i12 = mVar.c;
            if (i12 != Integer.MIN_VALUE) {
                mVar.c = i12 + i3;
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onAdapterChanged(AbstractC0979f0 abstractC0979f0, AbstractC0979f0 abstractC0979f1) {
        this.f13403m.s();
        for (int i3 = 0; i3 < this.f13394a; i3++) {
            this.f13395b[i3].b();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onDetachedFromWindow(RecyclerView recyclerView, A0 a2) {
        onDetachedFromWindow(recyclerView);
        removeCallbacks(this.f13412v);
        for (int i3 = 0; i3 < this.f13394a; i3++) {
            this.f13395b[i3].b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0031  */
    /* JADX WARN: Code duplicated, block: B:29:0x003c  */
    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final View onFocusSearchFailed(View view, int i3, A0 a2, I0 i10) {
        View viewFindContainingItemView;
        int i11;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        x();
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 17) {
                    if (i3 != 33) {
                        if (i3 == 66 ? this.f13397e == 0 : !(i3 != 130 || this.f13397e != 1)) {
                            i11 = 1;
                        }
                    } else if (this.f13397e == 1) {
                        i11 = -1;
                    }
                    i11 = Integer.MIN_VALUE;
                } else if (this.f13397e == 0) {
                    i11 = -1;
                } else {
                    i11 = Integer.MIN_VALUE;
                }
            } else if (this.f13397e != 1 && isLayoutRTL()) {
                i11 = -1;
            } else {
                i11 = 1;
            }
        } else if (this.f13397e != 1 && isLayoutRTL()) {
            i11 = 1;
        } else {
            i11 = -1;
        }
        if (i11 == Integer.MIN_VALUE) {
            return null;
        }
        S0 s10 = (S0) viewFindContainingItemView.getLayoutParams();
        s10.getClass();
        androidx.collection.m mVar = s10.f13393e;
        int iL = i11 == 1 ? l() : k();
        z(iL, i10);
        y(i11);
        N n6 = this.f13399g;
        n6.c = n6.f13358d + iL;
        n6.f13357b = (int) (this.c.l() * 0.33333334f);
        n6.f13362h = true;
        n6.f13356a = false;
        f(a2, n6, i10);
        this.f13405o = this.f13401i;
        View viewI = mVar.i(iL, i11);
        if (viewI != null && viewI != viewFindContainingItemView) {
            return viewI;
        }
        if (s(i11)) {
            for (int i12 = this.f13394a - 1; i12 >= 0; i12--) {
                View viewI2 = this.f13395b[i12].i(iL, i11);
                if (viewI2 != null && viewI2 != viewFindContainingItemView) {
                    return viewI2;
                }
            }
        } else {
            for (int i13 = 0; i13 < this.f13394a; i13++) {
                View viewI3 = this.f13395b[i13].i(iL, i11);
                if (viewI3 != null && viewI3 != viewFindContainingItemView) {
                    return viewI3;
                }
            }
        }
        boolean z10 = (this.f13400h ^ true) == (i11 == -1);
        View viewFindViewByPosition = findViewByPosition(z10 ? mVar.d() : mVar.e());
        if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
            return viewFindViewByPosition;
        }
        if (s(i11)) {
            for (int i14 = this.f13394a - 1; i14 >= 0; i14--) {
                if (i14 != mVar.f8062e) {
                    View viewFindViewByPosition2 = findViewByPosition(z10 ? this.f13395b[i14].d() : this.f13395b[i14].e());
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i15 = 0; i15 < this.f13394a; i15++) {
                View viewFindViewByPosition3 = findViewByPosition(z10 ? this.f13395b[i15].d() : this.f13395b[i15].e());
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewH = h(false);
            View viewG = g(false);
            if (viewH == null || viewG == null) {
                return;
            }
            int position = getPosition(viewH);
            int position2 = getPosition(viewG);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onInitializeAccessibilityNodeInfo(A0 a2, I0 i3, o0.e eVar) {
        super.onInitializeAccessibilityNodeInfo(a2, i3, eVar);
        eVar.p("androidx.recyclerview.widget.StaggeredGridLayoutManager");
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onInitializeAccessibilityNodeInfoForItem(A0 a2, I0 i3, View view, o0.e eVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof S0)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, eVar);
            return;
        }
        S0 s10 = (S0) layoutParams;
        if (this.f13397e == 0) {
            androidx.collection.m mVar = s10.f13393e;
            eVar.s(we.h.a(mVar == null ? -1 : mVar.f8062e, 1, -1, -1, false));
        } else {
            androidx.collection.m mVar2 = s10.f13393e;
            eVar.s(we.h.a(-1, -1, mVar2 == null ? -1 : mVar2.f8062e, 1, false));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onItemsAdded(RecyclerView recyclerView, int i3, int i10) {
        o(i3, i10, 1);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onItemsChanged(RecyclerView recyclerView) {
        this.f13403m.s();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onItemsMoved(RecyclerView recyclerView, int i3, int i10, int i11) {
        o(i3, i10, 8);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onItemsRemoved(RecyclerView recyclerView, int i3, int i10) {
        o(i3, i10, 2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onItemsUpdated(RecyclerView recyclerView, int i3, int i10, Object obj) {
        o(i3, i10, 4);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onLayoutChildren(A0 a2, I0 i3) {
        r(a2, i3, true);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onLayoutCompleted(I0 i3) {
        this.k = -1;
        this.f13402l = Integer.MIN_VALUE;
        this.f13407q = null;
        this.f13409s.a();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof U0) {
            U0 u3 = (U0) parcelable;
            this.f13407q = u3;
            if (this.k != -1) {
                u3.f13418a = -1;
                u3.f13419b = -1;
                u3.f13420d = null;
                u3.c = 0;
                u3.f13421e = 0;
                u3.f13422f = null;
                u3.f13423g = null;
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final Parcelable onSaveInstanceState() {
        int iJ;
        int iK;
        int[] iArr;
        U0 u3 = this.f13407q;
        if (u3 != null) {
            U0 u5 = new U0();
            u5.c = u3.c;
            u5.f13418a = u3.f13418a;
            u5.f13419b = u3.f13419b;
            u5.f13420d = u3.f13420d;
            u5.f13421e = u3.f13421e;
            u5.f13422f = u3.f13422f;
            u5.f13424h = u3.f13424h;
            u5.f13425i = u3.f13425i;
            u5.j = u3.j;
            u5.f13423g = u3.f13423g;
            return u5;
        }
        U0 u9 = new U0();
        u9.f13424h = this.f13400h;
        u9.f13425i = this.f13405o;
        u9.j = this.f13406p;
        X1.b bVar = this.f13403m;
        if (bVar == null || (iArr = (int[]) bVar.f5600b) == null) {
            u9.f13421e = 0;
        } else {
            u9.f13422f = iArr;
            u9.f13421e = iArr.length;
            u9.f13423g = (ArrayList) bVar.c;
        }
        if (getChildCount() <= 0) {
            u9.f13418a = -1;
            u9.f13419b = -1;
            u9.c = 0;
            return u9;
        }
        u9.f13418a = this.f13405o ? l() : k();
        View viewG = this.f13401i ? g(true) : h(true);
        u9.f13419b = viewG != null ? getPosition(viewG) : -1;
        int i3 = this.f13394a;
        u9.c = i3;
        u9.f13420d = new int[i3];
        for (int i10 = 0; i10 < this.f13394a; i10++) {
            if (this.f13405o) {
                iJ = this.f13395b[i10].h(Integer.MIN_VALUE);
                if (iJ != Integer.MIN_VALUE) {
                    iK = this.c.g();
                    iJ -= iK;
                }
            } else {
                iJ = this.f13395b[i10].j(Integer.MIN_VALUE);
                if (iJ != Integer.MIN_VALUE) {
                    iK = this.c.k();
                    iJ -= iK;
                }
            }
            u9.f13420d[i10] = iJ;
        }
        return u9;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onScrollStateChanged(int i3) {
        if (i3 == 0) {
            d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x002c A[SYNTHETIC] */
    public final View p() {
        boolean z10;
        boolean z11;
        int childCount = getChildCount();
        int i3 = childCount - 1;
        BitSet bitSet = new BitSet(this.f13394a);
        bitSet.set(0, this.f13394a, true);
        byte b10 = (this.f13397e == 1 && isLayoutRTL()) ? (byte) 1 : (byte) -1;
        if (this.f13401i) {
            childCount = -1;
        } else {
            i3 = 0;
        }
        int i10 = i3 < childCount ? 1 : -1;
        while (i3 != childCount) {
            View childAt = getChildAt(i3);
            S0 s10 = (S0) childAt.getLayoutParams();
            if (bitSet.get(s10.f13393e.f8062e)) {
                androidx.collection.m mVar = s10.f13393e;
                if (this.f13401i) {
                    int i11 = mVar.c;
                    if (i11 == Integer.MIN_VALUE) {
                        mVar.a();
                        i11 = mVar.c;
                    }
                    if (i11 < this.c.g()) {
                        ((S0) ((View) AbstractC1141j.k(1, (ArrayList) mVar.f8063f)).getLayoutParams()).getClass();
                        return childAt;
                    }
                } else {
                    int i12 = mVar.f8060b;
                    ArrayList arrayList = (ArrayList) mVar.f8063f;
                    if (i12 == Integer.MIN_VALUE) {
                        View view = (View) arrayList.get(0);
                        S0 s11 = (S0) view.getLayoutParams();
                        mVar.f8060b = ((StaggeredGridLayoutManager) mVar.f8064g).c.e(view);
                        s11.getClass();
                        i12 = mVar.f8060b;
                    }
                    if (i12 > this.c.k()) {
                        ((S0) ((View) arrayList.get(0)).getLayoutParams()).getClass();
                        return childAt;
                    }
                }
                bitSet.clear(s10.f13393e.f8062e);
            }
            i3 += i10;
            if (i3 != childCount) {
                View childAt2 = getChildAt(i3);
                if (this.f13401i) {
                    int iB = this.c.b(childAt);
                    int iB2 = this.c.b(childAt2);
                    if (iB >= iB2) {
                        if (iB == iB2) {
                            if (s10.f13393e.f8062e - ((S0) childAt2.getLayoutParams()).f13393e.f8062e < 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (b10 < 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z10 != z11) {
                            }
                        } else {
                            continue;
                        }
                    }
                    return childAt;
                }
                int iE = this.c.e(childAt);
                int iE2 = this.c.e(childAt2);
                if (iE <= iE2) {
                    if (iE == iE2) {
                        if (s10.f13393e.f8062e - ((S0) childAt2.getLayoutParams()).f13393e.f8062e < 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (b10 < 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z10 != z11) {
                        }
                    } else {
                        continue;
                    }
                }
                return childAt;
            }
        }
        return null;
    }

    public final void q(View view, int i3, int i10) {
        Rect rect = this.f13408r;
        calculateItemDecorationsForChild(view, rect);
        S0 s10 = (S0) view.getLayoutParams();
        int iB = B(i3, ((ViewGroup.MarginLayoutParams) s10).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) s10).rightMargin + rect.right);
        int iB2 = B(i10, ((ViewGroup.MarginLayoutParams) s10).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) s10).bottomMargin + rect.bottom);
        if (shouldMeasureChild(view, iB, iB2, s10)) {
            view.measure(iB, iB2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:133:0x0209  */
    /* JADX WARN: Code duplicated, block: B:251:0x0415  */
    /* JADX WARN: Code duplicated, block: B:262:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x01fc A[SYNTHETIC] */
    public final void r(A0 a2, I0 i3, boolean z10) {
        boolean z11;
        U0 u3;
        int childCount;
        int i10;
        int position;
        int position2;
        int childCount2;
        int i11;
        boolean z12;
        U0 u5 = this.f13407q;
        R0 r3 = this.f13409s;
        if (!(u5 == null && this.k == -1) && i3.b() == 0) {
            removeAndRecycleAllViews(a2);
            r3.a();
            return;
        }
        boolean z13 = r3.f13389e;
        StaggeredGridLayoutManager staggeredGridLayoutManager = r3.f13391g;
        boolean z14 = (z13 && this.k == -1 && this.f13407q == null) ? false : true;
        X1.b bVar = this.f13403m;
        if (z14) {
            r3.a();
            U0 u9 = this.f13407q;
            if (u9 != null) {
                int i12 = u9.c;
                if (i12 > 0) {
                    if (i12 == this.f13394a) {
                        for (int i13 = 0; i13 < this.f13394a; i13++) {
                            this.f13395b[i13].b();
                            U0 u10 = this.f13407q;
                            int iG = u10.f13420d[i13];
                            if (iG != Integer.MIN_VALUE) {
                                iG += u10.f13425i ? this.c.g() : this.c.k();
                            }
                            androidx.collection.m mVar = this.f13395b[i13];
                            mVar.f8060b = iG;
                            mVar.c = iG;
                        }
                    } else {
                        u9.f13420d = null;
                        u9.c = 0;
                        u9.f13421e = 0;
                        u9.f13422f = null;
                        u9.f13423g = null;
                        u9.f13418a = u9.f13419b;
                    }
                }
                U0 u11 = this.f13407q;
                this.f13406p = u11.j;
                boolean z15 = u11.f13424h;
                assertNotInLayoutOrScroll(null);
                U0 u12 = this.f13407q;
                if (u12 != null && u12.f13424h != z15) {
                    u12.f13424h = z15;
                }
                this.f13400h = z15;
                requestLayout();
                x();
                U0 u13 = this.f13407q;
                int i14 = u13.f13418a;
                if (i14 != -1) {
                    this.k = i14;
                    r3.c = u13.f13425i;
                } else {
                    r3.c = this.f13401i;
                }
                if (u13.f13421e > 1) {
                    bVar.f5600b = u13.f13422f;
                    bVar.c = u13.f13423g;
                }
            } else {
                x();
                r3.c = this.f13401i;
            }
            if (i3.f13318g || (i11 = this.k) == -1) {
                if (this.f13405o) {
                    int iB = i3.b();
                    childCount2 = getChildCount() - 1;
                    while (true) {
                        if (childCount2 < 0) {
                            position2 = 0;
                            break;
                        }
                        position2 = getPosition(getChildAt(childCount2));
                        if (position2 < 0 && position2 < iB) {
                            break;
                        } else {
                            childCount2--;
                        }
                    }
                } else {
                    int iB2 = i3.b();
                    childCount = getChildCount();
                    i10 = 0;
                    while (true) {
                        if (i10 >= childCount) {
                            position2 = 0;
                            break;
                        }
                        position = getPosition(getChildAt(i10));
                        if (position < 0 && position < iB2) {
                            position2 = position;
                            break;
                        }
                        i10++;
                    }
                }
                r3.f13386a = position2;
                r3.f13387b = Integer.MIN_VALUE;
            } else if (i11 < 0 || i11 >= i3.b()) {
                this.k = -1;
                this.f13402l = Integer.MIN_VALUE;
                if (this.f13405o) {
                    int iB3 = i3.b();
                    childCount2 = getChildCount() - 1;
                    while (true) {
                        if (childCount2 < 0) {
                            position2 = 0;
                            break;
                        } else {
                            position2 = getPosition(getChildAt(childCount2));
                            if (position2 < 0) {
                            }
                            childCount2--;
                        }
                    }
                } else {
                    int iB4 = i3.b();
                    childCount = getChildCount();
                    i10 = 0;
                    while (true) {
                        if (i10 >= childCount) {
                            position2 = 0;
                            break;
                        } else {
                            position = getPosition(getChildAt(i10));
                            if (position < 0) {
                            }
                            i10++;
                        }
                    }
                }
                r3.f13386a = position2;
                r3.f13387b = Integer.MIN_VALUE;
            } else {
                U0 u14 = this.f13407q;
                if (u14 == null || u14.f13418a == -1 || u14.c < 1) {
                    View viewFindViewByPosition = findViewByPosition(this.k);
                    if (viewFindViewByPosition != null) {
                        r3.f13386a = this.f13401i ? l() : k();
                        if (this.f13402l != Integer.MIN_VALUE) {
                            if (r3.c) {
                                r3.f13387b = (this.c.g() - this.f13402l) - this.c.b(viewFindViewByPosition);
                            } else {
                                r3.f13387b = (this.c.k() + this.f13402l) - this.c.e(viewFindViewByPosition);
                            }
                        } else if (this.c.c(viewFindViewByPosition) > this.c.l()) {
                            r3.f13387b = r3.c ? this.c.g() : this.c.k();
                        } else {
                            int iE = this.c.e(viewFindViewByPosition) - this.c.k();
                            if (iE < 0) {
                                r3.f13387b = -iE;
                            } else {
                                int iG2 = this.c.g() - this.c.b(viewFindViewByPosition);
                                if (iG2 < 0) {
                                    r3.f13387b = iG2;
                                } else {
                                    r3.f13387b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i15 = this.k;
                        r3.f13386a = i15;
                        int i16 = this.f13402l;
                        if (i16 == Integer.MIN_VALUE) {
                            if (getChildCount() != 0) {
                                if ((i15 < k()) != this.f13401i) {
                                    z12 = false;
                                } else {
                                    z12 = true;
                                }
                            } else if (this.f13401i) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            r3.c = z12;
                            r3.f13387b = z12 ? staggeredGridLayoutManager.c.g() : staggeredGridLayoutManager.c.k();
                        } else if (r3.c) {
                            r3.f13387b = staggeredGridLayoutManager.c.g() - i16;
                        } else {
                            r3.f13387b = staggeredGridLayoutManager.c.k() + i16;
                        }
                        r3.f13388d = true;
                    }
                } else {
                    r3.f13387b = Integer.MIN_VALUE;
                    r3.f13386a = this.k;
                }
            }
            r3.f13389e = true;
        }
        if (this.f13407q == null && this.k == -1 && (r3.c != this.f13405o || isLayoutRTL() != this.f13406p)) {
            bVar.s();
            r3.f13388d = true;
        }
        if (getChildCount() > 0 && ((u3 = this.f13407q) == null || u3.c < 1)) {
            if (r3.f13388d) {
                for (int i17 = 0; i17 < this.f13394a; i17++) {
                    this.f13395b[i17].b();
                    int i18 = r3.f13387b;
                    if (i18 != Integer.MIN_VALUE) {
                        androidx.collection.m mVar2 = this.f13395b[i17];
                        mVar2.f8060b = i18;
                        mVar2.c = i18;
                    }
                }
            } else if (z14 || r3.f13390f == null) {
                for (int i19 = 0; i19 < this.f13394a; i19++) {
                    androidx.collection.m mVar3 = this.f13395b[i19];
                    boolean z16 = this.f13401i;
                    int i20 = r3.f13387b;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) mVar3.f8064g;
                    int iH = z16 ? mVar3.h(Integer.MIN_VALUE) : mVar3.j(Integer.MIN_VALUE);
                    mVar3.b();
                    if (iH != Integer.MIN_VALUE && ((!z16 || iH >= staggeredGridLayoutManager2.c.g()) && (z16 || iH <= staggeredGridLayoutManager2.c.k()))) {
                        if (i20 != Integer.MIN_VALUE) {
                            iH += i20;
                        }
                        mVar3.c = iH;
                        mVar3.f8060b = iH;
                    }
                }
                androidx.collection.m[] mVarArr = this.f13395b;
                int length = mVarArr.length;
                int[] iArr = r3.f13390f;
                if (iArr == null || iArr.length < length) {
                    r3.f13390f = new int[staggeredGridLayoutManager.f13395b.length];
                }
                for (int i21 = 0; i21 < length; i21++) {
                    r3.f13390f[i21] = mVarArr[i21].j(Integer.MIN_VALUE);
                }
            } else {
                for (int i22 = 0; i22 < this.f13394a; i22++) {
                    androidx.collection.m mVar4 = this.f13395b[i22];
                    mVar4.b();
                    int i23 = r3.f13390f[i22];
                    mVar4.f8060b = i23;
                    mVar4.c = i23;
                }
            }
        }
        detachAndScrapAttachedViews(a2);
        N n6 = this.f13399g;
        n6.f13356a = false;
        int iL = this.f13396d.l();
        this.f13398f = iL / this.f13394a;
        View.MeasureSpec.makeMeasureSpec(iL, this.f13396d.i());
        z(r3.f13386a, i3);
        if (r3.c) {
            y(-1);
            f(a2, n6, i3);
            y(1);
            n6.c = r3.f13386a + n6.f13358d;
            f(a2, n6, i3);
        } else {
            y(1);
            f(a2, n6, i3);
            y(-1);
            n6.c = r3.f13386a + n6.f13358d;
            f(a2, n6, i3);
        }
        if (this.f13396d.i() != 1073741824) {
            int childCount3 = getChildCount();
            float fMax = CropImageView.DEFAULT_ASPECT_RATIO;
            for (int i24 = 0; i24 < childCount3; i24++) {
                View childAt = getChildAt(i24);
                float fC = this.f13396d.c(childAt);
                if (fC >= fMax) {
                    ((S0) childAt.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i25 = this.f13398f;
            int iRound = Math.round(fMax * this.f13394a);
            if (this.f13396d.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.f13396d.l());
            }
            this.f13398f = iRound / this.f13394a;
            View.MeasureSpec.makeMeasureSpec(iRound, this.f13396d.i());
            if (this.f13398f != i25) {
                for (int i26 = 0; i26 < childCount3; i26++) {
                    View childAt2 = getChildAt(i26);
                    S0 s10 = (S0) childAt2.getLayoutParams();
                    s10.getClass();
                    if (isLayoutRTL() && this.f13397e == 1) {
                        int i27 = -((this.f13394a - 1) - s10.f13393e.f8062e);
                        childAt2.offsetLeftAndRight((this.f13398f * i27) - (i27 * i25));
                    } else {
                        int i28 = s10.f13393e.f8062e;
                        int i29 = this.f13398f * i28;
                        int i30 = i28 * i25;
                        if (this.f13397e == 1) {
                            childAt2.offsetLeftAndRight(i29 - i30);
                        } else {
                            childAt2.offsetTopAndBottom(i29 - i30);
                        }
                    }
                }
            }
        }
        if (getChildCount() > 0) {
            if (this.f13401i) {
                i(a2, i3, true);
                j(a2, i3, false);
            } else {
                j(a2, i3, true);
                i(a2, i3, false);
            }
        }
        if (z10 && !i3.f13318g && this.f13404n != 0 && getChildCount() > 0 && p() != null) {
            removeCallbacks(this.f13412v);
            z11 = d();
        }
        if (i3.f13318g) {
            r3.a();
        }
        this.f13405o = r3.c;
        this.f13406p = isLayoutRTL();
        if (z11) {
            r3.a();
            r(a2, i3, false);
        }
    }

    public final boolean s(int i3) {
        if (this.f13397e == 0) {
            return (i3 == -1) != this.f13401i;
        }
        return ((i3 == -1) == this.f13401i) == isLayoutRTL();
    }

    public final int scrollBy(int i3, A0 a2, I0 i10) {
        if (getChildCount() == 0 || i3 == 0) {
            return 0;
        }
        t(i3, i10);
        N n6 = this.f13399g;
        int iF = f(a2, n6, i10);
        if (n6.f13357b >= iF) {
            i3 = i3 < 0 ? -iF : iF;
        }
        this.c.o(-i3);
        this.f13405o = this.f13401i;
        n6.f13357b = 0;
        u(a2, n6);
        return i3;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int scrollHorizontallyBy(int i3, A0 a2, I0 i10) {
        return scrollBy(i3, a2, i10);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void scrollToPosition(int i3) {
        U0 u3 = this.f13407q;
        if (u3 != null && u3.f13418a != i3) {
            u3.f13420d = null;
            u3.c = 0;
            u3.f13418a = -1;
            u3.f13419b = -1;
        }
        this.k = i3;
        this.f13402l = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int scrollVerticallyBy(int i3, A0 a2, I0 i10) {
        return scrollBy(i3, a2, i10);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void setMeasuredDimension(Rect rect, int i3, int i10) {
        int iChooseSize;
        int iChooseSize2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.f13397e == 1) {
            iChooseSize2 = AbstractC1004s0.chooseSize(i10, rect.height() + paddingBottom, getMinimumHeight());
            iChooseSize = AbstractC1004s0.chooseSize(i3, (this.f13398f * this.f13394a) + paddingRight, getMinimumWidth());
        } else {
            iChooseSize = AbstractC1004s0.chooseSize(i3, rect.width() + paddingRight, getMinimumWidth());
            iChooseSize2 = AbstractC1004s0.chooseSize(i10, (this.f13398f * this.f13394a) + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void smoothScrollToPosition(RecyclerView recyclerView, I0 i3, int i10) {
        U u3 = new U(recyclerView.getContext());
        u3.setTargetPosition(i10);
        startSmoothScroll(u3);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final boolean supportsPredictiveItemAnimations() {
        return this.f13407q == null;
    }

    public final void t(int i3, I0 i10) {
        int iK;
        int i11;
        if (i3 > 0) {
            iK = l();
            i11 = 1;
        } else {
            iK = k();
            i11 = -1;
        }
        N n6 = this.f13399g;
        n6.f13356a = true;
        z(iK, i10);
        y(i11);
        n6.c = iK + n6.f13358d;
        n6.f13357b = Math.abs(i3);
    }

    public final void u(A0 a2, N n6) {
        int iMin;
        if (!n6.f13356a || n6.f13363i) {
            return;
        }
        if (n6.f13357b == 0) {
            if (n6.f13359e == -1) {
                v(n6.f13361g, a2);
                return;
            } else {
                w(n6.f13360f, a2);
                return;
            }
        }
        int i3 = 1;
        if (n6.f13359e == -1) {
            int i10 = n6.f13360f;
            int iJ = this.f13395b[0].j(i10);
            while (i3 < this.f13394a) {
                int iJ2 = this.f13395b[i3].j(i10);
                if (iJ2 > iJ) {
                    iJ = iJ2;
                }
                i3++;
            }
            int i11 = i10 - iJ;
            v(i11 < 0 ? n6.f13361g : n6.f13361g - Math.min(i11, n6.f13357b), a2);
            return;
        }
        int i12 = n6.f13361g;
        int iH = this.f13395b[0].h(i12);
        while (i3 < this.f13394a) {
            int iH2 = this.f13395b[i3].h(i12);
            if (iH2 < iH) {
                iH = iH2;
            }
            i3++;
        }
        int i13 = iH - n6.f13361g;
        if (i13 < 0) {
            iMin = n6.f13360f;
        } else {
            iMin = Math.min(i13, n6.f13357b) + n6.f13360f;
        }
        w(iMin, a2);
    }

    public final void v(int i3, A0 a2) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.c.e(childAt) < i3 || this.c.n(childAt) < i3) {
                return;
            }
            S0 s10 = (S0) childAt.getLayoutParams();
            s10.getClass();
            if (((ArrayList) s10.f13393e.f8063f).size() == 1) {
                return;
            }
            androidx.collection.m mVar = s10.f13393e;
            ArrayList arrayList = (ArrayList) mVar.f8063f;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            S0 s11 = (S0) view.getLayoutParams();
            s11.f13393e = null;
            if (s11.f13536a.isRemoved() || s11.f13536a.isUpdated()) {
                mVar.f8061d -= ((StaggeredGridLayoutManager) mVar.f8064g).c.c(view);
            }
            if (size == 1) {
                mVar.f8060b = Integer.MIN_VALUE;
            }
            mVar.c = Integer.MIN_VALUE;
            removeAndRecycleView(childAt, a2);
        }
    }

    public final void w(int i3, A0 a2) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.c.b(childAt) > i3 || this.c.m(childAt) > i3) {
                return;
            }
            S0 s10 = (S0) childAt.getLayoutParams();
            s10.getClass();
            if (((ArrayList) s10.f13393e.f8063f).size() == 1) {
                return;
            }
            androidx.collection.m mVar = s10.f13393e;
            ArrayList arrayList = (ArrayList) mVar.f8063f;
            View view = (View) arrayList.remove(0);
            S0 s11 = (S0) view.getLayoutParams();
            s11.f13393e = null;
            if (arrayList.size() == 0) {
                mVar.c = Integer.MIN_VALUE;
            }
            if (s11.f13536a.isRemoved() || s11.f13536a.isUpdated()) {
                mVar.f8061d -= ((StaggeredGridLayoutManager) mVar.f8064g).c.c(view);
            }
            mVar.f8060b = Integer.MIN_VALUE;
            removeAndRecycleView(childAt, a2);
        }
    }

    public final void x() {
        if (this.f13397e == 1 || !isLayoutRTL()) {
            this.f13401i = this.f13400h;
        } else {
            this.f13401i = !this.f13400h;
        }
    }

    public final void y(int i3) {
        N n6 = this.f13399g;
        n6.f13359e = i3;
        n6.f13358d = this.f13401i != (i3 == -1) ? -1 : 1;
    }

    public final void z(int i3, I0 i10) {
        int iL;
        int iL2;
        int i11;
        N n6 = this.f13399g;
        boolean z10 = false;
        n6.f13357b = 0;
        n6.c = i3;
        if (!isSmoothScrolling() || (i11 = i10.f13313a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.f13401i == (i11 < i3)) {
                iL = this.c.l();
                iL2 = 0;
            } else {
                iL2 = this.c.l();
                iL = 0;
            }
        }
        if (getClipToPadding()) {
            n6.f13360f = this.c.k() - iL2;
            n6.f13361g = this.c.g() + iL;
        } else {
            n6.f13361g = this.c.f() + iL;
            n6.f13360f = -iL2;
        }
        n6.f13362h = false;
        n6.f13356a = true;
        if (this.c.i() == 0 && this.c.f() == 0) {
            z10 = true;
        }
        n6.f13363i = z10;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final C1006t0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new S0((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new S0(layoutParams);
    }
}
