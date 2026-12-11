package com.swmansion.rnscreens;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/swmansion/rnscreens/ScreenFragment;", "Landroidx/fragment/app/H;", "Lcom/swmansion/rnscreens/y;", "<init>", "()V", "ScreenLifecycleEvent", "com/swmansion/rnscreens/w", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ScreenFragment extends androidx.fragment.app.H implements InterfaceC1405y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1395n f26110b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f26112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26115h;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;", "", "<init>", "(Ljava/lang/String;I)V", "DID_APPEAR", "WILL_APPEAR", "DID_DISAPPEAR", "WILL_DISAPPEAR", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ScreenLifecycleEvent {
        DID_APPEAR,
        WILL_APPEAR,
        DID_DISAPPEAR,
        WILL_DISAPPEAR;

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    public ScreenFragment() {
        this.c = new ArrayList();
        this.f26112e = -1.0f;
        this.f26113f = true;
        this.f26114g = true;
        throw new IllegalStateException("Screen fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    public boolean a() {
        return false;
    }

    public void b() {
        androidx.fragment.app.M activity = getActivity();
        if (activity == null) {
            this.f26111d = true;
        } else {
            com.bumptech.glide.d.d0(n(), activity, p());
        }
    }

    public final void i() {
        Context context = n().getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int surfaceId = UIManagerHelper.getSurfaceId(reactContext);
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, n().getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new com.github.douglasjunior.reactNativePdfRenderer.c(surfaceId, n().getId(), 2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public final void k(ScreenLifecycleEvent event, InterfaceC1405y interfaceC1405y) {
        boolean z10;
        com.github.douglasjunior.reactNativePdfRenderer.c cVar;
        InterfaceC1405y fragmentWrapper;
        kotlin.jvm.internal.h.g(event, "event");
        ScreenFragment screenFragment = (ScreenFragment) interfaceC1405y;
        if (screenFragment instanceof H) {
            H h10 = (H) screenFragment;
            int[] iArr = AbstractC1404x.f26216a;
            int i3 = iArr[event.ordinal()];
            if (i3 == 1) {
                z10 = h10.f26113f;
            } else if (i3 == 2) {
                z10 = h10.f26114g;
            } else if (i3 != 3) {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (h10.f26114g) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else if (h10.f26113f) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                C1395n c1395nN = h10.n();
                int i10 = iArr[event.ordinal()];
                if (i10 == 1) {
                    screenFragment.f26113f = false;
                } else if (i10 == 2) {
                    screenFragment.f26114g = false;
                } else if (i10 == 3) {
                    screenFragment.f26113f = true;
                } else {
                    if (i10 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    screenFragment.f26114g = true;
                }
                int surfaceId = UIManagerHelper.getSurfaceId(c1395nN);
                int i11 = iArr[event.ordinal()];
                if (i11 == 1) {
                    cVar = new com.github.douglasjunior.reactNativePdfRenderer.c(surfaceId, c1395nN.getId(), 7);
                } else if (i11 == 2) {
                    cVar = new com.github.douglasjunior.reactNativePdfRenderer.c(surfaceId, c1395nN.getId(), 4);
                } else if (i11 == 3) {
                    cVar = new com.github.douglasjunior.reactNativePdfRenderer.c(surfaceId, c1395nN.getId(), 8);
                } else {
                    if (i11 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    cVar = new com.github.douglasjunior.reactNativePdfRenderer.c(surfaceId, c1395nN.getId(), 5);
                }
                Context context = n().getContext();
                kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, n().getId());
                if (eventDispatcherForReactTag != null) {
                    eventDispatcherForReactTag.dispatchEvent(cVar);
                }
                ArrayList arrayList = screenFragment.c;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((C1396o) obj).getScreenCount() > 0) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    C1395n topScreen = ((C1396o) it.next()).getTopScreen();
                    if (topScreen != null && (fragmentWrapper = topScreen.getFragmentWrapper()) != null) {
                        screenFragment.k(event, fragmentWrapper);
                    }
                }
            }
        }
    }

    public final void l(float f10, boolean z10) {
        int i3;
        if (!(this instanceof H) || this.f26112e == f10) {
            return;
        }
        float fMax = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, Math.min(1.0f, f10));
        this.f26112e = fMax;
        if (fMax == CropImageView.DEFAULT_ASPECT_RATIO) {
            i3 = 1;
        } else {
            i3 = fMax == 1.0f ? 2 : 3;
        }
        short s10 = (short) i3;
        H h10 = (H) this;
        C1396o container = h10.n().getContainer();
        boolean goingForward = container instanceof D ? ((D) container).getGoingForward() : false;
        Context context = h10.n().getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, h10.n().getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new com.swmansion.rnscreens.events.d(UIManagerHelper.getSurfaceId(reactContext), h10.n().getId(), this.f26112e, z10, goingForward, s10));
        }
    }

    public final void m(boolean z10) {
        this.f26115h = !z10;
        androidx.fragment.app.H parentFragment = getParentFragment();
        if (parentFragment == null || ((parentFragment instanceof ScreenFragment) && !((ScreenFragment) parentFragment).f26115h)) {
            if (isResumed()) {
                UiThreadUtil.runOnUiThread(new N3.h(z10, this, 7));
            } else if (z10) {
                k(ScreenLifecycleEvent.DID_DISAPPEAR, this);
                l(1.0f, true);
            } else {
                k(ScreenLifecycleEvent.WILL_DISAPPEAR, this);
                l(CropImageView.DEFAULT_ASPECT_RATIO, true);
            }
        }
    }

    public final C1395n n() {
        C1395n c1395n = this.f26110b;
        if (c1395n != null) {
            return c1395n;
        }
        kotlin.jvm.internal.h.n("screen");
        throw null;
    }

    public final Activity o() {
        androidx.fragment.app.H fragment;
        androidx.fragment.app.M activity;
        androidx.fragment.app.M activity2 = getActivity();
        if (activity2 != null) {
            return activity2;
        }
        Context context = n().getContext();
        if (context instanceof ReactContext) {
            ReactContext reactContext = (ReactContext) context;
            if (reactContext.getCurrentActivity() != null) {
                return reactContext.getCurrentActivity();
            }
        }
        for (ViewParent container = n().getContainer(); container != null; container = container.getParent()) {
            if ((container instanceof C1395n) && (fragment = ((C1395n) container).getFragment()) != null && (activity = fragment.getActivity()) != null) {
                return activity;
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.H
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.h.g(inflater, "inflater");
        n().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        Context context = getContext();
        if (context == null) {
            return null;
        }
        C1403w c1403w = new C1403w(context);
        C1395n c1395nN = n();
        p000a.a.k0(c1395nN);
        c1403w.addView(c1395nN);
        return c1403w;
    }

    @Override // androidx.fragment.app.H
    public final void onDestroy() {
        super.onDestroy();
        C1396o container = n().getContainer();
        if (container == null || !container.c(n().getFragmentWrapper())) {
            Context context = n().getContext();
            if (context instanceof ReactContext) {
                int surfaceId = UIManagerHelper.getSurfaceId(context);
                EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, n().getId());
                if (eventDispatcherForReactTag != null) {
                    eventDispatcherForReactTag.dispatchEvent(new com.github.douglasjunior.reactNativePdfRenderer.c(surfaceId, n().getId(), 6));
                }
            }
        }
        this.c.clear();
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        if (this.f26111d) {
            this.f26111d = false;
            com.bumptech.glide.d.d0(n(), o(), p());
        }
    }

    public final ReactContext p() {
        if (getContext() instanceof ReactContext) {
            Context context = getContext();
            kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            return (ReactContext) context;
        }
        if (n().getContext() instanceof ReactContext) {
            Context context2 = n().getContext();
            kotlin.jvm.internal.h.e(context2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            return (ReactContext) context2;
        }
        for (ViewParent container = n().getContainer(); container != null; container = container.getParent()) {
            if (container instanceof C1395n) {
                C1395n c1395n = (C1395n) container;
                if (c1395n.getContext() instanceof ReactContext) {
                    Context context3 = c1395n.getContext();
                    kotlin.jvm.internal.h.e(context3, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                    return (ReactContext) context3;
                }
            }
        }
        return null;
    }

    public ScreenFragment(C1395n screenView) {
        kotlin.jvm.internal.h.g(screenView, "screenView");
        this.c = new ArrayList();
        this.f26112e = -1.0f;
        this.f26113f = true;
        this.f26114g = true;
        this.f26110b = screenView;
    }
}
