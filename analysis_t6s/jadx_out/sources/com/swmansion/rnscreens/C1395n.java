package com.swmansion.rnscreens;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.core.view.C0896t;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;

/* JADX INFO: renamed from: com.swmansion.rnscreens.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1395n extends AbstractC1387f implements InterfaceC1398q, L7.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f26172A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Boolean f26173B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Boolean f26174C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f26175D;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThemedReactContext f26176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC1405y f26177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C1396o f26178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Screen$ActivityState f26179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f26180i;
    public Screen$StackPresentation j;
    public Screen$ReplaceAnimation k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Screen$StackAnimation f26181l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Integer f26182m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f26183n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Boolean f26184o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f26185p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26186q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f26187r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f26188s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List f26189t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f26190u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f26191v;
    public boolean w;
    public float x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f26192y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C1401u f26193z;

    public C1395n(ThemedReactContext themedReactContext) {
        super(themedReactContext);
        this.f26176e = themedReactContext;
        this.j = Screen$StackPresentation.PUSH;
        this.k = Screen$ReplaceAnimation.POP;
        this.f26181l = Screen$StackAnimation.DEFAULT;
        this.f26188s = true;
        this.f26189t = kotlin.collections.t.d0(Double.valueOf(1.0d));
        this.f26190u = -1;
        this.w = true;
        this.x = 24.0f;
        setLayoutParams(new WindowManager.LayoutParams(2));
        this.f26175D = true;
    }

    public static void b(ViewGroup viewGroup) {
        int i3 = 0;
        while (true) {
            if (!(i3 < viewGroup.getChildCount())) {
                return;
            }
            int i10 = i3 + 1;
            View childAt = viewGroup.getChildAt(i3);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            viewGroup.endViewTransition(childAt);
            if (childAt instanceof K) {
                b(((K) childAt).getToolbar());
            }
            if (childAt instanceof ViewGroup) {
                b((ViewGroup) childAt);
            }
            i3 = i10;
        }
    }

    public static boolean c(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt instanceof WebView) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && c((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    public final void d(ViewGroup viewGroup) {
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if ((viewGroup instanceof SwipeRefreshLayout) && (childAt instanceof ImageView)) {
                    viewGroup.addView(new View(getContext()), i3);
                } else if (childAt != null) {
                    viewGroup.startViewTransition(childAt);
                }
                if (childAt instanceof K) {
                    d(((K) childAt).getToolbar());
                }
                if (childAt instanceof ViewGroup) {
                    d((ViewGroup) childAt);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray container) {
        kotlin.jvm.internal.h.g(container, "container");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray container) {
        kotlin.jvm.internal.h.g(container, "container");
    }

    public final Screen$ActivityState getActivityState() {
        return this.f26179h;
    }

    @Override // L7.b
    public androidx.fragment.app.H getAssociatedFragment() {
        return getFragment();
    }

    public final C1396o getContainer() {
        return this.f26178g;
    }

    public final r getContentWrapper() {
        Object next;
        C0896t c0896t = new C0896t(this, 1);
        do {
            if (!c0896t.hasNext()) {
                next = null;
                break;
            }
            next = c0896t.next();
        } while (!(((View) next) instanceof r));
        if (next instanceof r) {
            return (r) next;
        }
        return null;
    }

    public final C1401u getFooter() {
        return this.f26193z;
    }

    public final androidx.fragment.app.H getFragment() {
        InterfaceC1405y interfaceC1405y = this.f26177f;
        if (interfaceC1405y != null) {
            return (ScreenFragment) interfaceC1405y;
        }
        return null;
    }

    public final InterfaceC1405y getFragmentWrapper() {
        return this.f26177f;
    }

    public final K getHeaderConfig() {
        Object next;
        C0896t c0896t = new C0896t(this, 1);
        do {
            if (!c0896t.hasNext()) {
                next = null;
                break;
            }
            next = c0896t.next();
        } while (!(((View) next) instanceof K));
        if (next instanceof K) {
            return (K) next;
        }
        return null;
    }

    public final boolean getNativeBackButtonDismissalEnabled() {
        return this.f26175D;
    }

    public final ThemedReactContext getReactContext() {
        return this.f26176e;
    }

    public final EventDispatcher getReactEventDispatcher() {
        return UIManagerHelper.getEventDispatcherForReactTag(this.f26176e, getId());
    }

    public final Screen$ReplaceAnimation getReplaceAnimation() {
        return this.k;
    }

    public final String getScreenId() {
        return this.f26183n;
    }

    public final Integer getScreenOrientation() {
        return this.f26182m;
    }

    public final BottomSheetBehavior<C1395n> getSheetBehavior() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        p026c0.e eVar = layoutParams instanceof p026c0.e ? (p026c0.e) layoutParams : null;
        p026c0.b bVar = eVar != null ? eVar.f13951a : null;
        if (bVar instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) bVar;
        }
        return null;
    }

    public final boolean getSheetClosesOnTouchOutside() {
        return this.w;
    }

    public final float getSheetCornerRadius() {
        return this.f26187r;
    }

    public final List<Double> getSheetDetents() {
        return this.f26189t;
    }

    public final float getSheetElevation() {
        return this.x;
    }

    public final boolean getSheetExpandsWhenScrolledToEdge() {
        return this.f26188s;
    }

    public final int getSheetInitialDetentIndex() {
        return this.f26191v;
    }

    public final int getSheetLargestUndimmedDetentIndex() {
        return this.f26190u;
    }

    public final boolean getShouldTriggerPostponedTransitionAfterLayout() {
        return this.f26192y;
    }

    public final Screen$StackAnimation getStackAnimation() {
        return this.f26181l;
    }

    public final Screen$StackPresentation getStackPresentation() {
        return this.j;
    }

    public final String getStatusBarStyle() {
        return this.f26172A;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        androidx.fragment.app.H fragment;
        J7.i iVar;
        super.onAttachedToWindow();
        if (!p289y3.a.P(this) || (fragment = getFragment()) == null || (iVar = ((H) fragment).f26083r) == null) {
            return;
        }
        C1388g c1388g = C1388g.f26166a;
        C1388g.f26167b.add(iVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        if (z10 && (this.f26178g instanceof D) && !p289y3.a.P(this)) {
            a(i11 - i3, i12 - i10, i10);
            Context context = getContext();
            kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            ReactContext reactContext = (ReactContext) context;
            int surfaceId = UIManagerHelper.getSurfaceId(reactContext);
            EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, getId());
            if (eventDispatcherForReactTag != null) {
                eventDispatcherForReactTag.dispatchEvent(new com.swmansion.rnscreens.events.a(surfaceId, getId(), i10));
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (p289y3.a.P(this)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setActivityState(Screen$ActivityState activityState) {
        kotlin.jvm.internal.h.g(activityState, "activityState");
        Screen$ActivityState screen$ActivityState = this.f26179h;
        if (activityState == screen$ActivityState) {
            return;
        }
        if ((this.f26178g instanceof D) && screen$ActivityState != null && activityState.compareTo(screen$ActivityState) < 0) {
            throw new IllegalStateException("[RNScreens] activityState can only progress in NativeStack");
        }
        this.f26179h = activityState;
        C1396o c1396o = this.f26178g;
        if (c1396o != null) {
            c1396o.f26196d = true;
            c1396o.g();
        }
    }

    public final void setBeingRemoved(boolean z10) {
        this.f26185p = z10;
    }

    public final void setContainer(C1396o c1396o) {
        this.f26178g = c1396o;
    }

    public final void setFooter(C1401u c1401u) {
        BottomSheetBehavior<C1395n> sheetBehavior;
        if (c1401u == null && this.f26193z != null) {
            BottomSheetBehavior<C1395n> sheetBehavior2 = getSheetBehavior();
            if (sheetBehavior2 != null) {
                C1401u c1401u2 = this.f26193z;
                kotlin.jvm.internal.h.d(c1401u2);
                if (c1401u2.f26206f) {
                    sheetBehavior2.f21081W.remove(c1401u2.f26207g);
                    c1401u2.f26206f = false;
                }
            }
        } else if (c1401u != null && (sheetBehavior = getSheetBehavior()) != null) {
            c1401u.f(sheetBehavior);
        }
        this.f26193z = c1401u;
    }

    public final void setFragmentWrapper(InterfaceC1405y interfaceC1405y) {
        this.f26177f = interfaceC1405y;
    }

    public final void setNativeBackButtonDismissalEnabled(boolean z10) {
        this.f26175D = z10;
    }

    public final void setNavigationBarHidden(Boolean bool) {
        if (bool != null) {
            com.bumptech.glide.d.f19269h = true;
        }
        this.f26174C = bool;
        InterfaceC1405y interfaceC1405y = this.f26177f;
        if (interfaceC1405y != null) {
            com.bumptech.glide.d.V(this, ((ScreenFragment) interfaceC1405y).o());
        }
    }

    public final void setReplaceAnimation(Screen$ReplaceAnimation screen$ReplaceAnimation) {
        kotlin.jvm.internal.h.g(screen$ReplaceAnimation, "<set-?>");
        this.k = screen$ReplaceAnimation;
    }

    public final void setScreenId(String str) {
        this.f26183n = str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void setScreenOrientation(String str) {
        Activity activityO;
        Integer screenOrientation;
        if (str == null) {
            this.f26182m = null;
            return;
        }
        int i3 = 1;
        com.bumptech.glide.d.f19267f = true;
        int iIntValue = -1;
        switch (str.hashCode()) {
            case -1894896954:
                i3 = !str.equals("portrait_down") ? -1 : 9;
                break;
            case 96673:
                i3 = !str.equals("all") ? -1 : 10;
                break;
            case 729267099:
                i3 = !str.equals("portrait") ? -1 : 7;
                break;
            case 1430647483:
                i3 = !str.equals("landscape") ? -1 : 6;
                break;
            case 1651658175:
                if (!str.equals("portrait_up")) {
                    i3 = -1;
                }
                break;
            case 1730732811:
                i3 = !str.equals("landscape_left") ? -1 : 8;
                break;
            case 2118770584:
                i3 = !str.equals("landscape_right") ? -1 : 0;
                break;
            default:
                i3 = -1;
                break;
        }
        this.f26182m = Integer.valueOf(i3);
        InterfaceC1405y interfaceC1405y = this.f26177f;
        if (interfaceC1405y == null || (activityO = ((ScreenFragment) interfaceC1405y).o()) == null) {
            return;
        }
        C1395n c1395nB = com.bumptech.glide.d.B(this, Screen$WindowTraits.ORIENTATION);
        if (c1395nB != null && (screenOrientation = c1395nB.getScreenOrientation()) != null) {
            iIntValue = screenOrientation.intValue();
        }
        activityO.setRequestedOrientation(iIntValue);
    }

    public final void setSheetClosesOnTouchOutside(boolean z10) {
        this.w = z10;
    }

    public final void setSheetCornerRadius(float f10) {
        if (this.f26187r == f10) {
            return;
        }
        this.f26187r = f10;
        this.f26186q = true;
    }

    public final void setSheetDetents(List<Double> list) {
        kotlin.jvm.internal.h.g(list, "<set-?>");
        this.f26189t = list;
    }

    public final void setSheetElevation(float f10) {
        this.x = f10;
    }

    public final void setSheetExpandsWhenScrolledToEdge(boolean z10) {
        this.f26188s = z10;
    }

    public final void setSheetInitialDetentIndex(int i3) {
        this.f26191v = i3;
    }

    public final void setSheetLargestUndimmedDetentIndex(int i3) {
        this.f26190u = i3;
    }

    public final void setShouldTriggerPostponedTransitionAfterLayout(boolean z10) {
        this.f26192y = z10;
    }

    public final void setStackAnimation(Screen$StackAnimation screen$StackAnimation) {
        kotlin.jvm.internal.h.g(screen$StackAnimation, "<set-?>");
        this.f26181l = screen$StackAnimation;
    }

    public final void setStackPresentation(Screen$StackPresentation screen$StackPresentation) {
        kotlin.jvm.internal.h.g(screen$StackPresentation, "<set-?>");
        this.j = screen$StackPresentation;
    }

    public final void setStatusBarAnimated(Boolean bool) {
        this.f26184o = bool;
    }

    public final void setStatusBarHidden(Boolean bool) {
        if (bool != null) {
            com.bumptech.glide.d.f19268g = true;
        }
        this.f26173B = bool;
        InterfaceC1405y interfaceC1405y = this.f26177f;
        if (interfaceC1405y != null) {
            com.bumptech.glide.d.U(this, ((ScreenFragment) interfaceC1405y).o());
        }
    }

    public final void setStatusBarStyle(String str) {
        if (str != null) {
            com.bumptech.glide.d.f19268g = true;
        }
        this.f26172A = str;
        InterfaceC1405y interfaceC1405y = this.f26177f;
        if (interfaceC1405y != null) {
            ScreenFragment screenFragment = (ScreenFragment) interfaceC1405y;
            com.bumptech.glide.d.W(this, screenFragment.o(), screenFragment.p());
        }
    }

    public final void setTransitioning(boolean z10) {
        if (this.f26180i == z10) {
            return;
        }
        this.f26180i = z10;
        boolean zC = c(this);
        if (!zC || getLayerType() == 2) {
            super.setLayerType((!z10 || zC) ? 0 : 2, null);
        }
    }

    public final void setGestureEnabled(boolean z10) {
    }

    public final void setSheetGrabberVisible(boolean z10) {
    }

    @Override // android.view.View
    public final void setLayerType(int i3, Paint paint) {
    }
}
