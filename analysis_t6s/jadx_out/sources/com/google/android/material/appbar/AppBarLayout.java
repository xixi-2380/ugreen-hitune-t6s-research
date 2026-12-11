package com.google.android.material.appbar;

import H4.l;
import H4.n;
import H4.o;
import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.collection.D;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.InterfaceC0898v;
import androidx.core.view.L0;
import androidx.core.view.W;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.k;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p026c0.e;
import p031c5.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AppBarLayout extends LinearLayout implements p026c0.a {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f20983z = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20985b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public L0 f20989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f20990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20991i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f20992l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f20993m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public WeakReference f20994n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f20995o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f20996p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f20997q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f20998r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f20999s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TimeInterpolator f21000t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f21001u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f21002v;
    public Integer w;
    public final float x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Behavior f21003y;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ScrollingViewBehavior extends l {
        public ScrollingViewBehavior() {
        }

        public static AppBarLayout z(List list) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                View view = (View) list.get(i3);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // p026c0.b
        public final boolean f(View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // p026c0.b
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            p026c0.b bVar = ((e) view2.getLayoutParams()).f13951a;
            if (bVar instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) bVar).j) + this.f2441e) - y(view2);
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                view.offsetTopAndBottom(bottom);
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.f20992l) {
                return false;
            }
            appBarLayout.g(appBarLayout.h(view));
            return false;
        }

        @Override // p026c0.b
        public final void i(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                AbstractC0872f0.o(coordinatorLayout, null);
            }
        }

        @Override // p026c0.b
        public final boolean q(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            AppBarLayout appBarLayoutZ = z(coordinatorLayout.d(view));
            if (appBarLayoutZ != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.c;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    appBarLayoutZ.f(false, !z10, true);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F4.a.f1686E);
            this.f2442f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        Integer numValueOf;
        super(p112i5.a.a(context, attributeSet, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout), attributeSet, R.attr.appBarLayoutStyle);
        this.f20985b = -1;
        this.c = -1;
        this.f20986d = -1;
        int i3 = 0;
        this.f20988f = 0;
        this.f20998r = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        int i10 = Build.VERSION.SDK_INT;
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray typedArrayH = k.h(context3, attributeSet, o.f2448a, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (typedArrayH.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayH.getResourceId(0, 0)));
            }
            typedArrayH.recycle();
            TypedArray typedArrayH2 = k.h(context2, attributeSet, F4.a.f1695a, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
            Drawable drawable = typedArrayH2.getDrawable(0);
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            setBackground(drawable);
            final ColorStateList colorStateListU = com.ugreen.unisdk.h6magic.custom.ota.a.u(context2, typedArrayH2, 6);
            this.f20995o = colorStateListU != null;
            final ColorStateList colorStateListE = T4.c.e(getBackground());
            if (colorStateListE != null) {
                final g gVar = new g();
                gVar.k(colorStateListE);
                if (colorStateListU != null) {
                    Context context4 = getContext();
                    TypedValue typedValueQ = com.th3rdwave.safeareacontext.g.Q(R.attr.colorSurface, context4);
                    if (typedValueQ != null) {
                        int i11 = typedValueQ.resourceId;
                        numValueOf = Integer.valueOf(i11 != 0 ? context4.getColor(i11) : typedValueQ.data);
                    } else {
                        numValueOf = null;
                    }
                    final Integer num = numValueOf;
                    this.f20997q = new ValueAnimator.AnimatorUpdateListener() { // from class: H4.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Integer num2;
                            AppBarLayout appBarLayout = this.f2416a;
                            ArrayList arrayList = appBarLayout.f20998r;
                            int iN = J.c.N(colorStateListE.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue(), colorStateListU.getDefaultColor());
                            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iN);
                            p031c5.g gVar2 = gVar;
                            gVar2.k(colorStateListValueOf);
                            if (appBarLayout.f21002v != null && (num2 = appBarLayout.w) != null && num2.equals(num)) {
                                appBarLayout.f21002v.setTint(iN);
                            }
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (it.next() != null) {
                                    throw new ClassCastException();
                                }
                                if (gVar2.f14079a.c != null) {
                                    throw null;
                                }
                            }
                        }
                    };
                    setBackground(gVar);
                } else {
                    gVar.i(context2);
                    this.f20997q = new H4.b(i3, this, gVar);
                    setBackground(gVar);
                }
            }
            this.f20999s = p000a.a.o0(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.f21000t = p000a.a.p0(context2, R.attr.motionEasingStandardInterpolator, G4.a.f2123a);
            if (typedArrayH2.hasValue(4)) {
                f(typedArrayH2.getBoolean(4, false), false, false);
            }
            if (typedArrayH2.hasValue(3)) {
                o.a(this, typedArrayH2.getDimensionPixelSize(3, 0));
            }
            if (i10 >= 26) {
                if (typedArrayH2.hasValue(2)) {
                    setKeyboardNavigationCluster(typedArrayH2.getBoolean(2, false));
                }
                if (typedArrayH2.hasValue(1)) {
                    setTouchscreenBlocksFocus(typedArrayH2.getBoolean(1, false));
                }
            }
            this.x = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.f20992l = typedArrayH2.getBoolean(5, false);
            this.f20993m = typedArrayH2.getResourceId(7, -1);
            setStatusBarForeground(typedArrayH2.getDrawable(8));
            typedArrayH2.recycle();
            W.m(this, new H4.c(this, i3));
        } catch (Throwable th) {
            typedArrayH.recycle();
            throw th;
        }
    }

    public static H4.d c(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            H4.d dVar = new H4.d((LinearLayout.LayoutParams) layoutParams);
            dVar.f2424a = 1;
            return dVar;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            H4.d dVar2 = new H4.d((ViewGroup.MarginLayoutParams) layoutParams);
            dVar2.f2424a = 1;
            return dVar2;
        }
        H4.d dVar3 = new H4.d(layoutParams);
        dVar3.f2424a = 1;
        return dVar3;
    }

    public final void a(H4.e eVar) {
        if (this.f20990h == null) {
            this.f20990h = new ArrayList();
        }
        if (eVar == null || this.f20990h.contains(eVar)) {
            return;
        }
        this.f20990h.add(eVar);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final H4.d generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        H4.d dVar = new H4.d(context, attributeSet);
        dVar.f2424a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F4.a.f1696b);
        dVar.f2424a = typedArrayObtainStyledAttributes.getInt(1, 0);
        dVar.f2425b = typedArrayObtainStyledAttributes.getInt(0, 0) != 1 ? null : new A3.a(14);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            dVar.c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return dVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof H4.d;
    }

    public final void d() {
        Behavior behavior = this.f21003y;
        d dVarF = (behavior == null || this.f20985b == -1 || this.f20988f != 0) ? null : behavior.F(p240t0.b.f37713b, this);
        this.f20985b = -1;
        this.c = -1;
        this.f20986d = -1;
        if (dVarF != null) {
            Behavior behavior2 = this.f21003y;
            if (behavior2.f21005m != null) {
                return;
            }
            behavior2.f21005m = dVarF;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f21002v == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(CropImageView.DEFAULT_ASPECT_RATIO, -this.f20984a);
        this.f21002v.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f21002v;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final void e(int i3) {
        this.f20984a = i3;
        if (!willNotDraw()) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            postInvalidateOnAnimation();
        }
        ArrayList arrayList = this.f20990h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                H4.e eVar = (H4.e) this.f20990h.get(i10);
                if (eVar != null) {
                    eVar.a(this, i3);
                }
            }
        }
    }

    public final void f(boolean z10, boolean z11, boolean z12) {
        this.f20988f = (z10 ? 1 : 2) | (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    public final boolean g(boolean z10) {
        if (this.f20991i || this.k == z10) {
            return false;
        }
        this.k = z10;
        refreshDrawableState();
        if (!(getBackground() instanceof g)) {
            return true;
        }
        boolean z11 = this.f20995o;
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (z11) {
            float f11 = z10 ? 0.0f : 1.0f;
            if (z10) {
                f10 = 1.0f;
            }
            i(f11, f10);
            return true;
        }
        if (!this.f20992l) {
            return true;
        }
        float f12 = this.x;
        float f13 = z10 ? 0.0f : f12;
        if (z10) {
            f10 = f12;
        }
        i(f13, f10);
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new H4.d();
    }

    @Override // p026c0.a
    public p026c0.b getBehavior() {
        Behavior behavior = new Behavior();
        this.f21003y = behavior;
        return behavior;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    public int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i3 = this.c;
        if (i3 != -1) {
            return i3;
        }
        int i10 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                H4.d dVar = (H4.d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i11 = dVar.f2424a;
                if ((i11 & 5) != 5) {
                    if (i10 > 0) {
                        break;
                    }
                } else {
                    int i12 = ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                    if ((i11 & 8) != 0) {
                        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                        minimumHeight = childAt.getMinimumHeight();
                    } else {
                        if ((i11 & 2) != 0) {
                            WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                            minimumHeight = measuredHeight - childAt.getMinimumHeight();
                        } else {
                            iMin = i12 + measuredHeight;
                        }
                        if (childCount == 0) {
                            WeakHashMap weakHashMap3 = AbstractC0872f0.f12745a;
                            if (childAt.getFitsSystemWindows()) {
                                iMin = Math.min(iMin, measuredHeight - getTopInset());
                            }
                        }
                        i10 += iMin;
                    }
                    iMin = minimumHeight + i12;
                    if (childCount == 0) {
                        WeakHashMap weakHashMap4 = AbstractC0872f0.f12745a;
                        if (childAt.getFitsSystemWindows()) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                    }
                    i10 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i10);
        this.c = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i3 = this.f20986d;
        if (i3 != -1) {
            return i3;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                H4.d dVar = (H4.d) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin + childAt.getMeasuredHeight();
                int i11 = dVar.f2424a;
                if ((i11 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight;
                if ((i11 & 2) != 0) {
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.f20986d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f20993m;
    }

    public g getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof g) {
            return (g) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f20988f;
    }

    public Drawable getStatusBarForeground() {
        return this.f21002v;
    }

    @Deprecated
    public float getTargetElevation() {
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final int getTopInset() {
        L0 l3 = this.f20989g;
        if (l3 != null) {
            return l3.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i3 = this.f20985b;
        if (i3 != -1) {
            return i3;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                H4.d dVar = (H4.d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i11 = dVar.f2424a;
                if ((i11 & 1) == 0) {
                    break;
                }
                int topInset = measuredHeight + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin + minimumHeight;
                if (i10 == 0) {
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    if (childAt.getFitsSystemWindows()) {
                        topInset -= getTopInset();
                    }
                }
                minimumHeight = topInset;
                if ((i11 & 2) != 0) {
                    WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.f20985b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public final boolean h(View view) {
        int i3;
        if (this.f20994n == null && (i3 = this.f20993m) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i3) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f20993m);
            }
            if (viewFindViewById != null) {
                this.f20994n = new WeakReference(viewFindViewById);
            }
        }
        WeakReference weakReference = this.f20994n;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    public final void i(float f10, float f11) {
        ValueAnimator valueAnimator = this.f20996p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        this.f20996p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f20999s);
        this.f20996p.setInterpolator(this.f21000t);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f20997q;
        if (animatorUpdateListener != null) {
            this.f20996p.addUpdateListener(animatorUpdateListener);
        }
        this.f20996p.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q3.l.Y(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        if (this.f21001u == null) {
            this.f21001u = new int[4];
        }
        int[] iArr = this.f21001u;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + iArr.length);
        boolean z10 = this.j;
        iArr[0] = z10 ? R.attr.state_liftable : -2130969932;
        iArr[1] = (z10 && this.k) ? R.attr.state_lifted : -2130969933;
        iArr[2] = z10 ? R.attr.state_collapsible : -2130969926;
        iArr[3] = (z10 && this.k) ? R.attr.state_collapsed : -2130969925;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.f20994n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f20994n = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        boolean z11 = true;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    getChildAt(childCount).offsetTopAndBottom(topInset);
                }
            }
        }
        d();
        this.f20987e = false;
        int childCount2 = getChildCount();
        for (int i13 = 0; i13 < childCount2; i13++) {
            if (((H4.d) getChildAt(i13).getLayoutParams()).c != null) {
                this.f20987e = true;
                break;
            }
        }
        Drawable drawable = this.f21002v;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f20991i) {
            return;
        }
        if (!this.f20992l) {
            int childCount3 = getChildCount();
            int i14 = 0;
            while (true) {
                if (i14 >= childCount3) {
                    z11 = false;
                    break;
                }
                int i15 = ((H4.d) getChildAt(i14).getLayoutParams()).f2424a;
                if ((i15 & 1) == 1 && (i15 & 10) != 0) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        if (this.j != z11) {
            this.j = z11;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        super.onMeasure(i3, i10);
        int mode = View.MeasureSpec.getMode(i10);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if (getFitsSystemWindows() && getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                    int measuredHeight = getMeasuredHeight();
                    if (mode == Integer.MIN_VALUE) {
                        measuredHeight = com.facebook.imagepipeline.nativecode.b.n(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i10));
                    } else if (mode == 0) {
                        measuredHeight += getTopInset();
                    }
                    setMeasuredDimension(getMeasuredWidth(), measuredHeight);
                }
            }
        }
        d();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        Q3.l.W(this, f10);
    }

    public void setExpanded(boolean z10) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        f(z10, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z10) {
        this.f20992l = z10;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f20993m = -1;
        if (view != null) {
            this.f20994n = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.f20994n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f20994n = null;
    }

    public void setLiftOnScrollTargetViewId(int i3) {
        this.f20993m = i3;
        WeakReference weakReference = this.f20994n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f20994n = null;
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.f20991i = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i3) {
        if (i3 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i3);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f21002v;
        if (drawable2 != drawable) {
            Integer numValueOf = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f21002v = drawableMutate;
            if (drawableMutate instanceof g) {
                numValueOf = Integer.valueOf(((g) drawableMutate).f14096u);
            } else {
                ColorStateList colorStateListE = T4.c.e(drawableMutate);
                if (colorStateListE != null) {
                    numValueOf = Integer.valueOf(colorStateListE.getDefaultColor());
                }
            }
            this.w = numValueOf;
            Drawable drawable3 = this.f21002v;
            boolean z10 = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f21002v.setState(getDrawableState());
                }
                Drawable drawable4 = this.f21002v;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                drawable4.setLayoutDirection(getLayoutDirection());
                this.f21002v.setVisible(getVisibility() == 0, false);
                this.f21002v.setCallback(this);
            }
            if (this.f21002v != null && getTopInset() > 0) {
                z10 = true;
            }
            setWillNotDraw(!z10);
            WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i3) {
        setStatusBarForeground(new ColorDrawable(i3));
    }

    public void setStatusBarForegroundResource(int i3) {
        setStatusBarForeground(kotlin.reflect.full.a.v(i3, getContext()));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        o.a(this, f10);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z10 = i3 == 0;
        Drawable drawable = this.f21002v;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f21002v;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new H4.d();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class BaseBehavior<T extends AppBarLayout> extends H4.k {
        public int j;
        public int k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public ValueAnimator f21004l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public d f21005m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public WeakReference f21006n;

        public BaseBehavior() {
            this.f2436f = -1;
            this.f2438h = -1;
        }

        public static View B(BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                if (((e) childAt.getLayoutParams()).f13951a instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        public static View D(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                if ((childAt instanceof InterfaceC0898v) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x005d  */
        public static void H(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i3, int i10, boolean z10) {
            View childAt;
            boolean zH;
            int iAbs = Math.abs(i3);
            int childCount = appBarLayout.getChildCount();
            int i11 = 0;
            while (true) {
                if (i11 >= childCount) {
                    childAt = null;
                    break;
                }
                childAt = appBarLayout.getChildAt(i11);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    break;
                } else {
                    i11++;
                }
            }
            if (childAt != null) {
                int i12 = ((H4.d) childAt.getLayoutParams()).f2424a;
                if ((i12 & 1) != 0) {
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    int minimumHeight = childAt.getMinimumHeight();
                    zH = true;
                    if (i10 <= 0 || (i12 & 12) == 0 ? (i12 & 2) == 0 || (-i3) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset() : (-i3) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset()) {
                        zH = false;
                    }
                } else {
                    zH = false;
                }
            } else {
                zH = false;
            }
            if (appBarLayout.f20992l) {
                zH = appBarLayout.h(D(coordinatorLayout));
            }
            boolean zG = appBarLayout.g(zH);
            if (!z10) {
                if (zG) {
                    ArrayList arrayList = (ArrayList) ((D) coordinatorLayout.f12648b.c).get(appBarLayout);
                    List arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
                    if (arrayList2 == null) {
                        arrayList2 = Collections.EMPTY_LIST;
                    }
                    int size = arrayList2.size();
                    for (int i13 = 0; i13 < size; i13++) {
                        p026c0.b bVar = ((e) ((View) arrayList2.get(i13)).getLayoutParams()).f13951a;
                        if (bVar instanceof ScrollingViewBehavior) {
                            if (((ScrollingViewBehavior) bVar).f2442f == 0) {
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (appBarLayout.getBackground() != null) {
                appBarLayout.getBackground().jumpToCurrentState();
            }
            if (appBarLayout.getForeground() != null) {
                appBarLayout.getForeground().jumpToCurrentState();
            }
            if (appBarLayout.getStateListAnimator() != null) {
                appBarLayout.getStateListAnimator().jumpToCurrentState();
            }
        }

        public final void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i3) {
            int iAbs = Math.abs(y() - i3);
            float fAbs = Math.abs(CropImageView.DEFAULT_ASPECT_RATIO);
            int iRound = fAbs > CropImageView.DEFAULT_ASPECT_RATIO ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int iY = y();
            if (iY == i3) {
                ValueAnimator valueAnimator = this.f21004l;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f21004l.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f21004l;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f21004l = valueAnimator3;
                valueAnimator3.setInterpolator(G4.a.f2126e);
                this.f21004l.addUpdateListener(new a(coordinatorLayout, this, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f21004l.setDuration(Math.min(iRound, 600));
            this.f21004l.setIntValues(iY, i3);
            this.f21004l.start();
        }

        /* JADX WARN: Code duplicated, block: B:9:0x002b  */
        public final void E(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i3, int[] iArr) {
            AppBarLayout appBarLayout2;
            int i10;
            int downNestedPreScrollRange;
            if (i3 == 0) {
                appBarLayout2 = appBarLayout;
            } else {
                if (i3 < 0) {
                    i10 = -appBarLayout.getTotalScrollRange();
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i10;
                } else {
                    i10 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i11 = i10;
                int i12 = downNestedPreScrollRange;
                if (i11 != i12) {
                    appBarLayout2 = appBarLayout;
                    iArr[1] = z(coordinatorLayout, appBarLayout2, y() - i3, i11, i12);
                } else {
                    appBarLayout2 = appBarLayout;
                }
            }
            if (appBarLayout2.f20992l) {
                appBarLayout2.g(appBarLayout2.h(view));
            }
        }

        public final d F(Parcelable parcelable, AppBarLayout appBarLayout) {
            int iW = w();
            int childCount = appBarLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = appBarLayout.getChildAt(i3);
                int bottom = childAt.getBottom() + iW;
                if (childAt.getTop() + iW <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = p240t0.b.f37713b;
                    }
                    d dVar = new d(parcelable);
                    boolean z10 = iW == 0;
                    dVar.f21042d = z10;
                    dVar.c = !z10 && (-iW) >= appBarLayout.getTotalScrollRange();
                    dVar.f21043e = i3;
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    dVar.f21045g = bottom == appBarLayout.getTopInset() + childAt.getMinimumHeight();
                    dVar.f21044f = bottom / childAt.getHeight();
                    return dVar;
                }
            }
            return null;
        }

        public final void G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int paddingTop = appBarLayout.getPaddingTop() + appBarLayout.getTopInset();
            int iY = y() - paddingTop;
            int childCount = appBarLayout.getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    i3 = -1;
                    break;
                }
                View childAt = appBarLayout.getChildAt(i3);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                H4.d dVar = (H4.d) childAt.getLayoutParams();
                if ((dVar.f2424a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) dVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) dVar).bottomMargin;
                }
                int i10 = -iY;
                if (top <= i10 && bottom >= i10) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 >= 0) {
                View childAt2 = appBarLayout.getChildAt(i3);
                H4.d dVar2 = (H4.d) childAt2.getLayoutParams();
                int i11 = dVar2.f2424a;
                if ((i11 & 17) == 17) {
                    int topInset = -childAt2.getTop();
                    int minimumHeight = -childAt2.getBottom();
                    if (i3 == 0) {
                        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                        if (appBarLayout.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                            topInset -= appBarLayout.getTopInset();
                        }
                    }
                    if ((i11 & 2) == 2) {
                        WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                        minimumHeight += childAt2.getMinimumHeight();
                    } else if ((i11 & 5) == 5) {
                        WeakHashMap weakHashMap3 = AbstractC0872f0.f12745a;
                        int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                        if (iY < minimumHeight2) {
                            topInset = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if ((i11 & 32) == 32) {
                        topInset += ((LinearLayout.LayoutParams) dVar2).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) dVar2).bottomMargin;
                    }
                    if (iY < (minimumHeight + topInset) / 2) {
                        topInset = minimumHeight;
                    }
                    C(coordinatorLayout, appBarLayout, com.facebook.imagepipeline.nativecode.b.n(topInset + paddingTop, -appBarLayout.getTotalScrollRange(), 0));
                }
            }
        }

        @Override // H4.m, p026c0.b
        public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i3) {
            int iRound;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.l(coordinatorLayout, appBarLayout, i3);
            int pendingAction = appBarLayout.getPendingAction();
            d dVar = this.f21005m;
            if (dVar == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z10 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i10 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z10) {
                            C(coordinatorLayout, appBarLayout, i10);
                        } else {
                            A(coordinatorLayout, appBarLayout, i10);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z10) {
                            C(coordinatorLayout, appBarLayout, 0);
                        } else {
                            A(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (dVar.c) {
                A(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (dVar.f21042d) {
                A(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(dVar.f21043e);
                int i11 = -childAt.getBottom();
                if (this.f21005m.f21045g) {
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    iRound = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i11;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.f21005m.f21044f) + i11;
                }
                A(coordinatorLayout, appBarLayout, iRound);
            }
            appBarLayout.f20988f = 0;
            this.f21005m = null;
            int iN = com.facebook.imagepipeline.nativecode.b.n(w(), -appBarLayout.getTotalScrollRange(), 0);
            n nVar = this.f2443a;
            if (nVar != null) {
                nVar.b(iN);
            } else {
                this.f2444b = iN;
            }
            H(coordinatorLayout, appBarLayout, w(), 0, true);
            appBarLayout.e(w());
            if (AbstractC0872f0.e(coordinatorLayout) != null) {
                return true;
            }
            AbstractC0872f0.o(coordinatorLayout, new b(coordinatorLayout, this, appBarLayout));
            return true;
        }

        @Override // p026c0.b
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i3, int i10, int i11) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((e) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.l(appBarLayout, i3, i10, View.MeasureSpec.makeMeasureSpec(0, 0));
            return true;
        }

        @Override // p026c0.b
        public final /* bridge */ /* synthetic */ void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i10, int[] iArr, int i11) {
            E(coordinatorLayout, (AppBarLayout) view, view2, i10, iArr);
        }

        @Override // p026c0.b
        public final void p(CoordinatorLayout coordinatorLayout, View view, int i3, int i10, int i11, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i11 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                iArr[1] = z(coordinatorLayout2, appBarLayout, y() - i11, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
            }
            if (i11 == 0 && AbstractC0872f0.e(coordinatorLayout2) == null) {
                AbstractC0872f0.o(coordinatorLayout2, new b(coordinatorLayout2, this, appBarLayout));
            }
        }

        @Override // p026c0.b
        public final void r(View view, Parcelable parcelable) {
            if (parcelable instanceof d) {
                this.f21005m = (d) parcelable;
            } else {
                this.f21005m = null;
            }
        }

        @Override // p026c0.b
        public final Parcelable s(View view) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            d dVarF = F(absSavedState, (AppBarLayout) view);
            return dVarF == null ? absSavedState : dVarF;
        }

        @Override // p026c0.b
        public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i10) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            boolean z10 = (i3 & 2) != 0 && (appBarLayout.f20992l || (appBarLayout.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()));
            if (z10 && (valueAnimator = this.f21004l) != null) {
                valueAnimator.cancel();
            }
            this.f21006n = null;
            this.k = i10;
            return z10;
        }

        @Override // p026c0.b
        public final void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i3) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.k == 0 || i3 == 1) {
                G(coordinatorLayout, appBarLayout);
                if (appBarLayout.f20992l) {
                    appBarLayout.g(appBarLayout.h(view2));
                }
            }
            this.f21006n = new WeakReference(view2);
        }

        @Override // H4.k
        public final int y() {
            return w() + this.j;
        }

        @Override // H4.k
        public final int z(CoordinatorLayout coordinatorLayout, View view, int i3, int i10, int i11) {
            int top;
            boolean zB;
            ArrayList arrayList;
            int topInset;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iY = y();
            int i12 = 0;
            if (i10 == 0 || iY < i10 || iY > i11) {
                this.j = 0;
            } else {
                int iN = com.facebook.imagepipeline.nativecode.b.n(i3, i10, i11);
                if (iY != iN) {
                    if (!appBarLayout.f20987e) {
                        top = iN;
                        break;
                    }
                    int iAbs = Math.abs(iN);
                    int childCount = appBarLayout.getChildCount();
                    int i13 = 0;
                    while (true) {
                        if (i13 < childCount) {
                            View childAt = appBarLayout.getChildAt(i13);
                            H4.d dVar = (H4.d) childAt.getLayoutParams();
                            Interpolator interpolator = dVar.c;
                            if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                                i13++;
                            } else if (interpolator != null) {
                                int i14 = dVar.f2424a;
                                if ((i14 & 1) != 0) {
                                    topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                                    if ((i14 & 2) != 0) {
                                        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                                        topInset -= childAt.getMinimumHeight();
                                    }
                                } else {
                                    topInset = 0;
                                }
                                WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                                if (childAt.getFitsSystemWindows()) {
                                    topInset -= appBarLayout.getTopInset();
                                }
                                if (topInset > 0) {
                                    float f10 = topInset;
                                    top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f10) * f10)) * Integer.signum(iN);
                                    break;
                                }
                            }
                        }
                        top = iN;
                        break;
                    }
                    n nVar = this.f2443a;
                    if (nVar != null) {
                        zB = nVar.b(top);
                    } else {
                        this.f2444b = top;
                        zB = false;
                    }
                    int i15 = iY - iN;
                    this.j = iN - top;
                    int i16 = 1;
                    if (zB) {
                        int i17 = 0;
                        while (i17 < appBarLayout.getChildCount()) {
                            H4.d dVar2 = (H4.d) appBarLayout.getChildAt(i17).getLayoutParams();
                            A3.a aVar = dVar2.f2425b;
                            if (aVar != null && (dVar2.f2424a & i16) != 0) {
                                View childAt2 = appBarLayout.getChildAt(i17);
                                float fW = w();
                                Rect rect = (Rect) aVar.c;
                                Rect rect2 = (Rect) aVar.f49b;
                                childAt2.getDrawingRect(rect2);
                                appBarLayout.offsetDescendantRectToMyCoords(childAt2, rect2);
                                rect2.offset(0, -appBarLayout.getTopInset());
                                float fAbs = rect2.top - Math.abs(fW);
                                if (fAbs <= CropImageView.DEFAULT_ASPECT_RATIO) {
                                    float fM = 1.0f - com.facebook.imagepipeline.nativecode.b.m(Math.abs(fAbs / rect2.height()), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                    float fHeight = (-fAbs) - ((rect2.height() * 0.3f) * (1.0f - (fM * fM)));
                                    childAt2.setTranslationY(fHeight);
                                    childAt2.getDrawingRect(rect);
                                    rect.offset(0, (int) (-fHeight));
                                    if (fHeight >= rect.height()) {
                                        childAt2.setVisibility(4);
                                    } else {
                                        childAt2.setVisibility(0);
                                    }
                                    WeakHashMap weakHashMap3 = AbstractC0872f0.f12745a;
                                    childAt2.setClipBounds(rect);
                                } else {
                                    WeakHashMap weakHashMap4 = AbstractC0872f0.f12745a;
                                    childAt2.setClipBounds(null);
                                    childAt2.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
                                    childAt2.setVisibility(0);
                                }
                            }
                            i17++;
                            i16 = 1;
                        }
                    }
                    if (!zB && appBarLayout.f20987e && (arrayList = (ArrayList) ((D) coordinatorLayout.f12648b.c).get(appBarLayout)) != null && !arrayList.isEmpty()) {
                        for (int i18 = 0; i18 < arrayList.size(); i18++) {
                            View view2 = (View) arrayList.get(i18);
                            p026c0.b bVar = ((e) view2.getLayoutParams()).f13951a;
                            if (bVar != null) {
                                bVar.h(coordinatorLayout, view2, appBarLayout);
                            }
                        }
                    }
                    appBarLayout.e(w());
                    H(coordinatorLayout, appBarLayout, iN, iN < iY ? -1 : 1, false);
                    i12 = i15;
                }
            }
            if (AbstractC0872f0.e(coordinatorLayout) != null) {
                return i12;
            }
            AbstractC0872f0.o(coordinatorLayout, new b(coordinatorLayout, this, appBarLayout));
            return i12;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            this.f2436f = -1;
            this.f2438h = -1;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }
}
