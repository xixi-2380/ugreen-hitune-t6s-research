package com.swmansion.rnscreens;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.appcompat.widget.Toolbar;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import java.util.Iterator;

/* JADX INFO: renamed from: com.swmansion.rnscreens.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1384c extends Toolbar {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final K f26136U;
    public final boolean V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final boolean f26137W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public p093h0.c f26138a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f26139b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f26140c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ChoreographerFrameCallbackC1383b f26141d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1384c(Context context, K k) {
        super(context, null);
        kotlin.jvm.internal.h.g(context, "context");
        this.f26136U = k;
        this.V = true;
        this.f26137W = true;
        this.f26138a0 = p093h0.c.f30714e;
        this.f26141d0 = new ChoreographerFrameCallbackC1383b(this, 0);
    }

    public final K getConfig() {
        return this.f26136U;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        WindowInsets rootWindowInsets = getRootWindowInsets();
        p093h0.c cVarO = G2.a.O(this, 128, rootWindowInsets, false);
        p093h0.c cVarO2 = G2.a.O(this, 519, rootWindowInsets, false);
        p093h0.c cVarO3 = G2.a.O(this, 519, rootWindowInsets, true);
        p093h0.c cVarB = p093h0.c.b(cVarO.f30715a + cVarO2.f30715a, 0, cVarO.c + cVarO2.c, 0);
        p093h0.c cVarB2 = p093h0.c.b(0, Math.max(cVarO.f30716b, this.f26137W ? cVarO3.f30716b : 0), 0, Math.max(cVarO.f30717d, 0));
        p093h0.c cVarB3 = p093h0.c.b(cVarB.f30715a + cVarB2.f30715a, cVarB.f30716b + cVarB2.f30716b, cVarB.c + cVarB2.c, cVarB.f30717d + cVarB2.f30717d);
        if (!kotlin.jvm.internal.h.b(this.f26138a0, cVarB3)) {
            this.f26138a0 = cVarB3;
            int i3 = cVarB3.f30715a;
            int i10 = cVarB3.f30716b;
            int i11 = cVarB3.c;
            int i12 = cVarB3.f30717d;
            this.f26139b0 = this.V;
            setPadding(i3, i10, i11, i12);
        }
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        int iMax;
        Object next;
        super.onLayout(z10, i3, i10, i11, i12);
        boolean z11 = z10 || this.f26139b0;
        K k = this.f26136U;
        k.getClass();
        if (z11) {
            if (getNavigationIcon() != null) {
                iMax = getPaddingStart() + getCurrentContentInsetStart();
            } else {
                iMax = Math.max(getCurrentContentInsetStart(), getPaddingStart());
            }
            Iterator it = k.f26088g.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((N) next).getType() != ScreenStackHeaderSubview$Type.LEFT);
            N n6 = (N) next;
            if (n6 != null) {
                iMax = n6.getLeft();
            }
            int paddingEnd = getPaddingEnd() + getCurrentContentInsetEnd();
            int width = getWidth();
            int height = getHeight();
            float dIPFromPixel = PixelUtil.toDIPFromPixel(width);
            float dIPFromPixel2 = PixelUtil.toDIPFromPixel(height);
            float dIPFromPixel3 = PixelUtil.toDIPFromPixel(iMax);
            float dIPFromPixel4 = PixelUtil.toDIPFromPixel(paddingEnd);
            if (Math.abs(k.f26143b - dIPFromPixel) >= 0.9f || Math.abs(k.c - dIPFromPixel2) >= 0.9f || Math.abs(k.f26144d - dIPFromPixel3) >= 0.9f || Math.abs(k.f26145e - dIPFromPixel4) >= 0.9f) {
                k.f26143b = dIPFromPixel;
                k.c = dIPFromPixel2;
                k.f26144d = dIPFromPixel3;
                k.f26145e = dIPFromPixel4;
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("frameWidth", dIPFromPixel);
                writableNativeMap.putDouble("frameHeight", dIPFromPixel2);
                writableNativeMap.putDouble(ViewProps.PADDING_START, dIPFromPixel3);
                writableNativeMap.putDouble(ViewProps.PADDING_END, dIPFromPixel4);
                StateWrapper stateWrapper = k.f26142a;
                if (stateWrapper != null) {
                    stateWrapper.updateState(writableNativeMap);
                }
            }
        }
        this.f26139b0 = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        ChoreographerFrameCallbackC1383b choreographerFrameCallbackC1383b;
        Window window;
        WindowManager.LayoutParams attributes;
        super.requestLayout();
        Context context = getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        Activity currentActivity = ((ThemedReactContext) context).getCurrentActivity();
        Integer numValueOf = (currentActivity == null || (window = currentActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : Integer.valueOf(attributes.softInputMode);
        if (Build.VERSION.SDK_INT > 29 || numValueOf == null || numValueOf.intValue() != 32 || this.f26140c0 || (choreographerFrameCallbackC1383b = this.f26141d0) == null) {
            return;
        }
        this.f26140c0 = true;
        ReactChoreographer.INSTANCE.getInstance().postFrameCallback(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, choreographerFrameCallbackC1383b);
    }
}
