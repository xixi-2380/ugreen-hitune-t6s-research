package com.google.android.material.sidesheet;

import M4.d;
import W4.h;
import W4.i;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.C0299b;
import androidx.appcompat.widget.d1;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import com.ugreen.unisdk.h6magic.custom.ota.a;
import com.yalantis.ucrop.view.CropImageView;
import d5.c;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p026c0.b;
import p026c0.e;
import p031c5.g;
import p031c5.j;
import p031c5.k;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SideSheetBehavior<V extends View> extends b implements W4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f21337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f21338b;
    public final ColorStateList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f21339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f21340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f21341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f21342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.customview.widget.g f21344i;
    public boolean j;
    public final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21345l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f21346m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f21347n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f21348o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference f21349p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public WeakReference f21350q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f21351r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public VelocityTracker f21352s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i f21353t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f21354u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LinkedHashSet f21355v;
    public final K1.d w;

    public SideSheetBehavior() {
        this.f21340e = new d(this);
        this.f21342g = true;
        this.f21343h = 5;
        this.k = 0.1f;
        this.f21351r = -1;
        this.f21355v = new LinkedHashSet();
        this.w = new K1.d(this, 2);
    }

    public final void A() {
        View view;
        WeakReference weakReference = this.f21349p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC0872f0.l(262144, view);
        AbstractC0872f0.i(0, view);
        AbstractC0872f0.l(1048576, view);
        AbstractC0872f0.i(0, view);
        int i3 = 5;
        if (this.f21343h != 5) {
            AbstractC0872f0.m(view, o0.d.f36217o, new F8.i(this, i3));
        }
        int i10 = 3;
        if (this.f21343h != 3) {
            AbstractC0872f0.m(view, o0.d.f36215m, new F8.i(this, i10));
        }
    }

    @Override // W4.b
    public final void a() {
        i iVar = this.f21353t;
        if (iVar == null) {
            return;
        }
        View view = iVar.f5553b;
        if (iVar.f5556f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        C0299b c0299b = iVar.f5556f;
        iVar.f5556f = null;
        if (c0299b == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i3), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(iVar.f5555e);
        animatorSet.start();
    }

    @Override // W4.b
    public final void b(C0299b c0299b) {
        i iVar = this.f21353t;
        if (iVar == null) {
            return;
        }
        iVar.f5556f = c0299b;
    }

    @Override // W4.b
    public final void c(C0299b c0299b) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        i iVar = this.f21353t;
        if (iVar == null) {
            return;
        }
        a aVar = this.f21337a;
        int i3 = (aVar == null || aVar.J() == 0) ? 5 : 3;
        if (iVar.f5556f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        C0299b c0299b2 = iVar.f5556f;
        iVar.f5556f = c0299b;
        if (c0299b2 != null) {
            iVar.a(c0299b.c, i3, c0299b.f7445d == 0);
        }
        WeakReference weakReference = this.f21349p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f21349p.get();
        WeakReference weakReference2 = this.f21350q;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.f21337a.f0(marginLayoutParams, (int) ((view.getScaleX() * this.f21345l) + this.f21348o));
        view2.requestLayout();
    }

    @Override // W4.b
    public final void d() {
        int i3;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        i iVar = this.f21353t;
        if (iVar == null) {
            return;
        }
        C0299b c0299b = iVar.f5556f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        iVar.f5556f = null;
        int i10 = 5;
        if (c0299b == null || Build.VERSION.SDK_INT < 34) {
            w(5);
            return;
        }
        a aVar = this.f21337a;
        if (aVar != null && aVar.J() != 0) {
            i10 = 3;
        }
        J4.a aVar2 = new J4.a(this, 7);
        WeakReference weakReference = this.f21350q;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int iW = this.f21337a.w(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: d5.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f30016a.f21337a.f0(marginLayoutParams, G4.a.c(iW, valueAnimator.getAnimatedFraction(), 0));
                    view.requestLayout();
                }
            };
        }
        View view2 = iVar.f5553b;
        boolean z10 = c0299b.f7445d == 0;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        boolean z11 = (Gravity.getAbsoluteGravity(i10, view2.getLayoutDirection()) & 3) == 3;
        float scaleX = view2.getScaleX() * view2.getWidth();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            i3 = z11 ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin;
        } else {
            i3 = 0;
        }
        float f10 = scaleX + i3;
        Property property = View.TRANSLATION_X;
        if (z11) {
            f10 = -f10;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, f10);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new B0.a(1));
        objectAnimatorOfFloat.setDuration(G4.a.c(iVar.c, c0299b.c, iVar.f5554d));
        objectAnimatorOfFloat.addListener(new h(iVar, z10, i10));
        objectAnimatorOfFloat.addListener(aVar2);
        objectAnimatorOfFloat.start();
    }

    @Override // p026c0.b
    public final void g(e eVar) {
        this.f21349p = null;
        this.f21344i = null;
        this.f21353t = null;
    }

    @Override // p026c0.b
    public final void j() {
        this.f21349p = null;
        this.f21344i = null;
        this.f21353t = null;
    }

    @Override // p026c0.b
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        androidx.customview.widget.g gVar;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && AbstractC0872f0.f(view) == null) || !this.f21342g) {
            this.j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.f21352s) != null) {
            velocityTracker.recycle();
            this.f21352s = null;
        }
        if (this.f21352s == null) {
            this.f21352s = VelocityTracker.obtain();
        }
        this.f21352s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f21354u = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.j) {
            this.j = false;
            return false;
        }
        return (this.j || (gVar = this.f21344i) == null || !gVar.s(motionEvent)) ? false : true;
    }

    @Override // p026c0.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i3) {
        View view2;
        View view3;
        int i10;
        View viewFindViewById;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int i11 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        WeakReference weakReference = this.f21349p;
        g gVar = this.f21338b;
        int iG = 0;
        if (weakReference == null) {
            this.f21349p = new WeakReference(view);
            this.f21353t = new i(view);
            if (gVar != null) {
                view.setBackground(gVar);
                float fE = this.f21341f;
                if (fE == -1.0f) {
                    fE = W.e(view);
                }
                gVar.j(fE);
            } else {
                ColorStateList colorStateList = this.c;
                if (colorStateList != null) {
                    W.i(view, colorStateList);
                }
            }
            int i12 = this.f21343h == 5 ? 4 : 0;
            if (view.getVisibility() != i12) {
                view.setVisibility(i12);
            }
            A();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (AbstractC0872f0.f(view) == null) {
                AbstractC0872f0.p(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i13 = Gravity.getAbsoluteGravity(((e) view.getLayoutParams()).c, i3) == 3 ? 1 : 0;
        a aVar = this.f21337a;
        if (aVar == null || aVar.J() != i13) {
            e eVar = null;
            k kVar = this.f21339d;
            if (i13 == 0) {
                this.f21337a = new d5.a(this, i11);
                if (kVar != null) {
                    WeakReference weakReference2 = this.f21349p;
                    if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof e)) {
                        eVar = (e) view3.getLayoutParams();
                    }
                    if (eVar == null || ((ViewGroup.MarginLayoutParams) eVar).rightMargin <= 0) {
                        j jVarE = kVar.e();
                        jVarE.f14103f = new p031c5.a(CropImageView.DEFAULT_ASPECT_RATIO);
                        jVarE.f14104g = new p031c5.a(CropImageView.DEFAULT_ASPECT_RATIO);
                        k kVarA = jVarE.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(kVarA);
                        }
                    }
                }
            } else {
                if (i13 != 1) {
                    throw new IllegalArgumentException(d1.m(i13, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                }
                this.f21337a = new d5.a(this, iG);
                if (kVar != null) {
                    WeakReference weakReference3 = this.f21349p;
                    if (weakReference3 != null && (view2 = (View) weakReference3.get()) != null && (view2.getLayoutParams() instanceof e)) {
                        eVar = (e) view2.getLayoutParams();
                    }
                    if (eVar == null || ((ViewGroup.MarginLayoutParams) eVar).leftMargin <= 0) {
                        j jVarE2 = kVar.e();
                        jVarE2.f14102e = new p031c5.a(CropImageView.DEFAULT_ASPECT_RATIO);
                        jVarE2.f14105h = new p031c5.a(CropImageView.DEFAULT_ASPECT_RATIO);
                        k kVarA2 = jVarE2.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(kVarA2);
                        }
                    }
                }
            }
        }
        if (this.f21344i == null) {
            this.f21344i = new androidx.customview.widget.g(coordinatorLayout.getContext(), coordinatorLayout, this.w);
        }
        int iG2 = this.f21337a.G(view);
        coordinatorLayout.k(i3, view);
        this.f21346m = coordinatorLayout.getWidth();
        this.f21347n = this.f21337a.H(coordinatorLayout);
        this.f21345l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f21348o = marginLayoutParams != null ? this.f21337a.h(marginLayoutParams) : 0;
        int i14 = this.f21343h;
        if (i14 == 1 || i14 == 2) {
            iG = iG2 - this.f21337a.G(view);
        } else if (i14 != 3) {
            if (i14 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f21343h);
            }
            iG = this.f21337a.D();
        }
        view.offsetLeftAndRight(iG);
        if (this.f21350q == null && (i10 = this.f21351r) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i10)) != null) {
            this.f21350q = new WeakReference(viewFindViewById);
        }
        Iterator it = this.f21355v.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // p026c0.b
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i3, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i11, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // p026c0.b
    public final void r(View view, Parcelable parcelable) {
        int i3 = ((c) parcelable).c;
        if (i3 == 1 || i3 == 2) {
            i3 = 5;
        }
        this.f21343h = i3;
    }

    @Override // p026c0.b
    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new c(this);
    }

    @Override // p026c0.b
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f21343h == 1 && actionMasked == 0) {
            return true;
        }
        if (y()) {
            this.f21344i.l(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f21352s) != null) {
            velocityTracker.recycle();
            this.f21352s = null;
        }
        if (this.f21352s == null) {
            this.f21352s = VelocityTracker.obtain();
        }
        this.f21352s.addMovement(motionEvent);
        if (y() && actionMasked == 2 && !this.j && y()) {
            float fAbs = Math.abs(this.f21354u - motionEvent.getX());
            androidx.customview.widget.g gVar = this.f21344i;
            if (fAbs > gVar.f12840b) {
                gVar.c(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.j;
    }

    public final void w(int i3) {
        if (i3 == 1 || i3 == 2) {
            throw new IllegalArgumentException(d1.p(i3 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally.", new StringBuilder("STATE_")));
        }
        WeakReference weakReference = this.f21349p;
        if (weakReference == null || weakReference.get() == null) {
            x(i3);
            return;
        }
        View view = (View) this.f21349p.get();
        E5.h hVar = new E5.h(this, i3, 8);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if (view.isAttachedToWindow()) {
                view.post(hVar);
                return;
            }
        }
        hVar.run();
    }

    public final void x(int i3) {
        View view;
        if (this.f21343h == i3) {
            return;
        }
        this.f21343h = i3;
        WeakReference weakReference = this.f21349p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i10 = this.f21343h == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
        Iterator it = this.f21355v.iterator();
        if (it.hasNext()) {
            throw AbstractC1141j.j(it);
        }
        A();
    }

    public final boolean y() {
        if (this.f21344i != null) {
            return this.f21342g || this.f21343h == 1;
        }
        return false;
    }

    public final void z(View view, int i3, boolean z10) {
        int iB;
        if (i3 == 3) {
            iB = this.f21337a.B();
        } else {
            if (i3 != 5) {
                throw new IllegalArgumentException(B.b(i3, "Invalid state to get outer edge offset: "));
            }
            iB = this.f21337a.D();
        }
        androidx.customview.widget.g gVar = this.f21344i;
        if (gVar == null || (!z10 ? gVar.t(view, iB, view.getTop()) : gVar.r(iB, view.getTop()))) {
            x(i3);
        } else {
            x(2);
            this.f21340e.a(i3);
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.f21340e = new d(this);
        this.f21342g = true;
        this.f21343h = 5;
        this.k = 0.1f;
        this.f21351r = -1;
        this.f21355v = new LinkedHashSet();
        this.w = new K1.d(this, 2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F4.a.f1688G);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.c = a.u(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f21339d = k.b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.f21351r = resourceId;
            WeakReference weakReference = this.f21350q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f21350q = null;
            WeakReference weakReference2 = this.f21349p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        k kVar = this.f21339d;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.f21338b = gVar;
            gVar.i(context);
            ColorStateList colorStateList = this.c;
            if (colorStateList != null) {
                this.f21338b.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f21338b.setTint(typedValue.data);
            }
        }
        this.f21341f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.f21342g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
