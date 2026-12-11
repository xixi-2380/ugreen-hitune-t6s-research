package com.google.android.material.tabs;

import Q3.l;
import T4.c;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.util.Pools$SimplePool;
import androidx.core.util.e;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import com.google.android.material.internal.k;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.user.LoginActivity;
import com.ugreen.iot.ui.user.Q;
import com.yalantis.ucrop.view.CropImageView;
import f5.b;
import f5.f;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p031c5.g;
import p183o6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class TabLayout extends HorizontalScrollView {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final e f21360N = new e(16);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f21361A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f21362B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f21363C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f21364D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f21365E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f21366F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f21367G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public a f21368H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final TimeInterpolator f21369I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public b f21370J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final ArrayList f21371K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public ValueAnimator f21372L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Pools$SimplePool f21373M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f21375b;
    public f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f5.e f21376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f21380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f21381i;
    public final int j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f21382l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ColorStateList f21383m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f21384n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f21385o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f21386p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f21387q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f21388r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f21389s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f21390t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f21391u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f21392v;
    public final int w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f21393y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f21394z;

    public TabLayout(Context context, AttributeSet attributeSet) {
        super(p112i5.a.a(context, attributeSet, R.attr.tabStyle, R.style.Widget_Design_TabLayout), attributeSet, R.attr.tabStyle);
        this.f21374a = -1;
        this.f21375b = new ArrayList();
        this.k = -1;
        this.f21386p = 0;
        this.f21390t = Integer.MAX_VALUE;
        this.f21365E = -1;
        this.f21371K = new ArrayList();
        this.f21373M = new Pools$SimplePool(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        f5.e eVar = new f5.e(this, context2);
        this.f21376d = eVar;
        super.addView(eVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayH = k.h(context2, attributeSet, F4.a.f1690I, R.attr.tabStyle, R.style.Widget_Design_TabLayout, 24);
        ColorStateList colorStateListE = c.e(getBackground());
        if (colorStateListE != null) {
            g gVar = new g();
            gVar.k(colorStateListE);
            gVar.i(context2);
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            gVar.j(W.e(this));
            setBackground(gVar);
        }
        setSelectedTabIndicator(com.ugreen.unisdk.h6magic.custom.ota.a.y(context2, typedArrayH, 5));
        setSelectedTabIndicatorColor(typedArrayH.getColor(8, 0));
        eVar.b(typedArrayH.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(typedArrayH.getInt(10, 0));
        setTabIndicatorAnimationMode(typedArrayH.getInt(7, 0));
        setTabIndicatorFullWidth(typedArrayH.getBoolean(9, true));
        int dimensionPixelSize = typedArrayH.getDimensionPixelSize(16, 0);
        this.f21380h = dimensionPixelSize;
        this.f21379g = dimensionPixelSize;
        this.f21378f = dimensionPixelSize;
        this.f21377e = dimensionPixelSize;
        this.f21377e = typedArrayH.getDimensionPixelSize(19, dimensionPixelSize);
        this.f21378f = typedArrayH.getDimensionPixelSize(20, dimensionPixelSize);
        this.f21379g = typedArrayH.getDimensionPixelSize(18, dimensionPixelSize);
        this.f21380h = typedArrayH.getDimensionPixelSize(17, dimensionPixelSize);
        if (com.th3rdwave.safeareacontext.g.R(context2, R.attr.isMaterial3Theme, false)) {
            this.f21381i = R.attr.textAppearanceTitleSmall;
        } else {
            this.f21381i = R.attr.textAppearanceButton;
        }
        int resourceId = typedArrayH.getResourceId(24, R.style.TextAppearance_Design_Tab);
        this.j = resourceId;
        int[] iArr = p092h.a.x;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr);
        try {
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f21387q = dimensionPixelSize2;
            this.f21382l = com.ugreen.unisdk.h6magic.custom.ota.a.u(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayH.hasValue(22)) {
                this.k = typedArrayH.getResourceId(22, resourceId);
            }
            int i3 = this.k;
            int[] iArr2 = HorizontalScrollView.EMPTY_STATE_SET;
            int[] iArr3 = HorizontalScrollView.SELECTED_STATE_SET;
            if (i3 != -1) {
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(i3, iArr);
                try {
                    typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, (int) dimensionPixelSize2);
                    ColorStateList colorStateListU = com.ugreen.unisdk.h6magic.custom.ota.a.u(context2, typedArrayObtainStyledAttributes2, 3);
                    if (colorStateListU != null) {
                        this.f21382l = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{colorStateListU.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListU.getDefaultColor()), this.f21382l.getDefaultColor()});
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th;
                }
            }
            if (typedArrayH.hasValue(25)) {
                this.f21382l = com.ugreen.unisdk.h6magic.custom.ota.a.u(context2, typedArrayH, 25);
            }
            if (typedArrayH.hasValue(23)) {
                this.f21382l = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{typedArrayH.getColor(23, 0), this.f21382l.getDefaultColor()});
            }
            this.f21383m = com.ugreen.unisdk.h6magic.custom.ota.a.u(context2, typedArrayH, 3);
            k.j(typedArrayH.getInt(4, -1), null);
            this.f21384n = com.ugreen.unisdk.h6magic.custom.ota.a.u(context2, typedArrayH, 21);
            this.f21394z = typedArrayH.getInt(6, 300);
            this.f21369I = p000a.a.p0(context2, R.attr.motionEasingEmphasizedInterpolator, G4.a.f2124b);
            this.f21391u = typedArrayH.getDimensionPixelSize(14, -1);
            this.f21392v = typedArrayH.getDimensionPixelSize(13, -1);
            this.f21389s = typedArrayH.getResourceId(0, 0);
            this.x = typedArrayH.getDimensionPixelSize(1, 0);
            this.f21362B = typedArrayH.getInt(15, 1);
            this.f21393y = typedArrayH.getInt(2, 0);
            this.f21363C = typedArrayH.getBoolean(12, false);
            this.f21367G = typedArrayH.getBoolean(26, false);
            typedArrayH.recycle();
            Resources resources = getResources();
            this.f21388r = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.w = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            b();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.f21375b;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i3 = this.f21391u;
        if (i3 != -1) {
            return i3;
        }
        int i10 = this.f21362B;
        if (i10 == 0 || i10 == 2) {
            return this.w;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f21376d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i3) {
        f5.e eVar = this.f21376d;
        int childCount = eVar.getChildCount();
        if (i3 < childCount) {
            int i10 = 0;
            while (i10 < childCount) {
                View childAt = eVar.getChildAt(i10);
                if ((i10 != i3 || childAt.isSelected()) && (i10 == i3 || !childAt.isSelected())) {
                    childAt.setSelected(i10 == i3);
                    childAt.setActivated(i10 == i3);
                } else {
                    childAt.setSelected(i10 == i3);
                    childAt.setActivated(i10 == i3);
                    if (childAt instanceof f5.g) {
                        ((f5.g) childAt).f();
                    }
                }
                i10++;
            }
        }
    }

    public final void a(int i3) {
        if (i3 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if (isLaidOut()) {
                f5.e eVar = this.f21376d;
                int childCount = eVar.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    if (eVar.getChildAt(i10).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iC = c(i3);
                if (scrollX != iC) {
                    d();
                    this.f21372L.setIntValues(scrollX, iC);
                    this.f21372L.start();
                }
                ValueAnimator valueAnimator = eVar.f30321a;
                if (valueAnimator != null && valueAnimator.isRunning() && eVar.f30322b.f21374a != i3) {
                    eVar.f30321a.cancel();
                }
                eVar.d(i3, this.f21394z, true);
                return;
            }
        }
        i(i3);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void b() {
        int i3 = this.f21362B;
        int iMax = (i3 == 0 || i3 == 2) ? Math.max(0, this.x - this.f21377e) : 0;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        f5.e eVar = this.f21376d;
        eVar.setPaddingRelative(iMax, 0, 0, 0);
        int i10 = this.f21362B;
        if (i10 == 0) {
            int i11 = this.f21393y;
            if (i11 == 0) {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            } else if (i11 == 1) {
                eVar.setGravity(1);
            } else if (i11 == 2) {
            }
            eVar.setGravity(8388611);
        } else if (i10 == 1 || i10 == 2) {
            if (this.f21393y == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            eVar.setGravity(1);
        }
        j(true);
    }

    public final int c(int i3) {
        f5.e eVar;
        View childAt;
        int i10 = this.f21362B;
        if ((i10 != 0 && i10 != 2) || (childAt = (eVar = this.f21376d).getChildAt(i3)) == null) {
            return 0;
        }
        int i11 = i3 + 1;
        View childAt2 = i11 < eVar.getChildCount() ? eVar.getChildAt(i11) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i12 = (int) ((width + width2) * 0.5f * CropImageView.DEFAULT_ASPECT_RATIO);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        return getLayoutDirection() == 0 ? left + i12 : left - i12;
    }

    public final void d() {
        if (this.f21372L == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f21372L = valueAnimator;
            valueAnimator.setInterpolator(this.f21369I);
            this.f21372L.setDuration(this.f21394z);
            this.f21372L.addUpdateListener(new H4.f(this, 3));
        }
    }

    public final f e(int i3) {
        if (i3 < 0 || i3 >= getTabCount()) {
            return null;
        }
        return (f) this.f21375b.get(i3);
    }

    public final f f() {
        f fVar = (f) f21360N.acquire();
        if (fVar == null) {
            fVar = new f();
            fVar.f30324b = -1;
            fVar.f30327f = -1;
        }
        fVar.f30325d = this;
        Pools$SimplePool pools$SimplePool = this.f21373M;
        f5.g gVar = pools$SimplePool != null ? (f5.g) pools$SimplePool.acquire() : null;
        if (gVar == null) {
            gVar = new f5.g(this, getContext());
        }
        gVar.setTab(fVar);
        gVar.setFocusable(true);
        gVar.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(null)) {
            gVar.setContentDescription(fVar.f30323a);
        } else {
            gVar.setContentDescription(null);
        }
        fVar.f30326e = gVar;
        int i3 = fVar.f30327f;
        if (i3 != -1) {
            gVar.setId(i3);
        }
        return fVar;
    }

    public final void g() {
        f5.e eVar = this.f21376d;
        int childCount = eVar.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            f5.g gVar = (f5.g) eVar.getChildAt(childCount);
            eVar.removeViewAt(childCount);
            if (gVar != null) {
                gVar.setTab(null);
                gVar.setSelected(false);
                this.f21373M.release(gVar);
            }
            requestLayout();
        }
        Iterator it = this.f21375b.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            it.remove();
            fVar.f30325d = null;
            fVar.f30326e = null;
            fVar.f30327f = -1;
            fVar.f30323a = null;
            fVar.f30324b = -1;
            fVar.c = null;
            f21360N.release(fVar);
        }
        this.c = null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        f fVar = this.c;
        if (fVar != null) {
            return fVar.f30324b;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f21375b.size();
    }

    public int getTabGravity() {
        return this.f21393y;
    }

    public ColorStateList getTabIconTint() {
        return this.f21383m;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f21366F;
    }

    public int getTabIndicatorGravity() {
        return this.f21361A;
    }

    public int getTabMaxWidth() {
        return this.f21390t;
    }

    public int getTabMode() {
        return this.f21362B;
    }

    public ColorStateList getTabRippleColor() {
        return this.f21384n;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f21385o;
    }

    public ColorStateList getTabTextColors() {
        return this.f21382l;
    }

    public final void h(f fVar) {
        f fVar2 = this.c;
        ArrayList arrayList = this.f21371K;
        if (fVar2 == fVar) {
            if (fVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((b) arrayList.get(size)).getClass();
                }
                a(fVar.f30324b);
                return;
            }
            return;
        }
        int i3 = fVar.f30324b;
        if ((fVar2 == null || fVar2.f30324b == -1) && i3 != -1) {
            i(i3);
        } else {
            a(i3);
        }
        if (i3 != -1) {
            setSelectedTabView(i3);
        }
        this.c = fVar;
        if (fVar2 != null && fVar2.f30325d != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((Q) ((b) arrayList.get(size2))).getClass();
            }
        }
        for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
            LoginActivity loginActivity = ((Q) ((b) arrayList.get(size3))).f28942a;
            int i10 = LoginActivity.f28905u;
            loginActivity.A().f29200b.d(Integer.valueOf(fVar.f30324b), "key_password_verify");
            loginActivity.w(fVar.f30324b);
        }
    }

    public final void i(int i3) {
        float f10 = i3 + CropImageView.DEFAULT_ASPECT_RATIO;
        int iRound = Math.round(f10);
        if (iRound >= 0) {
            f5.e eVar = this.f21376d;
            if (iRound >= eVar.getChildCount()) {
                return;
            }
            eVar.f30322b.f21374a = Math.round(f10);
            ValueAnimator valueAnimator = eVar.f30321a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                eVar.f30321a.cancel();
            }
            eVar.c(eVar.getChildAt(i3), eVar.getChildAt(i3 + 1), CropImageView.DEFAULT_ASPECT_RATIO);
            ValueAnimator valueAnimator2 = this.f21372L;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f21372L.cancel();
            }
            int iC = c(i3);
            int scrollX = getScrollX();
            if ((i3 >= getSelectedTabPosition() || iC < scrollX) && (i3 <= getSelectedTabPosition() || iC > scrollX)) {
                getSelectedTabPosition();
            }
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if (getLayoutDirection() == 1 && ((i3 >= getSelectedTabPosition() || iC > scrollX) && (i3 <= getSelectedTabPosition() || iC < scrollX))) {
                getSelectedTabPosition();
            }
            if (i3 < 0) {
                iC = 0;
            }
            scrollTo(iC, 0);
            setSelectedTabView(iRound);
        }
    }

    public final void j(boolean z10) {
        int i3 = 0;
        while (true) {
            f5.e eVar = this.f21376d;
            if (i3 >= eVar.getChildCount()) {
                return;
            }
            View childAt = eVar.getChildAt(i3);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.f21362B == 1 && this.f21393y == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = CropImageView.DEFAULT_ASPECT_RATIO;
            }
            if (z10) {
                childAt.requestLayout();
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        l.Y(this);
        getParent();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        f5.g gVar;
        Drawable drawable;
        int i3 = 0;
        while (true) {
            f5.e eVar = this.f21376d;
            if (i3 >= eVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = eVar.getChildAt(i3);
            if ((childAt instanceof f5.g) && (drawable = (gVar = (f5.g) childAt).f30336i) != null) {
                drawable.setBounds(gVar.getLeft(), gVar.getTop(), gVar.getRight(), gVar.getBottom());
                gVar.f30336i.draw(canvas);
            }
            i3++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) com.ugreen.unisdk.h6magic.custom.ota.e.n(1, getTabCount(), 1, false).f29885b);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        int iRound = Math.round(k.e(getDefaultHeight(), getContext()));
        int mode = View.MeasureSpec.getMode(i10);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i10 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, Pow2.MAX_POW2);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i10) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i3);
        if (View.MeasureSpec.getMode(i3) != 0) {
            int iE = this.f21392v;
            if (iE <= 0) {
                iE = (int) (size - k.e(56, getContext()));
            }
            this.f21390t = iE;
        }
        super.onMeasure(i3, i10);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i11 = this.f21362B;
            if (i11 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i11 != 1) {
                if (i11 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Pow2.MAX_POW2), ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        l.W(this, f10);
    }

    public void setInlineLabel(boolean z10) {
        if (this.f21363C == z10) {
            return;
        }
        this.f21363C = z10;
        int i3 = 0;
        while (true) {
            f5.e eVar = this.f21376d;
            if (i3 >= eVar.getChildCount()) {
                b();
                return;
            }
            View childAt = eVar.getChildAt(i3);
            if (childAt instanceof f5.g) {
                f5.g gVar = (f5.g) childAt;
                gVar.setOrientation(!gVar.k.f21363C ? 1 : 0);
                TextView textView = gVar.f30334g;
                if (textView == null && gVar.f30335h == null) {
                    gVar.g(gVar.f30330b, gVar.c, true);
                } else {
                    gVar.g(textView, gVar.f30335h, false);
                }
            }
            i3++;
        }
    }

    public void setInlineLabelResource(int i3) {
        setInlineLabel(getResources().getBoolean(i3));
    }

    @Deprecated
    public void setOnTabSelectedListener(f5.c cVar) {
        setOnTabSelectedListener((b) cVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        d();
        this.f21372L.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = drawable.mutate();
        this.f21385o = drawableMutate;
        int i3 = this.f21386p;
        if (i3 != 0) {
            drawableMutate.setTint(i3);
        } else {
            drawableMutate.setTintList(null);
        }
        int intrinsicHeight = this.f21365E;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f21385o.getIntrinsicHeight();
        }
        this.f21376d.b(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i3) {
        this.f21386p = i3;
        Drawable drawable = this.f21385o;
        if (i3 != 0) {
            drawable.setTint(i3);
        } else {
            drawable.setTintList(null);
        }
        j(false);
    }

    public void setSelectedTabIndicatorGravity(int i3) {
        if (this.f21361A != i3) {
            this.f21361A = i3;
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            this.f21376d.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i3) {
        this.f21365E = i3;
        this.f21376d.b(i3);
    }

    public void setTabGravity(int i3) {
        if (this.f21393y != i3) {
            this.f21393y = i3;
            b();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f21383m != colorStateList) {
            this.f21383m = colorStateList;
            ArrayList arrayList = this.f21375b;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                f5.g gVar = ((f) arrayList.get(i3)).f30326e;
                if (gVar != null) {
                    gVar.d();
                }
            }
        }
    }

    public void setTabIconTintResource(int i3) {
        setTabIconTint(c.d(i3, getContext()));
    }

    public void setTabIndicatorAnimationMode(int i3) {
        this.f21366F = i3;
        if (i3 == 0) {
            this.f21368H = new a(19);
            return;
        }
        if (i3 == 1) {
            this.f21368H = new f5.a(0);
        } else {
            if (i3 == 2) {
                this.f21368H = new f5.a(1);
                return;
            }
            throw new IllegalArgumentException(i3 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.f21364D = z10;
        int i3 = f5.e.c;
        f5.e eVar = this.f21376d;
        eVar.a(eVar.f30322b.getSelectedTabPosition());
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        eVar.postInvalidateOnAnimation();
    }

    public void setTabMode(int i3) {
        if (i3 != this.f21362B) {
            this.f21362B = i3;
            b();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f21384n == colorStateList) {
            return;
        }
        this.f21384n = colorStateList;
        int i3 = 0;
        while (true) {
            f5.e eVar = this.f21376d;
            if (i3 >= eVar.getChildCount()) {
                return;
            }
            View childAt = eVar.getChildAt(i3);
            if (childAt instanceof f5.g) {
                Context context = getContext();
                int i10 = f5.g.f30328l;
                ((f5.g) childAt).e(context);
            }
            i3++;
        }
    }

    public void setTabRippleColorResource(int i3) {
        setTabRippleColor(c.d(i3, getContext()));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f21382l != colorStateList) {
            this.f21382l = colorStateList;
            ArrayList arrayList = this.f21375b;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                f5.g gVar = ((f) arrayList.get(i3)).f30326e;
                if (gVar != null) {
                    gVar.d();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(p027c1.a aVar) {
        g();
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.f21367G == z10) {
            return;
        }
        this.f21367G = z10;
        int i3 = 0;
        while (true) {
            f5.e eVar = this.f21376d;
            if (i3 >= eVar.getChildCount()) {
                return;
            }
            View childAt = eVar.getChildAt(i3);
            if (childAt instanceof f5.g) {
                Context context = getContext();
                int i10 = f5.g.f30328l;
                ((f5.g) childAt).e(context);
            }
            i3++;
        }
    }

    public void setUnboundedRippleResource(int i3) {
        setUnboundedRipple(getResources().getBoolean(i3));
    }

    public void setupWithViewPager(p027c1.b bVar) {
        g();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i3) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(b bVar) {
        b bVar2 = this.f21370J;
        ArrayList arrayList = this.f21371K;
        if (bVar2 != null) {
            arrayList.remove(bVar2);
        }
        this.f21370J = bVar;
        if (bVar == null || arrayList.contains(bVar)) {
            return;
        }
        arrayList.add(bVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public void setSelectedTabIndicator(int i3) {
        if (i3 != 0) {
            setSelectedTabIndicator(kotlin.reflect.full.a.v(i3, getContext()));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
