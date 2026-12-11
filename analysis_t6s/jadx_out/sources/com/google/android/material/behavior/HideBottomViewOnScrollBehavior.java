package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p000a.a;
import p026c0.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21047b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f21048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TimeInterpolator f21049e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewPropertyAnimator f21052h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f21046a = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21050f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21051g = 2;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // p026c0.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i3) {
        this.f21050f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f21047b = a.o0(view.getContext(), R.attr.motionDurationLong2, 225);
        this.c = a.o0(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f21048d = a.p0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, G4.a.f2125d);
        this.f21049e = a.p0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, G4.a.c);
        return false;
    }

    @Override // p026c0.b
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i3, int i10, int i11, int[] iArr) {
        LinkedHashSet linkedHashSet = this.f21046a;
        if (i3 > 0) {
            if (this.f21051g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f21052h;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f21051g = 1;
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                throw AbstractC1141j.j(it);
            }
            this.f21052h = view.animate().translationY(this.f21050f).setInterpolator(this.f21049e).setDuration(this.c).setListener(new J4.a(this, 0));
            return;
        }
        if (i3 >= 0 || this.f21051g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f21052h;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f21051g = 2;
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            throw AbstractC1141j.j(it2);
        }
        this.f21052h = view.animate().translationY(0).setInterpolator(this.f21048d).setDuration(this.f21047b).setListener(new J4.a(this, 0));
    }

    @Override // p026c0.b
    public boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i10) {
        return i3 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
