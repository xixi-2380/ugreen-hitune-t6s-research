package com.swmansion.rnscreens;

import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.StateWrapper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends AbstractC1386e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ScreenStackHeaderSubview$Type f26107i;

    public final K getConfig() {
        ViewParent parent = getParent();
        C1384c c1384c = parent instanceof C1384c ? (C1384c) parent : null;
        if (c1384c != null) {
            return c1384c.getConfig();
        }
        return null;
    }

    public final ScreenStackHeaderSubview$Type getType() {
        return this.f26107i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        if (z10) {
            int i13 = i11 - i3;
            int i14 = i12 - i10;
            if (this.f26106h) {
                float dIPFromPixel = PixelUtil.toDIPFromPixel(i13);
                float dIPFromPixel2 = PixelUtil.toDIPFromPixel(i14);
                float dIPFromPixel3 = PixelUtil.toDIPFromPixel(i3);
                float dIPFromPixel4 = PixelUtil.toDIPFromPixel(i10);
                if (Math.abs(this.f26147b - dIPFromPixel) >= 0.9f || Math.abs(this.c - dIPFromPixel2) >= 0.9f || Math.abs(this.f26148d - dIPFromPixel3) >= 0.9f || Math.abs(this.f26149e - dIPFromPixel4) >= 0.9f) {
                    this.f26147b = dIPFromPixel;
                    this.c = dIPFromPixel2;
                    this.f26148d = dIPFromPixel3;
                    this.f26149e = dIPFromPixel4;
                    WritableNativeMap writableNativeMap = new WritableNativeMap();
                    writableNativeMap.putDouble("frameWidth", dIPFromPixel);
                    writableNativeMap.putDouble("frameHeight", dIPFromPixel2);
                    writableNativeMap.putDouble("contentOffsetX", dIPFromPixel3);
                    writableNativeMap.putDouble("contentOffsetY", dIPFromPixel4);
                    StateWrapper stateWrapper = this.f26146a;
                    if (stateWrapper != null) {
                        stateWrapper.updateState(writableNativeMap);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        if (View.MeasureSpec.getMode(i3) == 1073741824 && View.MeasureSpec.getMode(i10) == 1073741824) {
            this.f26104f = View.MeasureSpec.getSize(i3);
            this.f26105g = View.MeasureSpec.getSize(i10);
            this.f26106h = true;
            Object parent = getParent();
            if (parent != null) {
                forceLayout();
                ((View) parent).requestLayout();
            }
        }
        setMeasuredDimension(this.f26104f, this.f26105g);
    }

    public final void setType(ScreenStackHeaderSubview$Type screenStackHeaderSubview$Type) {
        kotlin.jvm.internal.h.g(screenStackHeaderSubview$Type, "<set-?>");
        this.f26107i = screenStackHeaderSubview$Type;
    }
}
