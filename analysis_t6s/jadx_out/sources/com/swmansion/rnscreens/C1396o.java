package com.swmansion.rnscreens;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import com.facebook.react.ReactRootView;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.uimanager.ThemedReactContext;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.swmansion.rnscreens.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class C1396o extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f26194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC0924k0 f26195b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ChoreographerFrameCallbackC1383b f26198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC1405y f26199g;

    public C1396o(Context context) {
        super(context);
        this.f26194a = new ArrayList();
        this.f26198f = new ChoreographerFrameCallbackC1383b(this, 1);
    }

    private final void setFragmentManager(AbstractC0924k0 abstractC0924k0) {
        this.f26195b = abstractC0924k0;
        this.f26196d = true;
        g();
    }

    public InterfaceC1405y a(C1395n screen) {
        kotlin.jvm.internal.h.g(screen, "screen");
        return new ScreenFragment(screen);
    }

    public final C0903a b() {
        AbstractC0924k0 abstractC0924k0 = this.f26195b;
        if (abstractC0924k0 == null) {
            throw new IllegalArgumentException("fragment manager is null when creating transaction");
        }
        C0903a c0903a = new C0903a(abstractC0924k0);
        c0903a.f13129r = true;
        return c0903a;
    }

    public boolean c(InterfaceC1405y interfaceC1405y) {
        return kotlin.collections.s.x0(interfaceC1405y, this.f26194a);
    }

    public void d() {
        InterfaceC1405y fragmentWrapper;
        C1395n topScreen = getTopScreen();
        if (topScreen == null || (fragmentWrapper = topScreen.getFragmentWrapper()) == null) {
            return;
        }
        fragmentWrapper.b();
    }

    public final void e() {
        this.f26196d = true;
        Context context = getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((ThemedReactContext) context).getReactApplicationContext().runOnUiQueueThread(new com.facebook.react.packagerconnection.a(this, 17));
    }

    public void f() {
        C0903a c0903aB = b();
        AbstractC0924k0 abstractC0924k0 = this.f26195b;
        if (abstractC0924k0 == null) {
            throw new IllegalArgumentException("fragment manager is null when performing update in ScreenContainer");
        }
        HashSet hashSet = new HashSet(abstractC0924k0.c.f());
        ArrayList arrayList = this.f26194a;
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.h.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.h.f(next, "next(...)");
            ScreenFragment screenFragment = (ScreenFragment) ((InterfaceC1405y) next);
            if (screenFragment.n().getActivityState() == Screen$ActivityState.INACTIVE && screenFragment.isAdded()) {
                c0903aB.o(screenFragment);
            }
            hashSet.remove(screenFragment);
        }
        boolean z10 = false;
        if (!hashSet.isEmpty()) {
            for (androidx.fragment.app.H h10 : (androidx.fragment.app.H[]) hashSet.toArray(new androidx.fragment.app.H[0])) {
                if ((h10 instanceof ScreenFragment) && ((ScreenFragment) h10).n().getContainer() == null) {
                    c0903aB.o(h10);
                }
            }
        }
        boolean z11 = getTopScreen() == null;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        kotlin.jvm.internal.h.f(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next2 = it2.next();
            kotlin.jvm.internal.h.f(next2, "next(...)");
            InterfaceC1405y interfaceC1405y = (InterfaceC1405y) next2;
            ScreenFragment screenFragment2 = (ScreenFragment) interfaceC1405y;
            Screen$ActivityState activityState = screenFragment2.n().getActivityState();
            Screen$ActivityState screen$ActivityState = Screen$ActivityState.INACTIVE;
            if (activityState != screen$ActivityState && !screenFragment2.isAdded()) {
                c0903aB.d(getId(), screenFragment2, null, 1);
                z10 = true;
            } else if (activityState != screen$ActivityState && z10) {
                c0903aB.o(screenFragment2);
                arrayList2.add(interfaceC1405y);
            }
            screenFragment2.n().setTransitioning(z11);
        }
        Iterator it3 = arrayList2.iterator();
        kotlin.jvm.internal.h.f(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next3 = it3.next();
            kotlin.jvm.internal.h.f(next3, "next(...)");
            c0903aB.d(getId(), (ScreenFragment) ((InterfaceC1405y) next3), null, 1);
        }
        c0903aB.k();
    }

    public final void g() {
        AbstractC0924k0 abstractC0924k0;
        if (!this.f26196d || !this.c || (abstractC0924k0 = this.f26195b) == null || abstractC0924k0.f13012K) {
            return;
        }
        this.f26196d = false;
        f();
        d();
    }

    public final int getScreenCount() {
        return this.f26194a.size();
    }

    public C1395n getTopScreen() {
        Object next;
        Iterator it = this.f26194a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ScreenFragment) ((InterfaceC1405y) next)).n().getActivityState() != Screen$ActivityState.ON_TOP);
        InterfaceC1405y interfaceC1405y = (InterfaceC1405y) next;
        if (interfaceC1405y != null) {
            return ((ScreenFragment) interfaceC1405y).n();
        }
        return null;
    }

    public void h() {
        ArrayList arrayList = this.f26194a;
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.h.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.h.f(next, "next(...)");
            ((ScreenFragment) ((InterfaceC1405y) next)).n().setContainer(null);
        }
        arrayList.clear();
        e();
    }

    public void i(int i3) {
        ArrayList arrayList = this.f26194a;
        ((ScreenFragment) ((InterfaceC1405y) arrayList.get(i3))).n().setContainer(null);
        arrayList.remove(i3);
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z10;
        boolean z11;
        AbstractC0924k0 supportFragmentManager;
        kotlin.m mVar;
        super.onAttachedToWindow();
        this.c = true;
        ViewParent parent = this;
        while (true) {
            z10 = parent instanceof ReactRootView;
            if (z10 || (parent instanceof L7.b) || parent.getParent() == null) {
                break;
            }
            parent = parent.getParent();
            kotlin.jvm.internal.h.f(parent, "getParent(...)");
        }
        if (parent instanceof C1395n) {
            InterfaceC1405y fragmentWrapper = ((C1395n) parent).getFragmentWrapper();
            if (fragmentWrapper != null) {
                this.f26199g = fragmentWrapper;
                ScreenFragment screenFragment = (ScreenFragment) fragmentWrapper;
                screenFragment.c.add(this);
                AbstractC0924k0 childFragmentManager = screenFragment.getChildFragmentManager();
                kotlin.jvm.internal.h.f(childFragmentManager, "getChildFragmentManager(...)");
                setFragmentManager(childFragmentManager);
                mVar = kotlin.m.f33901a;
            } else {
                mVar = null;
            }
            if (mVar == null) {
                throw new IllegalStateException("Parent Screen does not have its Fragment attached");
            }
            return;
        }
        if (parent instanceof L7.b) {
            androidx.fragment.app.H associatedFragment = ((L7.b) parent).getAssociatedFragment();
            if (associatedFragment != null) {
                AbstractC0924k0 childFragmentManager2 = associatedFragment.getChildFragmentManager();
                kotlin.jvm.internal.h.f(childFragmentManager2, "getChildFragmentManager(...)");
                setFragmentManager(childFragmentManager2);
                return;
            } else {
                throw new IllegalStateException(("[RNScreens] Parent " + parent + " returned nullish fragment").toString());
            }
        }
        if (!z10) {
            throw new IllegalStateException("ScreenContainer is not attached under ReactRootView");
        }
        ReactRootView reactRootView = (ReactRootView) parent;
        Context context = reactRootView.getContext();
        while (true) {
            z11 = context instanceof androidx.fragment.app.M;
            if (z11 || !(context instanceof ContextWrapper)) {
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (!z11) {
            throw new IllegalStateException("In order to use RNScreens components your app's activity need to extend ReactActivity");
        }
        androidx.fragment.app.M m2 = (androidx.fragment.app.M) context;
        if (m2.getSupportFragmentManager().c.f().isEmpty()) {
            supportFragmentManager = m2.getSupportFragmentManager();
            kotlin.jvm.internal.h.d(supportFragmentManager);
        } else {
            try {
                supportFragmentManager = AbstractC0924k0.C(reactRootView).getChildFragmentManager();
                kotlin.jvm.internal.h.d(supportFragmentManager);
            } catch (IllegalStateException unused) {
                supportFragmentManager = m2.getSupportFragmentManager();
                kotlin.jvm.internal.h.d(supportFragmentManager);
            }
        }
        setFragmentManager(supportFragmentManager);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AbstractC0924k0 abstractC0924k0 = this.f26195b;
        if (abstractC0924k0 != null && !abstractC0924k0.f13012K) {
            C0903a c0903a = new C0903a(abstractC0924k0);
            boolean z10 = false;
            for (androidx.fragment.app.H h10 : abstractC0924k0.c.f()) {
                if ((h10 instanceof ScreenFragment) && ((ScreenFragment) h10).n().getContainer() == this) {
                    c0903a.o(h10);
                    z10 = true;
                }
            }
            if (z10) {
                c0903a.k();
            }
            abstractC0924k0.z(true);
            abstractC0924k0.G();
        }
        InterfaceC1405y interfaceC1405y = this.f26199g;
        if (interfaceC1405y != null) {
            ((ScreenFragment) interfaceC1405y).c.remove(this);
        }
        this.f26199g = null;
        super.onDetachedFromWindow();
        this.c = false;
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            removeViewAt(childCount);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            getChildAt(i13).layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        super.onMeasure(i3, i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            getChildAt(i11).measure(i3, i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        kotlin.jvm.internal.h.g(view, "view");
        if (view == getFocusedChild()) {
            Object systemService = getContext().getSystemService("input_method");
            kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 2);
        }
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        ChoreographerFrameCallbackC1383b choreographerFrameCallbackC1383b;
        super.requestLayout();
        if (this.f26197e || (choreographerFrameCallbackC1383b = this.f26198f) == null) {
            return;
        }
        this.f26197e = true;
        ReactChoreographer.INSTANCE.getInstance().postFrameCallback(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, choreographerFrameCallbackC1383b);
    }
}
