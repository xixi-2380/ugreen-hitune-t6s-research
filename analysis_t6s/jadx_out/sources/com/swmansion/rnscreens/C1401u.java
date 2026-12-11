package com.swmansion.rnscreens;

import android.app.Activity;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.AbstractC0872f0;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.views.view.ReactViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: renamed from: com.swmansion.rnscreens.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1401u extends ReactViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReactContext f26202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26203b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f26204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M4.g f26207g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1401u(ThemedReactContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        this.f26202a = reactContext;
        C1400t c1400t = new C1400t(this);
        Activity currentActivity = reactContext.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("[RNScreens] Context detached from activity while creating ScreenFooter");
        }
        View decorView = currentActivity.getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView, "getDecorView(...)");
        AbstractC0872f0.q(decorView, c1400t);
        this.f26207g = new M4.g(this, 1);
    }

    public static final int c(C1401u c1401u, float f10) {
        C1395n screenParent = c1401u.getScreenParent();
        return screenParent != null ? screenParent.getTop() : (int) F0.a.M(c1401u.g(4), c1401u.g(3), f10);
    }

    private final boolean getHasReceivedInitialLayoutFromParent() {
        return this.f26203b > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getReactHeight() {
        return getMeasuredHeight();
    }

    private final int getReactWidth() {
        return getMeasuredWidth();
    }

    private final C1395n getScreenParent() {
        ViewParent parent = getParent();
        if (parent instanceof C1395n) {
            return (C1395n) parent;
        }
        return null;
    }

    private final BottomSheetBehavior<C1395n> getSheetBehavior() {
        C1395n screenParent = getScreenParent();
        if (screenParent != null) {
            return screenParent.getSheetBehavior();
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void d(int i3, int i10, int i11, int i12) {
        int iMax = ((i3 - i10) - i11) - Math.max(i12, 0);
        int reactHeight = getReactHeight();
        setTop(Math.max(iMax, 0));
        setBottom(getTop() + reactHeight);
    }

    public final void e(int i3) {
        this.f26203b = i3;
        int reactHeight = getReactHeight();
        BottomSheetBehavior<C1395n> sheetBehavior = getSheetBehavior();
        if (sheetBehavior == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        d(i3, reactHeight, g(sheetBehavior.f21071L), 0);
    }

    public final void f(BottomSheetBehavior bottomSheetBehavior) {
        if (this.f26206f) {
            return;
        }
        bottomSheetBehavior.w(this.f26207g);
        this.f26206f = true;
    }

    public final int g(int i3) {
        BottomSheetBehavior<C1395n> sheetBehavior = getSheetBehavior();
        if (sheetBehavior == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (i3 == 3) {
            return sheetBehavior.E();
        }
        if (i3 == 4) {
            return this.f26203b - (sheetBehavior.f21094f ? -1 : sheetBehavior.f21092e);
        }
        if (i3 == 5) {
            return this.f26203b;
        }
        if (i3 == 6) {
            return (int) ((1 - sheetBehavior.f21065F) * this.f26203b);
        }
        throw new IllegalArgumentException("[RNScreens] use of stable-state method for unstable state");
    }

    public final ReactContext getReactContext() {
        return this.f26202a;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        BottomSheetBehavior<C1395n> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            f(sheetBehavior);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BottomSheetBehavior<C1395n> sheetBehavior = getSheetBehavior();
        if (sheetBehavior == null || !this.f26206f) {
            return;
        }
        sheetBehavior.f21081W.remove(this.f26207g);
        this.f26206f = false;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        if (getHasReceivedInitialLayoutFromParent()) {
            int i13 = this.f26203b;
            int i14 = i12 - i10;
            BottomSheetBehavior<C1395n> sheetBehavior = getSheetBehavior();
            if (sheetBehavior == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            d(i13, i14, g(sheetBehavior.f21071L), this.f26205e);
        }
    }
}
