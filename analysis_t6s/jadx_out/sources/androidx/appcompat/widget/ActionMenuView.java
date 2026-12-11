package androidx.appcompat.widget;

import C4.C0171f;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements p167n.i, p167n.x {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public InterfaceC0344p f7592A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p167n.j f7593p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Context f7594q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7595r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7596s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0338m f7597t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C0171f f7598u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p167n.h f7599v;
    public boolean w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f7600y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f7601z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f7600y = (int) (56.0f * f10);
        this.f7601z = (int) (f10 * 4.0f);
        this.f7594q = context;
        this.f7595r = 0;
    }

    public static C0342o j() {
        C0342o c0342o = new C0342o(-2, -2);
        c0342o.f7916a = false;
        ((LinearLayout.LayoutParams) c0342o).gravity = 16;
        return c0342o;
    }

    public static C0342o k(ViewGroup.LayoutParams layoutParams) {
        C0342o c0342o;
        if (layoutParams == null) {
            return j();
        }
        if (layoutParams instanceof C0342o) {
            C0342o c0342o2 = (C0342o) layoutParams;
            c0342o = new C0342o(c0342o2);
            c0342o.f7916a = c0342o2.f7916a;
        } else {
            c0342o = new C0342o(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c0342o).gravity <= 0) {
            ((LinearLayout.LayoutParams) c0342o).gravity = 16;
        }
        return c0342o;
    }

    @Override // p167n.x
    public final void a(p167n.j jVar) {
        this.f7593p = jVar;
    }

    @Override // p167n.i
    public final boolean b(p167n.l lVar) {
        return this.f7593p.q(lVar, null, 0);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0342o;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ C0362y0 generateDefaultLayoutParams() {
        return j();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: g */
    public final C0362y0 generateLayoutParams(AttributeSet attributeSet) {
        return new C0342o(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return j();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return k(layoutParams);
    }

    public Menu getMenu() {
        if (this.f7593p == null) {
            Context context = getContext();
            p167n.j jVar = new p167n.j(context);
            this.f7593p = jVar;
            jVar.f36031e = new p056e1.h(this, 14);
            C0338m c0338m = new C0338m(context);
            this.f7597t = c0338m;
            c0338m.f7898m = true;
            c0338m.f7899n = true;
            p167n.u mVar = this.f7598u;
            if (mVar == null) {
                mVar = new com.facebook.imagepipeline.cache.m(9);
            }
            c0338m.f7892e = mVar;
            this.f7593p.b(c0338m, this.f7594q);
            C0338m c0338m2 = this.f7597t;
            c0338m2.f7895h = this;
            this.f7593p = c0338m2.c;
        }
        return this.f7593p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C0338m c0338m = this.f7597t;
        C0334k c0334k = c0338m.j;
        if (c0334k != null) {
            return c0334k.getDrawable();
        }
        if (c0338m.f7897l) {
            return c0338m.k;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f7595r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ C0362y0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return k(layoutParams);
    }

    public final boolean l(int i3) {
        boolean zA = false;
        if (i3 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i3 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i3);
        if (i3 < getChildCount() && (childAt instanceof InterfaceC0340n)) {
            zA = ((InterfaceC0340n) childAt).a();
        }
        return (i3 <= 0 || !(childAt2 instanceof InterfaceC0340n)) ? zA : ((InterfaceC0340n) childAt2).b() | zA;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0338m c0338m = this.f7597t;
        if (c0338m != null) {
            c0338m.g(false);
            if (this.f7597t.m()) {
                this.f7597t.l();
                this.f7597t.n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0338m c0338m = this.f7597t;
        if (c0338m != null) {
            c0338m.l();
            C0326g c0326g = c0338m.f7906u;
            if (c0326g == null || !c0326g.b()) {
                return;
            }
            c0326g.f36090i.dismiss();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        int width;
        int paddingLeft;
        if (!this.w) {
            super.onLayout(z10, i3, i10, i11, i12);
            return;
        }
        int childCount = getChildCount();
        int i13 = (i12 - i10) / 2;
        int dividerWidth = getDividerWidth();
        int i14 = i11 - i3;
        int paddingRight = (i14 - getPaddingRight()) - getPaddingLeft();
        boolean z11 = C1.f7615a;
        boolean z12 = getLayoutDirection() == 1;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                C0342o c0342o = (C0342o) childAt.getLayoutParams();
                if (c0342o.f7916a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (l(i17)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z12) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c0342o).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c0342o).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i18 = i13 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i18, width, measuredHeight + i18);
                    paddingRight -= measuredWidth;
                    i15 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0342o).leftMargin) + ((LinearLayout.LayoutParams) c0342o).rightMargin;
                    l(i17);
                    i16++;
                }
            }
        }
        if (childCount == 1 && i15 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i19 = (i14 / 2) - (measuredWidth2 / 2);
            int i20 = i13 - (measuredHeight2 / 2);
            childAt2.layout(i19, i20, measuredWidth2 + i19, measuredHeight2 + i20);
            return;
        }
        int i21 = i16 - (i15 ^ 1);
        int iMax = Math.max(0, i21 > 0 ? paddingRight / i21 : 0);
        if (z12) {
            int width2 = getWidth() - getPaddingRight();
            for (int i22 = 0; i22 < childCount; i22++) {
                View childAt3 = getChildAt(i22);
                C0342o c0342o2 = (C0342o) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0342o2.f7916a) {
                    int i23 = width2 - ((LinearLayout.LayoutParams) c0342o2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i24 = i13 - (measuredHeight3 / 2);
                    childAt3.layout(i23 - measuredWidth3, i24, i23, measuredHeight3 + i24);
                    width2 = i23 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c0342o2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i25 = 0; i25 < childCount; i25++) {
            View childAt4 = getChildAt(i25);
            C0342o c0342o3 = (C0342o) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0342o3.f7916a) {
                int i26 = paddingLeft2 + ((LinearLayout.LayoutParams) c0342o3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i27 = i13 - (measuredHeight4 / 2);
                childAt4.layout(i26, i27, i26 + measuredWidth4, measuredHeight4 + i27);
                paddingLeft2 = D0.c.a(measuredWidth4, ((LinearLayout.LayoutParams) c0342o3).rightMargin, iMax, i26);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i3, int i10) {
        int i11;
        int i12;
        ?? r11;
        int i13;
        int i14;
        p167n.j jVar;
        boolean z10 = this.w;
        boolean z11 = View.MeasureSpec.getMode(i3) == 1073741824;
        this.w = z11;
        if (z10 != z11) {
            this.x = 0;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (this.w && (jVar = this.f7593p) != null && size != this.x) {
            this.x = size;
            jVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.w || childCount <= 0) {
            for (int i15 = 0; i15 < childCount; i15++) {
                C0342o c0342o = (C0342o) getChildAt(i15).getLayoutParams();
                ((LinearLayout.LayoutParams) c0342o).rightMargin = 0;
                ((LinearLayout.LayoutParams) c0342o).leftMargin = 0;
            }
            super.onMeasure(i3, i10);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i3);
        int size3 = View.MeasureSpec.getSize(i10);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, paddingBottom, -2);
        int i16 = size2 - paddingRight;
        int i17 = this.f7600y;
        int i18 = i16 / i17;
        int i19 = i16 % i17;
        if (i18 == 0) {
            setMeasuredDimension(i16, 0);
            return;
        }
        int i20 = (i19 / i18) + i17;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i21 = 0;
        int iMax2 = 0;
        int i22 = 0;
        boolean z12 = false;
        int i23 = 0;
        long j = 0;
        while (true) {
            i11 = this.f7601z;
            if (i22 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i22);
            int i24 = size3;
            int i25 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i13 = i20;
            } else {
                boolean z13 = childAt instanceof ActionMenuItemView;
                i21++;
                if (z13) {
                    childAt.setPadding(i11, 0, i11, 0);
                }
                C0342o c0342o2 = (C0342o) childAt.getLayoutParams();
                c0342o2.f7920f = false;
                c0342o2.c = 0;
                c0342o2.f7917b = 0;
                c0342o2.f7918d = false;
                ((LinearLayout.LayoutParams) c0342o2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c0342o2).rightMargin = 0;
                c0342o2.f7919e = z13 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i26 = c0342o2.f7916a ? 1 : i18;
                C0342o c0342o3 = (C0342o) childAt.getLayoutParams();
                int i27 = i18;
                i13 = i20;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i25, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z13 ? (ActionMenuItemView) childAt : null;
                boolean z14 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z15 = z14;
                if (i26 <= 0 || (z14 && i26 < 2)) {
                    i14 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i13 * i26, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i14 = measuredWidth / i13;
                    if (measuredWidth % i13 != 0) {
                        i14++;
                    }
                    if (z15 && i14 < 2) {
                        i14 = 2;
                    }
                }
                c0342o3.f7918d = !c0342o3.f7916a && z15;
                c0342o3.f7917b = i14;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i14 * i13, Pow2.MAX_POW2), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i14);
                if (c0342o2.f7918d) {
                    i23++;
                }
                if (c0342o2.f7916a) {
                    z12 = true;
                }
                i18 = i27 - i14;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i14 == 1) {
                    j |= (long) (1 << i22);
                }
            }
            i22++;
            size3 = i24;
            paddingBottom = i25;
            i20 = i13;
        }
        int i28 = size3;
        int i29 = i18;
        int i30 = i20;
        boolean z16 = z12 && i21 == 2;
        int i31 = i29;
        boolean z17 = false;
        while (true) {
            if (i23 <= 0 || i31 <= 0) {
                i12 = iMax;
                break;
            }
            int i32 = Integer.MAX_VALUE;
            long j2 = 0;
            int i33 = 0;
            int i34 = 0;
            while (i34 < childCount2) {
                int i35 = iMax;
                C0342o c0342o4 = (C0342o) getChildAt(i34).getLayoutParams();
                boolean z18 = z16;
                if (c0342o4.f7918d) {
                    int i36 = c0342o4.f7917b;
                    if (i36 < i32) {
                        j2 = 1 << i34;
                        i32 = i36;
                        i33 = 1;
                    } else if (i36 == i32) {
                        j2 |= 1 << i34;
                        i33++;
                    }
                }
                i34++;
                z16 = z18;
                iMax = i35;
            }
            i12 = iMax;
            boolean z19 = z16;
            j |= j2;
            if (i33 > i31) {
                break;
            }
            int i37 = i32 + 1;
            int i38 = 0;
            while (i38 < childCount2) {
                View childAt2 = getChildAt(i38);
                C0342o c0342o5 = (C0342o) childAt2.getLayoutParams();
                boolean z20 = z12;
                long j3 = 1 << i38;
                if ((j2 & j3) != 0) {
                    if (z19 && c0342o5.f7919e) {
                        r11 = 1;
                        r11 = 1;
                        if (i31 == 1) {
                            childAt2.setPadding(i11 + i30, 0, i11, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c0342o5.f7917b += r11;
                    c0342o5.f7920f = r11;
                    i31--;
                } else if (c0342o5.f7917b == i37) {
                    j |= j3;
                }
                i38++;
                z12 = z20;
            }
            z16 = z19;
            iMax = i12;
            z17 = true;
        }
        boolean z21 = !z12 && i21 == 1;
        if (i31 > 0 && j != 0 && (i31 < i21 - 1 || z21 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z21) {
                if ((j & 1) != 0 && !((C0342o) getChildAt(0).getLayoutParams()).f7919e) {
                    fBitCount -= 0.5f;
                }
                int i39 = childCount2 - 1;
                if ((j & ((long) (1 << i39))) != 0 && !((C0342o) getChildAt(i39).getLayoutParams()).f7919e) {
                    fBitCount -= 0.5f;
                }
            }
            int i40 = fBitCount > CropImageView.DEFAULT_ASPECT_RATIO ? (int) ((i31 * i30) / fBitCount) : 0;
            boolean z22 = z17;
            for (int i41 = 0; i41 < childCount2; i41++) {
                if ((j & ((long) (1 << i41))) != 0) {
                    View childAt3 = getChildAt(i41);
                    C0342o c0342o6 = (C0342o) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0342o6.c = i40;
                        c0342o6.f7920f = true;
                        if (i41 == 0 && !c0342o6.f7919e) {
                            ((LinearLayout.LayoutParams) c0342o6).leftMargin = (-i40) / 2;
                        }
                        z22 = true;
                    } else if (c0342o6.f7916a) {
                        c0342o6.c = i40;
                        c0342o6.f7920f = true;
                        ((LinearLayout.LayoutParams) c0342o6).rightMargin = (-i40) / 2;
                        z22 = true;
                    } else {
                        if (i41 != 0) {
                            ((LinearLayout.LayoutParams) c0342o6).leftMargin = i40 / 2;
                        }
                        if (i41 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c0342o6).rightMargin = i40 / 2;
                        }
                    }
                }
            }
            z17 = z22;
        }
        if (z17) {
            for (int i42 = 0; i42 < childCount2; i42++) {
                View childAt4 = getChildAt(i42);
                C0342o c0342o7 = (C0342o) childAt4.getLayoutParams();
                if (c0342o7.f7920f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0342o7.f7917b * i30) + c0342o7.c, Pow2.MAX_POW2), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i16, mode != 1073741824 ? i12 : i28);
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.f7597t.f7903r = z10;
    }

    public void setOnMenuItemClickListener(InterfaceC0344p interfaceC0344p) {
        this.f7592A = interfaceC0344p;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C0338m c0338m = this.f7597t;
        C0334k c0334k = c0338m.j;
        if (c0334k != null) {
            c0334k.setImageDrawable(drawable);
        } else {
            c0338m.f7897l = true;
            c0338m.k = drawable;
        }
    }

    public void setOverflowReserved(boolean z10) {
        this.f7596s = z10;
    }

    public void setPopupTheme(int i3) {
        if (this.f7595r != i3) {
            this.f7595r = i3;
            if (i3 == 0) {
                this.f7594q = getContext();
            } else {
                this.f7594q = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    public void setPresenter(C0338m c0338m) {
        this.f7597t = c0338m;
        c0338m.f7895h = this;
        this.f7593p = c0338m.c;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0342o(getContext(), attributeSet);
    }
}
