package com.google.android.material.bottomsheet;

import A.n;
import Ba.l;
import C4.C0171f;
import M4.a;
import M4.c;
import M4.d;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.activity.C0299b;
import androidx.appcompat.widget.d1;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.C0863b;
import androidx.core.view.W;
import androidx.customview.widget.g;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import p026c0.b;
import p026c0.e;
import p031c5.f;
import p031c5.k;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BottomSheetBehavior<V extends View> extends b implements W4.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final d f21060A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ValueAnimator f21061B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f21062C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f21063D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f21064E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f21065F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f21066G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final float f21067H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f21068I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f21069J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f21070K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f21071L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public g f21072M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f21073N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f21074O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f21075P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final float f21076Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f21077R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f21078S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f21079T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public WeakReference f21080U;
    public WeakReference V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final ArrayList f21081W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public VelocityTracker f21082X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public W4.g f21083Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f21084Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21085a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f21086a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21087b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f21088b0;
    public final float c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public HashMap f21089c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21090d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final SparseIntArray f21091d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21092e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final K1.d f21093e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f21096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p031c5.g f21097i;
    public final ColorStateList j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f21099m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f21100n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f21101o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f21102p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f21103q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f21104r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f21105s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f21106t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f21107u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f21108v;
    public int w;
    public final boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final k f21109y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f21110z;

    public BottomSheetBehavior() {
        this.f21085a = 0;
        this.f21087b = true;
        this.k = -1;
        this.f21098l = -1;
        this.f21060A = new d(this);
        this.f21065F = 0.5f;
        this.f21067H = -1.0f;
        this.f21070K = true;
        this.f21071L = 4;
        this.f21076Q = 0.1f;
        this.f21081W = new ArrayList();
        this.f21086a0 = -1;
        this.f21091d0 = new SparseIntArray();
        this.f21093e0 = new K1.d(this, 1);
    }

    public static View B(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        if (W.h(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewB = B(viewGroup.getChildAt(i3));
            if (viewB != null) {
                return viewB;
            }
        }
        return null;
    }

    public static BottomSheetBehavior C(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof e)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        b bVar = ((e) layoutParams).f13951a;
        if (bVar instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) bVar;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    public static int D(int i3, int i10, int i11, int i12) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, i10, i12);
        if (i11 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i11), Pow2.MAX_POW2);
        }
        if (size != 0) {
            i11 = Math.min(size, i11);
        }
        return View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE);
    }

    public final void A(int i3) {
        float f10;
        float fE;
        View view = (View) this.f21080U.get();
        if (view != null) {
            ArrayList arrayList = this.f21081W;
            if (arrayList.isEmpty()) {
                return;
            }
            int i10 = this.f21066G;
            if (i3 > i10 || i10 == E()) {
                int i11 = this.f21066G;
                f10 = i11 - i3;
                fE = this.f21079T - i11;
            } else {
                int i12 = this.f21066G;
                f10 = i12 - i3;
                fE = i12 - E();
            }
            float f11 = f10 / fE;
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                ((a) arrayList.get(i13)).b(view, f11);
            }
        }
    }

    public final int E() {
        if (this.f21087b) {
            return this.f21063D;
        }
        return Math.max(this.f21062C, this.f21104r ? 0 : this.w);
    }

    public final int F(int i3) {
        if (i3 == 3) {
            return E();
        }
        if (i3 == 4) {
            return this.f21066G;
        }
        if (i3 == 5) {
            return this.f21079T;
        }
        if (i3 == 6) {
            return this.f21064E;
        }
        throw new IllegalArgumentException(B.b(i3, "Invalid state to get top offset: "));
    }

    public final boolean G() {
        WeakReference weakReference = this.f21080U;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f21080U.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void H() {
        this.f21084Z = -1;
        this.f21086a0 = -1;
        VelocityTracker velocityTracker = this.f21082X;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f21082X = null;
        }
    }

    public final void I(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f21062C = i3;
        S(this.f21071L, true);
    }

    public final void J(boolean z10) {
        if (this.f21087b == z10) {
            return;
        }
        this.f21087b = z10;
        if (this.f21080U != null) {
            x();
        }
        O((this.f21087b && this.f21071L == 6) ? 3 : this.f21071L);
        S(this.f21071L, true);
        R();
    }

    public final void K(float f10) {
        if (f10 <= CropImageView.DEFAULT_ASPECT_RATIO || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f21065F = f10;
        if (this.f21080U != null) {
            this.f21064E = (int) ((1.0f - f10) * this.f21079T);
        }
    }

    public final void L(boolean z10) {
        if (this.f21068I != z10) {
            this.f21068I = z10;
            if (!z10 && this.f21071L == 5) {
                N(4);
            }
            R();
        }
    }

    public final void M(int i3) {
        if (i3 == -1) {
            if (this.f21094f) {
                return;
            } else {
                this.f21094f = true;
            }
        } else {
            if (!this.f21094f && this.f21092e == i3) {
                return;
            }
            this.f21094f = false;
            this.f21092e = Math.max(0, i3);
        }
        U();
    }

    public final void N(int i3) {
        if (i3 == 1 || i3 == 2) {
            throw new IllegalArgumentException(d1.p(i3 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally.", new StringBuilder("STATE_")));
        }
        if (!this.f21068I && i3 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i3);
            return;
        }
        int i10 = (i3 == 6 && this.f21087b && F(i3) <= this.f21063D) ? 3 : i3;
        WeakReference weakReference = this.f21080U;
        if (weakReference == null || weakReference.get() == null) {
            O(i3);
            return;
        }
        View view = (View) this.f21080U.get();
        l lVar = new l(this, view, i10, 2, false);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if (view.isAttachedToWindow()) {
                view.post(lVar);
                return;
            }
        }
        lVar.run();
    }

    public final void O(int i3) {
        View view;
        if (this.f21071L == i3) {
            return;
        }
        this.f21071L = i3;
        if (i3 != 4 && i3 != 3 && i3 != 6) {
            boolean z10 = this.f21068I;
        }
        WeakReference weakReference = this.f21080U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i10 = 0;
        if (i3 == 3) {
            T(true);
        } else if (i3 == 6 || i3 == 5 || i3 == 4) {
            T(false);
        }
        S(i3, true);
        while (true) {
            ArrayList arrayList = this.f21081W;
            if (i10 >= arrayList.size()) {
                R();
                return;
            } else {
                ((a) arrayList.get(i10)).c(i3, view);
                i10++;
            }
        }
    }

    public final boolean P(View view, float f10) {
        if (this.f21069J) {
            return true;
        }
        if (view.getTop() < this.f21066G) {
            return false;
        }
        return Math.abs(((f10 * this.f21076Q) + ((float) view.getTop())) - ((float) this.f21066G)) / ((float) z()) > 0.5f;
    }

    public final void Q(View view, int i3, boolean z10) {
        int iF = F(i3);
        g gVar = this.f21072M;
        if (gVar == null || (!z10 ? gVar.t(view, view.getLeft(), iF) : gVar.r(view.getLeft(), iF))) {
            O(i3);
            return;
        }
        O(2);
        S(i3, true);
        this.f21060A.a(i3);
    }

    public final void R() {
        View view;
        int iA;
        WeakReference weakReference = this.f21080U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC0872f0.l(524288, view);
        AbstractC0872f0.i(0, view);
        AbstractC0872f0.l(262144, view);
        AbstractC0872f0.i(0, view);
        AbstractC0872f0.l(1048576, view);
        AbstractC0872f0.i(0, view);
        SparseIntArray sparseIntArray = this.f21091d0;
        int i3 = sparseIntArray.get(0, -1);
        if (i3 != -1) {
            AbstractC0872f0.l(i3, view);
            AbstractC0872f0.i(0, view);
            sparseIntArray.delete(0);
        }
        int i10 = 6;
        if (!this.f21087b && this.f21071L != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            n nVar = new n(this, i10, 6);
            ArrayList arrayListG = AbstractC0872f0.g(view);
            int i11 = 0;
            while (true) {
                if (i11 >= arrayListG.size()) {
                    int i12 = 0;
                    int i13 = -1;
                    while (true) {
                        int[] iArr = AbstractC0872f0.f12747d;
                        if (i12 >= 32 || i13 != -1) {
                            break;
                        }
                        int i14 = iArr[i12];
                        boolean z10 = true;
                        for (int i15 = 0; i15 < arrayListG.size(); i15++) {
                            z10 &= ((o0.d) arrayListG.get(i15)).a() != i14;
                        }
                        if (z10) {
                            i13 = i14;
                        }
                        i12++;
                    }
                    iA = i13;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((o0.d) arrayListG.get(i11)).f36224a).getLabel())) {
                    iA = ((o0.d) arrayListG.get(i11)).a();
                    break;
                }
                i11++;
            }
            if (iA != -1) {
                o0.d dVar = new o0.d(null, iA, string, nVar, null);
                C0863b c0863bD = AbstractC0872f0.d(view);
                if (c0863bD == null) {
                    c0863bD = new C0863b();
                }
                AbstractC0872f0.o(view, c0863bD);
                AbstractC0872f0.l(dVar.a(), view);
                AbstractC0872f0.g(view).add(dVar);
                AbstractC0872f0.i(0, view);
            }
            sparseIntArray.put(0, iA);
        }
        if (this.f21068I) {
            int i16 = 5;
            if (this.f21071L != 5) {
                AbstractC0872f0.m(view, o0.d.f36217o, new n(this, i16, 6));
            }
        }
        int i17 = this.f21071L;
        int i18 = 4;
        int i19 = 3;
        if (i17 == 3) {
            AbstractC0872f0.m(view, o0.d.f36216n, new n(this, this.f21087b ? 4 : 6, 6));
            return;
        }
        if (i17 == 4) {
            AbstractC0872f0.m(view, o0.d.f36215m, new n(this, this.f21087b ? 3 : 6, 6));
        } else {
            if (i17 != 6) {
                return;
            }
            AbstractC0872f0.m(view, o0.d.f36216n, new n(this, i18, 6));
            AbstractC0872f0.m(view, o0.d.f36215m, new n(this, i19, 6));
        }
    }

    public final void S(int i3, boolean z10) {
        p031c5.g gVar;
        if (i3 == 2) {
            return;
        }
        boolean z11 = this.f21071L == 3 && (this.x || G());
        if (this.f21110z == z11 || (gVar = this.f21097i) == null) {
            return;
        }
        this.f21110z = z11;
        ValueAnimator valueAnimator = this.f21061B;
        if (z10 && valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            } else {
                valueAnimator.setFloatValues(gVar.f14079a.f14073i, z11 ? y() : 1.0f);
                valueAnimator.start();
                return;
            }
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float fY = this.f21110z ? y() : 1.0f;
        f fVar = gVar.f14079a;
        if (fVar.f14073i != fY) {
            fVar.f14073i = fY;
            gVar.f14082e = true;
            gVar.invalidateSelf();
        }
    }

    public final void T(boolean z10) {
        WeakReference weakReference = this.f21080U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f21089c0 != null) {
                    return;
                } else {
                    this.f21089c0 = new HashMap(childCount);
                }
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                if (childAt != this.f21080U.get() && z10) {
                    this.f21089c0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z10) {
                return;
            }
            this.f21089c0 = null;
        }
    }

    public final void U() {
        View view;
        if (this.f21080U != null) {
            x();
            if (this.f21071L != 4 || (view = (View) this.f21080U.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // W4.b
    public final void a() {
        W4.g gVar = this.f21083Y;
        if (gVar == null) {
            return;
        }
        if (gVar.f5556f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        C0299b c0299b = gVar.f5556f;
        gVar.f5556f = null;
        if (c0299b == null) {
            return;
        }
        AnimatorSet animatorSetA = gVar.a();
        animatorSetA.setDuration(gVar.f5555e);
        animatorSetA.start();
    }

    @Override // W4.b
    public final void b(C0299b c0299b) {
        W4.g gVar = this.f21083Y;
        if (gVar == null) {
            return;
        }
        gVar.f5556f = c0299b;
    }

    @Override // W4.b
    public final void c(C0299b c0299b) {
        W4.g gVar = this.f21083Y;
        if (gVar == null) {
            return;
        }
        if (gVar.f5556f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        C0299b c0299b2 = gVar.f5556f;
        gVar.f5556f = c0299b;
        if (c0299b2 == null) {
            return;
        }
        gVar.b(c0299b.c);
    }

    @Override // W4.b
    public final void d() {
        W4.g gVar = this.f21083Y;
        if (gVar == null) {
            return;
        }
        int i3 = gVar.f5554d;
        int i10 = gVar.c;
        C0299b c0299b = gVar.f5556f;
        gVar.f5556f = null;
        if (c0299b != null) {
            float f10 = c0299b.c;
            if (Build.VERSION.SDK_INT >= 34) {
                if (!this.f21068I) {
                    AnimatorSet animatorSetA = gVar.a();
                    animatorSetA.setDuration(G4.a.c(i10, f10, i3));
                    animatorSetA.start();
                    N(4);
                    return;
                }
                J4.a aVar = new J4.a(this, 1);
                View view = gVar.f5553b;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getScaleY() * view.getHeight());
                objectAnimatorOfFloat.setInterpolator(new B0.a(1));
                objectAnimatorOfFloat.setDuration(G4.a.c(i10, f10, i3));
                objectAnimatorOfFloat.addListener(new J4.a(gVar, 2));
                objectAnimatorOfFloat.addListener(aVar);
                objectAnimatorOfFloat.start();
                return;
            }
        }
        N(this.f21068I ? 5 : 4);
    }

    @Override // p026c0.b
    public final void g(e eVar) {
        this.f21080U = null;
        this.f21072M = null;
        this.f21083Y = null;
    }

    @Override // p026c0.b
    public final void j() {
        this.f21080U = null;
        this.f21072M = null;
        this.f21083Y = null;
    }

    @Override // p026c0.b
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i3;
        g gVar;
        if (!view.isShown() || !this.f21070K) {
            this.f21073N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            H();
        }
        if (this.f21082X == null) {
            this.f21082X = VelocityTracker.obtain();
        }
        this.f21082X.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.f21086a0 = (int) motionEvent.getY();
            if (this.f21071L != 2) {
                WeakReference weakReference = this.V;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.i(view2, x, this.f21086a0)) {
                    this.f21084Z = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f21088b0 = true;
                }
            }
            this.f21073N = this.f21084Z == -1 && !coordinatorLayout.i(view, x, this.f21086a0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f21088b0 = false;
            this.f21084Z = -1;
            if (this.f21073N) {
                this.f21073N = false;
                return false;
            }
        }
        if (this.f21073N || (gVar = this.f21072M) == null || !gVar.s(motionEvent)) {
            WeakReference weakReference2 = this.V;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.f21073N || this.f21071L == 1 || coordinatorLayout.i(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f21072M == null || (i3 = this.f21086a0) == -1 || Math.abs(i3 - motionEvent.getY()) <= this.f21072M.f12840b) {
                return false;
            }
        }
        return true;
    }

    @Override // p026c0.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i3) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int i10 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i11 = 0;
        if (this.f21080U == null) {
            this.f21095g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z10 = (Build.VERSION.SDK_INT < 29 || this.f21100n || this.f21094f) ? false : true;
            if (this.f21101o || this.f21102p || this.f21103q || this.f21105s || this.f21106t || this.f21107u || z10) {
                com.google.android.material.internal.k.d(view, new C0171f(this, z10, i10));
            }
            AbstractC0872f0.q(view, new M4.k(view));
            this.f21080U = new WeakReference(view);
            this.f21083Y = new W4.g(view);
            p031c5.g gVar = this.f21097i;
            if (gVar != null) {
                view.setBackground(gVar);
                float fE = this.f21067H;
                if (fE == -1.0f) {
                    fE = W.e(view);
                }
                gVar.j(fE);
            } else {
                ColorStateList colorStateList = this.j;
                if (colorStateList != null) {
                    W.i(view, colorStateList);
                }
            }
            R();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f21072M == null) {
            this.f21072M = new g(coordinatorLayout.getContext(), coordinatorLayout, this.f21093e0);
        }
        int top = view.getTop();
        coordinatorLayout.k(i3, view);
        this.f21078S = coordinatorLayout.getWidth();
        this.f21079T = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f21077R = height;
        int iMin = this.f21079T;
        int i12 = iMin - height;
        int i13 = this.w;
        if (i12 < i13) {
            if (this.f21104r) {
                int i14 = this.f21098l;
                if (i14 != -1) {
                    iMin = Math.min(iMin, i14);
                }
                this.f21077R = iMin;
            } else {
                int iMin2 = iMin - i13;
                int i15 = this.f21098l;
                if (i15 != -1) {
                    iMin2 = Math.min(iMin2, i15);
                }
                this.f21077R = iMin2;
            }
        }
        this.f21063D = Math.max(0, this.f21079T - this.f21077R);
        this.f21064E = (int) ((1.0f - this.f21065F) * this.f21079T);
        x();
        int i16 = this.f21071L;
        if (i16 == 3) {
            view.offsetTopAndBottom(E());
        } else if (i16 == 6) {
            view.offsetTopAndBottom(this.f21064E);
        } else if (this.f21068I && i16 == 5) {
            view.offsetTopAndBottom(this.f21079T);
        } else if (i16 == 4) {
            view.offsetTopAndBottom(this.f21066G);
        } else if (i16 == 1 || i16 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        S(this.f21071L, false);
        this.V = new WeakReference(B(view));
        while (true) {
            ArrayList arrayList = this.f21081W;
            if (i11 >= arrayList.size()) {
                return true;
            }
            ((a) arrayList.get(i11)).a(view);
            i11++;
        }
    }

    @Override // p026c0.b
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i3, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(D(i3, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, this.k, marginLayoutParams.width), D(i11, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f21098l, marginLayoutParams.height));
        return true;
    }

    @Override // p026c0.b
    public final boolean n(View view) {
        WeakReference weakReference = this.V;
        return (weakReference == null || view != weakReference.get() || this.f21071L == 3) ? false : true;
    }

    @Override // p026c0.b
    public final void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i10, int[] iArr, int i11) {
        if (i11 == 1) {
            return;
        }
        WeakReference weakReference = this.V;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i12 = top - i10;
        if (i10 > 0) {
            if (i12 < E()) {
                int iE = top - E();
                iArr[1] = iE;
                int i13 = -iE;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                view.offsetTopAndBottom(i13);
                O(3);
            } else {
                if (!this.f21070K) {
                    return;
                }
                iArr[1] = i10;
                WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                view.offsetTopAndBottom(-i10);
                O(1);
            }
        } else if (i10 < 0 && !view2.canScrollVertically(-1)) {
            int i14 = this.f21066G;
            if (i12 > i14 && !this.f21068I) {
                int i15 = top - i14;
                iArr[1] = i15;
                int i16 = -i15;
                WeakHashMap weakHashMap3 = AbstractC0872f0.f12745a;
                view.offsetTopAndBottom(i16);
                O(4);
            } else {
                if (!this.f21070K) {
                    return;
                }
                iArr[1] = i10;
                WeakHashMap weakHashMap4 = AbstractC0872f0.f12745a;
                view.offsetTopAndBottom(-i10);
                O(1);
            }
        }
        A(view.getTop());
        this.f21074O = i10;
        this.f21075P = true;
    }

    @Override // p026c0.b
    public final void r(View view, Parcelable parcelable) {
        c cVar = (c) parcelable;
        int i3 = this.f21085a;
        if (i3 != 0) {
            if (i3 == -1 || (i3 & 1) == 1) {
                this.f21092e = cVar.f3361d;
            }
            if (i3 == -1 || (i3 & 2) == 2) {
                this.f21087b = cVar.f3362e;
            }
            if (i3 == -1 || (i3 & 4) == 4) {
                this.f21068I = cVar.f3363f;
            }
            if (i3 == -1 || (i3 & 8) == 8) {
                this.f21069J = cVar.f3364g;
            }
        }
        int i10 = cVar.c;
        if (i10 == 1 || i10 == 2) {
            this.f21071L = 4;
        } else {
            this.f21071L = i10;
        }
    }

    @Override // p026c0.b
    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new c(this);
    }

    @Override // p026c0.b
    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i10) {
        this.f21074O = 0;
        this.f21075P = false;
        return (i3 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // p026c0.b
    public final void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i3) {
        int top;
        int top2;
        int i10;
        float yVelocity;
        int i11 = 3;
        if (view.getTop() == E()) {
            O(3);
            return;
        }
        WeakReference weakReference = this.V;
        if (weakReference != null && view2 == weakReference.get() && this.f21075P) {
            if (this.f21074O > 0) {
                if (!this.f21087b && view.getTop() > this.f21064E) {
                    i11 = 6;
                }
            } else if (this.f21068I) {
                VelocityTracker velocityTracker = this.f21082X;
                if (velocityTracker == null) {
                    yVelocity = CropImageView.DEFAULT_ASPECT_RATIO;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.c);
                    yVelocity = this.f21082X.getYVelocity(this.f21084Z);
                }
                if (P(view, yVelocity)) {
                    i11 = 5;
                } else if (this.f21074O == 0) {
                    top2 = view.getTop();
                    if (this.f21087b) {
                        i10 = this.f21064E;
                        if (top2 < i10) {
                            if (top2 >= Math.abs(top2 - this.f21066G)) {
                            }
                        } else if (Math.abs(top2 - i10) < Math.abs(top2 - this.f21066G)) {
                            i11 = 4;
                        }
                        i11 = 6;
                    } else if (Math.abs(top2 - this.f21063D) >= Math.abs(top2 - this.f21066G)) {
                        i11 = 4;
                    }
                } else {
                    if (!this.f21087b) {
                        top = view.getTop();
                        if (Math.abs(top - this.f21064E) < Math.abs(top - this.f21066G)) {
                            i11 = 6;
                        }
                    }
                    i11 = 4;
                }
            } else if (this.f21074O == 0) {
                top2 = view.getTop();
                if (this.f21087b) {
                    i10 = this.f21064E;
                    if (top2 < i10) {
                        if (top2 >= Math.abs(top2 - this.f21066G)) {
                        }
                    } else if (Math.abs(top2 - i10) < Math.abs(top2 - this.f21066G)) {
                        i11 = 4;
                    }
                    i11 = 6;
                } else if (Math.abs(top2 - this.f21063D) >= Math.abs(top2 - this.f21066G)) {
                    i11 = 4;
                }
            } else {
                if (!this.f21087b) {
                    top = view.getTop();
                    if (Math.abs(top - this.f21064E) < Math.abs(top - this.f21066G)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            Q(view, i11, false);
            this.f21075P = false;
        }
    }

    @Override // p026c0.b
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i3 = this.f21071L;
        if (i3 == 1 && actionMasked == 0) {
            return true;
        }
        g gVar = this.f21072M;
        if (gVar != null && (this.f21070K || i3 == 1)) {
            gVar.l(motionEvent);
        }
        if (actionMasked == 0) {
            H();
        }
        if (this.f21082X == null) {
            this.f21082X = VelocityTracker.obtain();
        }
        this.f21082X.addMovement(motionEvent);
        if (this.f21072M != null && ((this.f21070K || this.f21071L == 1) && actionMasked == 2 && !this.f21073N)) {
            float fAbs = Math.abs(this.f21086a0 - motionEvent.getY());
            g gVar2 = this.f21072M;
            if (fAbs > gVar2.f12840b) {
                gVar2.c(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.f21073N;
    }

    public final void w(a aVar) {
        ArrayList arrayList = this.f21081W;
        if (arrayList.contains(aVar)) {
            return;
        }
        arrayList.add(aVar);
    }

    public final void x() {
        int iZ = z();
        if (this.f21087b) {
            this.f21066G = Math.max(this.f21079T - iZ, this.f21063D);
        } else {
            this.f21066G = this.f21079T - iZ;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    public final float y() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        float f10;
        p031c5.g gVar = this.f21097i;
        float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (gVar != null && (weakReference = this.f21080U) != null && weakReference.get() != null && Build.VERSION.SDK_INT >= 31) {
            View view = (View) this.f21080U.get();
            if (G() && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                p031c5.g gVar2 = this.f21097i;
                float fA = gVar2.f14079a.f14066a.f14111e.a(gVar2.g());
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    float radius = roundedCorner.getRadius();
                    if (radius <= CropImageView.DEFAULT_ASPECT_RATIO || fA <= CropImageView.DEFAULT_ASPECT_RATIO) {
                        f10 = 0.0f;
                    } else {
                        f10 = radius / fA;
                    }
                } else {
                    f10 = 0.0f;
                }
                p031c5.g gVar3 = this.f21097i;
                float fA2 = gVar3.f14079a.f14066a.f14112f.a(gVar3.g());
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner2 != null) {
                    float radius2 = roundedCorner2.getRadius();
                    if (radius2 > CropImageView.DEFAULT_ASPECT_RATIO && fA2 > CropImageView.DEFAULT_ASPECT_RATIO) {
                        f11 = radius2 / fA2;
                    }
                }
                return Math.max(f10, f11);
            }
        }
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final int z() {
        int i3;
        if (this.f21094f) {
            return Math.min(Math.max(this.f21095g, this.f21079T - ((this.f21078S * 9) / 16)), this.f21077R) + this.f21108v;
        }
        return (this.f21100n || this.f21101o || (i3 = this.f21099m) <= 0) ? this.f21092e + this.f21108v : Math.max(this.f21092e, i3 + this.f21096h);
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i3;
        this.f21085a = 0;
        this.f21087b = true;
        this.k = -1;
        this.f21098l = -1;
        this.f21060A = new d(this);
        this.f21065F = 0.5f;
        this.f21067H = -1.0f;
        this.f21070K = true;
        this.f21071L = 4;
        this.f21076Q = 0.1f;
        this.f21081W = new ArrayList();
        this.f21086a0 = -1;
        this.f21091d0 = new SparseIntArray();
        this.f21093e0 = new K1.d(this, 1);
        this.f21096h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F4.a.f1699f);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.j = com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.f21109y = k.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        k kVar = this.f21109y;
        if (kVar != null) {
            p031c5.g gVar = new p031c5.g(kVar);
            this.f21097i = gVar;
            gVar.i(context);
            ColorStateList colorStateList = this.j;
            if (colorStateList != null) {
                this.f21097i.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f21097i.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(y(), 1.0f);
        this.f21061B = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f21061B.addUpdateListener(new H4.f(this, 1));
        this.f21067H = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f21098l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null && (i3 = typedValuePeekValue.data) == -1) {
            M(i3);
        } else {
            M(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        L(typedArrayObtainStyledAttributes.getBoolean(8, false));
        this.f21100n = typedArrayObtainStyledAttributes.getBoolean(13, false);
        J(typedArrayObtainStyledAttributes.getBoolean(6, true));
        this.f21069J = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.f21070K = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f21085a = typedArrayObtainStyledAttributes.getInt(10, 0);
        K(typedArrayObtainStyledAttributes.getFloat(7, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            I(typedValuePeekValue2.data);
        } else {
            I(typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0));
        }
        this.f21090d = typedArrayObtainStyledAttributes.getInt(11, 500);
        this.f21101o = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.f21102p = typedArrayObtainStyledAttributes.getBoolean(18, false);
        this.f21103q = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.f21104r = typedArrayObtainStyledAttributes.getBoolean(20, true);
        this.f21105s = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f21106t = typedArrayObtainStyledAttributes.getBoolean(15, false);
        this.f21107u = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.x = typedArrayObtainStyledAttributes.getBoolean(23, true);
        typedArrayObtainStyledAttributes.recycle();
        this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // p026c0.b
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i3, int i10, int i11, int[] iArr) {
    }
}
