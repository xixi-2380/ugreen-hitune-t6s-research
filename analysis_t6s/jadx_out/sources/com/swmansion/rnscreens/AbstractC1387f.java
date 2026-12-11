package com.swmansion.rnscreens;

import android.view.ViewGroup;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.StateWrapper;

/* JADX INFO: renamed from: com.swmansion.rnscreens.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1387f extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StateWrapper f26163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f26164b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f26165d;

    public final void a(int i3, int i10, int i11) {
        float dIPFromPixel = PixelUtil.toDIPFromPixel(i3);
        float dIPFromPixel2 = PixelUtil.toDIPFromPixel(i10);
        float dIPFromPixel3 = PixelUtil.toDIPFromPixel(i11);
        if (Math.abs(this.f26164b - dIPFromPixel) >= 0.9f || Math.abs(this.c - dIPFromPixel2) >= 0.9f || Math.abs(this.f26165d - dIPFromPixel3) >= 0.9f) {
            this.f26164b = dIPFromPixel;
            this.c = dIPFromPixel2;
            this.f26165d = dIPFromPixel3;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("frameWidth", dIPFromPixel);
            writableNativeMap.putDouble("frameHeight", dIPFromPixel2);
            writableNativeMap.putDouble("contentOffsetX", 0.0d);
            writableNativeMap.putDouble("contentOffsetY", dIPFromPixel3);
            StateWrapper stateWrapper = this.f26163a;
            if (stateWrapper != null) {
                stateWrapper.updateState(writableNativeMap);
            }
        }
    }

    public final void setStateWrapper(StateWrapper stateWrapper) {
        this.f26163a = stateWrapper;
    }
}
